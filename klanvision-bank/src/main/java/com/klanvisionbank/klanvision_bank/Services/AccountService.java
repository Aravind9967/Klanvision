package com.klanvisionbank.klanvision_bank.Services;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.klanvisionbank.klanvision_bank.Entity.Account;
import com.klanvisionbank.klanvision_bank.Entity.Transaction;
import com.klanvisionbank.klanvision_bank.Entity.Transaction.TransactionType;
import com.klanvisionbank.klanvision_bank.Repository.AccountRepository;
import com.klanvisionbank.klanvision_bank.Repository.TransactionRepository;
import com.klanvisionbank.klanvision_bank.exception.AccountNotFoundException;
import com.klanvisionbank.klanvision_bank.exception.InsufficientBalanceException;
import com.klanvisionbank.klanvision_bank.exception.InvalidAmountException;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@SuppressWarnings("unused")
public class AccountService {
	
	private final AccountRepository accountRepository;
	private final TransactionRepository transactionRepository;
	
	private final Random random = new Random();
	
	public String generateAccountNumber() {
	    StringBuilder sb = new StringBuilder("KVB");

	    for (int i = 1; i < 10; i++) {
	        sb.append(random.nextInt(10));
	    }

	    return sb.toString();
	}
	
	// AccountService.java
	@Transactional
	public Account openAccount(String customerName, String email, String phone, String pin, BigDecimal openingBalance) {
	    if (openingBalance == null || openingBalance.compareTo(BigDecimal.ZERO) < 0) {
	        throw new InvalidAmountException("Opening balance cannot be negative.");
	    }
	    if (customerName == null || customerName.trim().length() < 2) {
	        throw new IllegalArgumentException("Please enter a valid name (at least 2 characters).");
	    }
	    if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
	        throw new IllegalArgumentException("That doesn't look like a valid email address.");
	    }
	    if (pin == null || !pin.matches("\\d{4}")) {
	        throw new IllegalArgumentException("Your PIN must be exactly 4 digits.");
	    }

	    String accountNumber = generateAccountNumber();
	    Account account = new Account(accountNumber, customerName.trim(), email.trim(), phone.trim(), pin);
	    account.setBalance(openingBalance);
	    return accountRepository.save(account);
	}
	
	public List<Account> allAccounts(){
		return accountRepository.findAll();
	}
	
	
	
	public Account getAccount(String accountNumber) {
        return accountRepository.findById(accountNumber)
        		.orElseThrow(()-> new AccountNotFoundException(accountNumber));
             
    }

	
	public boolean verifyPin(String accountNumber, String pin) {
		return accountRepository.findById(accountNumber)
				.map(acc -> acc.getPin().equals(pin))
				.orElse(false);
	}
	
	//--------------deposite amount ---------------------
	
	   @Transactional
	    public Account deposit(String accountNumber, BigDecimal amount) {
	        validatePositiveAmount(amount);
	        Account account = getAccount(accountNumber);

	        account.setBalance(account.getBalance().add(amount));
	        accountRepository.save(account);
	        recordTransaction(accountNumber, TransactionType.DEPOSIT, amount, account.getBalance(), null);
	        return account;
	    }
  
	  //-------------------withdraw amount -------------
	
	   @Transactional
	    public Account withdraw(String accountNumber, BigDecimal amount) {
	        validatePositiveAmount(amount);
	        Account account = getAccount(accountNumber);

	        if (account.getBalance().compareTo(amount) < 0) {
	            throw new InsufficientBalanceException(accountNumber, account.getBalance(), amount);
	        }

	        account.setBalance(account.getBalance().subtract(amount));
	        accountRepository.save(account);
	        recordTransaction(accountNumber, TransactionType.WITHDRAWAL, amount, account.getBalance(), null);
	        return account;
	    }
	   
	   private void validatePositiveAmount(BigDecimal amount) {
	        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
	            throw new InvalidAmountException("Amount must be greater than zero.");
	        }
	    }
       
	   //-------------------------transfer-------------------
	   @Transactional
	   public void transfer(String fromAccountNumber, String toAccountNumber, BigDecimal amount, String pin) {
		   validatePositiveAmount(amount);
		   if(fromAccountNumber.equals(toAccountNumber)) {
			   throw new InvalidAmountException("connot transfer both are same account numbers");
		   }
		   
		   Account from = getAccount(fromAccountNumber);
		   Account to = getAccount(toAccountNumber);
		   
		   if (pin == null || !from.getPin().equals(pin)) {
		        throw new IllegalArgumentException("Invalid PIN.");
		    }
		   
		   if(from.getBalance().compareTo(amount) < 0) {
			   throw new InsufficientBalanceException(fromAccountNumber, 
					                                from.getBalance(), 
					                                amount
					                               );
		   }
		   
		   from.setBalance(from.getBalance().subtract(amount));
		   to.setBalance(to.getBalance().add(amount));
	        accountRepository.save(from);
	        accountRepository.save(to);
	        
	        recordTransaction(
	                fromAccountNumber,
	                TransactionType.TRANSFER_OUT,
	                amount,
	                from.getBalance(),
	                toAccountNumber
	        );
	        
	        recordTransaction(
	                toAccountNumber,
	                TransactionType.TRANSFER_IN,
	                amount,
	                to.getBalance(),
	                fromAccountNumber
	        );

	   }
	   
	   
	   public List<Transaction> getTransactionsHistory(String accountNumber){
		   getAccount(accountNumber);
		   return transactionRepository.findByAccountNumberOrderByTimestampDesc(accountNumber);
	   }
	   
	   public List<Account> searchByName(String namePart) {
	        return accountRepository.findByCustomerNameContainingIgnoreCase(namePart);
	    }

//	   private void validatePositiveAmount(BigDecimal amount) {
//
//		    if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
//		        throw new InvalidAmountException("Amount must be greater than zero.");
//		    }
//		}

	   private void recordTransaction(String accountNumber, TransactionType type, BigDecimal amount,
               BigDecimal balanceAfter, String relatedAccountNumber) {
		   Transaction txn = new Transaction(
			        accountNumber,
			        type,
			        amount,
			        balanceAfter,
			        relatedAccountNumber
			);
               txn.setTimestamp(LocalDateTime.now());
               transactionRepository.save(txn);
           }


}
