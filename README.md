
# Mini Payment Transaction Manager

A console-based Java application that simulates digital payments through UPI and Card payment methods. It manages payment transactions, validates payment details, maintains account balances, and stores transaction history using file-based persistence.

## Features

- UPI and Card payment simulation.
- Payment amount and payment detail validation.
- Custom exception handling.
- Unique transaction ID generation using UUID.
- Transaction history and transaction search.
- Persistent account balances using Properties files.
- Persistent transaction history using Java serialization.
- Payment rollback if transaction storage fails.
- Duplicate transaction ID protection.
- Insufficient balance handling.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
- Exception Handling
- File Handling and Serialization
- BigDecimal for monetary calculations
- UUID for transaction ID generation
- Java Properties for balance persistence

## Project Structure

```text
MiniPaymentTransactionManager/
│
├── src/
│   ├── Main.java
│   ├── Transaction.java
│   ├── TransactionStatus.java
│   ├── PaymentResult.java
│   ├── PaymentMethod.java
│   ├── UpiPayment.java
│   ├── CardPayment.java
│   ├── PaymentManager.java
│   ├── PaymentValidator.java
│   ├── TransactionIdGenerator.java
│   ├── TransactionRepository.java
│   ├── FileTransactionRepository.java
│   ├── BalanceRepository.java
│   ├── FileBalanceRepository.java
│   ├── PaymentException.java
│   ├── InsufficientBalanceException.java
│   ├── InvalidPaymentDetailsException.java
│   └── PaymentStorageException.java
│
├── transactions.dat
├── balances.properties
└── README.md
```

## How to Run

1. Install JDK 8 or later.
2. Clone the repository.
3. Open the project in your Java IDE.
4. Compile the Java source files.
5. Run the Main class.

## Application Menu

1. Make a Payment
2. View Transaction History
3. Search Transaction
4. Exit

## Payment Simulation

The application uses simulated account balances.

- UPI and Card payments deduct the amount from the corresponding simulated balance.
- Payments are declined when the available balance is insufficient.
- Successful transactions are saved to transaction history.
- Account balances and transaction history persist between application runs.

## Error Handling

The application handles:

- Invalid payment details.
- Invalid payment amounts.
- Insufficient account balance.
- Invalid menu input.
- Transaction storage failures.
- Duplicate transaction IDs.

## Design Concepts

- Encapsulation
- Abstraction
- Interfaces
- Polymorphism
- Separation of concerns
- Repository pattern
- Custom exceptions

## Limitations

This is an educational payment simulation. It does not connect to banks, UPI networks, or real payment gateways. It does not process real financial transactions.

## Future Improvements

- Database integration using JDBC.
- User authentication.
- Idempotency support.
- GUI or web interface.
- Integration with a real payment gateway in a secure test environment.

## Author

Himanshu Samriya
