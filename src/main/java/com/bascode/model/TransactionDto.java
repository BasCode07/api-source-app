package com.bascode.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Data;

@Data
public class TransactionDto {
	
	  	private String transactionId;
	    private BigDecimal amount;
	    private String accountNumber;
	    private LocalDate transactionDate;
}
