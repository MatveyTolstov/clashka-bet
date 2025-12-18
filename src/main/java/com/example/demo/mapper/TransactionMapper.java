package com.example.demo.mapper;

import org.springframework.stereotype.Component;

import com.example.demo.model.Transaction;
import com.example.demo.modeldto.TransactionDTO;

@Component
public class TransactionMapper {
    public TransactionDTO toDTO(Transaction transaction) {
        if (transaction == null) {
            return null;
        }
        TransactionDTO dto = new TransactionDTO();
        dto.setId(transaction.getId());
        dto.setUserId(transaction.getUser() != null ? transaction.getUser().getIdUser() : null);
        dto.setUserLogin(transaction.getUser() != null ? transaction.getUser().getLogin() : null);
        dto.setTransactionType(transaction.getTransactionType());
        dto.setAmount(transaction.getAmount());
        dto.setDescription(transaction.getDescription());
        dto.setCreatedAt(transaction.getCreatedAt());
        dto.setStatus(transaction.getStatus());
        return dto;
    }
}


