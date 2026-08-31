package com.klanvisionbank.klanvision_bank.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Data
@AllArgsConstructor
public class Account {
	@Id
	private String accountNumber;
	@Column(nullable = false)
	private String customerName;
	
	private String email;
	@Column(nullable = false)
	@Pattern(
		    regexp = "^[6-9][0-9]{9}$",
		    message = "Phone number must be a valid 10-digit Indian mobile number"
		)
	private String phone;
    @Column(nullable = false, precision = 19, scale = 2)
	private BigDecimal balance;
    @Column(nullable = false)
    private String pin; 
	@Column(nullable = false)
	private LocalDateTime createdAt;
	
	  public Account() {
	        this.balance = BigDecimal.ZERO;
	        this.createdAt = LocalDateTime.now();
	    }

	    public Account(String accountNumber, String customerName, String email, String phone, String pin) {
	        this();
	        this.accountNumber = accountNumber;
	        this.customerName = customerName;
	        this.pin = pin;
	        this.email = email;
	        this.phone = phone;
	    }
	
	
}
