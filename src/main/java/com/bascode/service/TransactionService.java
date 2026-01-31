package com.bascode.service;



import org.springframework.stereotype.Service;

import com.bascode.model.TransactionDto;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class TransactionService {

    public TransactionDto getTransaction() {

        TransactionDto dto = new TransactionDto();
        dto.setTransactionId("TX-1001");
        dto.setAmount(new BigDecimal("50000"));
        dto.setAccountNumber("1234567890");
        dto.setTransactionDate(LocalDate.now());

        return dto;
    }
}

