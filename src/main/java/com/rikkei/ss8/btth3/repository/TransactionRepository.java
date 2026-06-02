package com.rikkei.ss8.btth3.repository;

import com.rikkei.ss8.btth3.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}

