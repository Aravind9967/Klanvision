KlanVisionBank

A simple banking REST API built with Java 21, Spring Boot, and Spring Data JPA (MySQL). Supports creating accounts, deposits, withdrawals, transfers, PIN verification, and transaction history.

Tech Stack
Java 21
Spring Boot
Spring Data JPA / Hibernate
MySQL
Lombok
Features
Open a new account (name, email, phone, PIN, opening balance)
View account details, list all accounts, search by customer name
Verify account PIN
Deposit / withdraw funds
Transfer funds between two accounts (PIN-protected)
View transaction history per account
API Endpoints
Method	Endpoint	Description
POST	/api/accounts	Open a new account
GET	/api/accounts	List all accounts
GET	/api/accounts/{accountNumber}	Get account by number
GET	/api/accounts/search?name=	Search accounts by customer name
POST	/api/accounts/{accountNumber}/verify-pin?pin=	Verify account PIN
POST	/api/accounts/{accountNumber}/deposit?amount=	Deposit money
POST	/api/accounts/{accountNumber}/withdraw?amount=	Withdraw money
POST	/api/accounts/transfer?fromAccountNumber=&toAccountNumber=&amount=&pin=	Transfer between accounts
GET	/api/accounts/{accountNumber}/transactions	Transaction history
Setup
Clone the repo and open it in your IDE.
Create a MySQL database:
sql
   CREATE DATABASE klanvision_bank;
Update src/main/resources/application.properties with your MySQL credentials:
properties
   spring.datasource.url=jdbc:mysql://localhost:3306/klanvision_bank
   spring.datasource.username=root
   spring.datasource.password=yourpassword
   spring.jpa.hibernate.ddl-auto=update
Run it:
bash
   mvn spring-boot:run
Test the endpoints with Postman (collection available in this repo) or curl.
Known Limitations
Custom exceptions (AccountNotFoundException, InsufficientBalanceException, invalid input, wrong PIN) aren't yet mapped to proper HTTP status codes — errors currently return 500 instead of 404/400/409. A global @ControllerAdvice is planned.
No authentication/authorization on the API itself — PIN is checked per-operation, not a login/session model.
No request DTOs — the create-account endpoint binds directly to the JPA entity, which is a known over-posting risk for a production system (fine for a learning project, not for a real bank).
Author

Aravind Babbadi — GitHub · LinkedIn
