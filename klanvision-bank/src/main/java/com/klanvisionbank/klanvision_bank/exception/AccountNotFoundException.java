package com.klanvisionbank.klanvision_bank.exception;

public class AccountNotFoundException extends RuntimeException {
	public AccountNotFoundException(String accountNumber) {
		super("No account is found with this number" + accountNumber);;
	}

}
