package com.klanvisionbank.klanvision_bank.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klanvisionbank.klanvision_bank.Entity.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, String> {
	
	List<Transaction> findByAccountNumberOrderByTimestampDesc(String accountNumber);

}
