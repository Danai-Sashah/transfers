package com.wiremit.transfers.service;

import com.wiremit.transfers.Customer;
import com.wiremit.transfers.Recipient;
import com.wiremit.transfers.Transfer;
import com.wiremit.transfers.TransferStatus;
import com.wiremit.transfers.repositories.CustomerRepository;
import com.wiremit.transfers.repositories.RecipientRepository;
import com.wiremit.transfers.repositories.TransferRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransferService {

    private final CustomerRepository customers;
    private final RecipientRepository recipients;
    private final TransferRepository transfers;
    private final FeeCalculator feeCalculator;

    public TransferService(CustomerRepository customers, RecipientRepository recipients,
                           TransferRepository transfers, FeeCalculator feeCalculator) {
        this.customers = customers;
        this.recipients = recipients;
        this.transfers = transfers;
        this.feeCalculator = feeCalculator;
    }

    public Transfer createTransfer(Long customerId, Long recipientId, BigDecimal amount) {
        if (amount == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Amount is required");
        }
        if (amount.compareTo(new BigDecimal("10")) < 0 || amount.compareTo(new BigDecimal("1000")) > 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Amount must be between 10 and 1000");
        }
        Customer customer = customers.findById(customerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Customer not found"));
        Recipient recipient = recipients.findById(recipientId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Recipient not found"));
        if (!recipient.getCustomer().getId().equals(customerId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Recipient does not belong to this customer");
        }
        BigDecimal fee = feeCalculator.calculateFee(amount);
        Transfer t = new Transfer();
        t.setCustomer(customer);
        t.setRecipient(recipient);
        t.setAmount(amount);
        t.setFee(fee);
        t.setTotal(amount.add(fee));
        t.setFromCurrency("USD");
        t.setToCurrency("USD");
        t.setStatus(TransferStatus.PENDING);
        t.setCreatedAt(LocalDateTime.now());
        return transfers.save(t);
    }

    public Transfer getById(Long id) {
        return transfers.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Transfer not found"));
    }

    public Transfer cancel(Long id) {
        Transfer t = getById(id);
        if (t.getStatus() != TransferStatus.PENDING) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Only PENDING transfers can be cancelled");
        }
        t.setStatus(TransferStatus.CANCELLED);
        return transfers.save(t);
    }

    public List<Transfer> listForCustomer(Long customerId, String status) {
        if (!customers.existsById(customerId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found");
        }
        if (status != null && !status.isBlank()) {
            TransferStatus s = TransferStatus.valueOf(status.toUpperCase());
            return transfers.findByCustomer_IdAndStatusOrderByCreatedAtDesc(customerId, s);
        }
        return transfers.findByCustomer_IdOrderByCreatedAtDesc(customerId);
    }
}
