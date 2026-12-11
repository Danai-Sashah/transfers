package com.wiremit.transfers.controller;

import com.wiremit.transfers.Transfer;
import com.wiremit.transfers.dto.CreateTransferRequest;
import com.wiremit.transfers.service.TransferService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class TransferController {

    private final TransferService service;
    public TransferController(TransferService service) { this.service = service; }

    @PostMapping("/transfers")
    public ResponseEntity<Transfer> create(@RequestBody CreateTransferRequest req) {
        Transfer t = service.createTransfer(req.getCustomerId(), req.getRecipientId(), req.getAmount());
        return ResponseEntity.status(HttpStatus.CREATED).body(t);
    }

    @GetMapping("/transfers/{id}")
    public Transfer getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PatchMapping("/transfers/{id}/cancel")
    public Transfer cancel(@PathVariable Long id) {
        return service.cancel(id);
    }

    @GetMapping("/customers/{id}/transfers")
    public List<Transfer> listForCustomer(@PathVariable("id") Long customerId,
                                          @RequestParam(required = false) String status) {
        return service.listForCustomer(customerId, status);
    }
}