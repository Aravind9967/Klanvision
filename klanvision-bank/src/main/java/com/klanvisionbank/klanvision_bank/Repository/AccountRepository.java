package com.klanvisionbank.klanvision_bank.Repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klanvisionbank.klanvision_bank.Entity.Account;

@Repository
public interface AccountRepository extends JpaRepository<Account, String>{
	
	List<Account> findByCustomerNameContainingIgnoreCase(String name);

}
