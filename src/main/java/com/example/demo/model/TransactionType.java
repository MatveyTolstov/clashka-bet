package com.example.demo.model;

public enum TransactionType {
    DEPOSIT,    // Пополнение счета
    WITHDRAWAL, // Вывод средств
    BET_PLACED, // Ставка сделана
    BET_WON,    // Выигрыш по ставке
    REFUND      // Возврат средств
}

