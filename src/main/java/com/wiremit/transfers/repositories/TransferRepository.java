package com.wiremit.transfers.repositories;

import com.wiremit.transfers.Transfer;
import com.wiremit.transfers.TransferStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransferRepository extends JpaRepository<Transfer, Long> {
    List<Transfer> findByCustomer_IdOrderByCreatedAtDesc(Long customerId);
    List<Transfer> findByCustomer_IdAndStatusOrderByCreatedAtDesc(Long customerId, TransferStatus status);
}