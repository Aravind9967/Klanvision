package com.klanvisionbank.klanvision_bank.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Table(name = "Account_Transactions")
@Data
@AllArgsConstructor
public class Transaction {
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private String id;
	
	@Column(nullable = false)
	private String accountNumber;
	
//    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
	private TransactionType type;
    
    @Column(nullable = false, precision = 19, scale = 2)
	private BigDecimal amount;
    
   @Column(nullable = false)
	private String relatedAccountNumber;
    
    @Column(nullable = false, precision = 19, scale = 2)
	private BigDecimal balanceAfter;
    
	private String description;
	@Column(nullable = false)
	
	private LocalDateTime timestamp;
	
 
	
    public Transaction() {
        this.timestamp = LocalDateTime.now();
    }

    public Transaction(String accountNumber,
            TransactionType type,
            BigDecimal amount,
            BigDecimal balanceAfter,
            String relatedAccountNumber) {

this();

this.accountNumber = accountNumber;
this.type = type;
this.amount = amount;
this.balanceAfter = balanceAfter;
this.relatedAccountNumber = relatedAccountNumber;
}
    
    public enum TransactionType {
        DEPOSIT,
        WITHDRAWAL,
        TRANSFER_OUT,
        TRANSFER_IN
    }


}
