package com.example.demo.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Transaction;
import com.example.demo.model.TransactionStatus;
import com.example.demo.model.TransactionType;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByUser_IdUser(Long userId);
    List<Transaction> findByTransactionType(TransactionType transactionType);
    List<Transaction> findByStatus(TransactionStatus status);
    List<Transaction> findByUser_IdUserAndTransactionType(Long userId, TransactionType transactionType);
    List<Transaction> findByUser_IdUserAndStatus(Long userId, TransactionStatus status);
    List<Transaction> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);
}

