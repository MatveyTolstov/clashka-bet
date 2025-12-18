package com.example.demo.service;

import com.example.demo.mapper.TransactionMapper;
import com.example.demo.model.Transaction;
import com.example.demo.model.TransactionStatus;
import com.example.demo.model.TransactionType;
import com.example.demo.model.User;
import com.example.demo.modeldto.TransactionDTO;
import com.example.demo.repository.TransactionRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final TransactionMapper transactionMapper;

    public List<TransactionDTO> getAllTransactions() {
        return transactionRepository.findAll().stream()
                .map(transactionMapper::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<TransactionDTO> getTransactionById(Long id) {
        return transactionRepository.findById(id)
                .map(transactionMapper::toDTO);
    }

    public List<TransactionDTO> getTransactionsByUser(Long userId) {
        return transactionRepository.findByUser_IdUser(userId).stream()
                .map(transactionMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<TransactionDTO> getTransactionsByType(TransactionType transactionType) {
        return transactionRepository.findByTransactionType(transactionType).stream()
                .map(transactionMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<TransactionDTO> getTransactionsByStatus(TransactionStatus status) {
        return transactionRepository.findByStatus(status).stream()
                .map(transactionMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<TransactionDTO> getTransactionsByDateRange(LocalDateTime start, LocalDateTime end) {
        return transactionRepository.findByCreatedAtBetween(start, end).stream()
                .map(transactionMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public TransactionDTO createTransaction(TransactionDTO transactionDTO) {
        User user = userRepository.findById(transactionDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        Transaction transaction = Transaction.builder()
                .user(user)
                .transactionType(transactionDTO.getTransactionType())
                .amount(transactionDTO.getAmount())
                .description(transactionDTO.getDescription())
                .createdAt(LocalDateTime.now())
                .status(TransactionStatus.PENDING)
                .build();

        // Обработка транзакции в зависимости от типа
        if (transactionDTO.getTransactionType() == TransactionType.DEPOSIT) {
            // Пополнение счета
            user.setBalance(user.getBalance().add(transactionDTO.getAmount()));
            transaction.setStatus(TransactionStatus.COMPLETED);
        } else if (transactionDTO.getTransactionType() == TransactionType.WITHDRAWAL) {
            // Вывод средств
            if (user.getBalance().compareTo(transactionDTO.getAmount()) < 0) {
                transaction.setStatus(TransactionStatus.FAILED);
                transaction.setDescription("Недостаточно средств на балансе");
            } else {
                user.setBalance(user.getBalance().subtract(transactionDTO.getAmount()));
                transaction.setStatus(TransactionStatus.COMPLETED);
            }
        } else if (transactionDTO.getTransactionType() == TransactionType.BET_WON) {
            // Выигрыш по ставке
            user.setBalance(user.getBalance().add(transactionDTO.getAmount()));
            transaction.setStatus(TransactionStatus.COMPLETED);
        } else if (transactionDTO.getTransactionType() == TransactionType.REFUND) {
            // Возврат средств
            user.setBalance(user.getBalance().add(transactionDTO.getAmount()));
            transaction.setStatus(TransactionStatus.COMPLETED);
        }

        userRepository.save(user);
        Transaction savedTransaction = transactionRepository.save(transaction);
        return transactionMapper.toDTO(savedTransaction);
    }

    @Transactional
    public TransactionDTO updateTransactionStatus(Long id, TransactionStatus status) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Транзакция не найдена"));
        transaction.setStatus(status);
        Transaction savedTransaction = transactionRepository.save(transaction);
        return transactionMapper.toDTO(savedTransaction);
    }

    @Transactional
    public void deleteTransaction(Long id) {
        if (!transactionRepository.existsById(id)) {
            throw new RuntimeException("Транзакция не найдена");
        }
        transactionRepository.deleteById(id);
    }
}

