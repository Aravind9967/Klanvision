package com.klanvisionbank.klanvision_bank.exception;

import java.math.BigDecimal;

public class InsufficientBalanceException extends RuntimeException {
	public InsufficientBalanceException(String accountNumber, BigDecimal available, BigDecimal required) {
		super(String .format("Insufficient balance in account %s. Available: %.2f, Requested: %.2f",
                accountNumber, available, required));
	}

}
