package com.shravani.banking.repository;

import com.shravani.banking.entity.TransactionAudit;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionAuditRepository extends JpaRepository<TransactionAudit, Long> {
    List<TransactionAudit> findBySourceAccountNumberOrTargetAccountNumberOrderByTimestampDesc(
        String sourceAccountNumber, String targetAccountNumber
    );
}
