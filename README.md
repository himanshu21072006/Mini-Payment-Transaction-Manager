# Mini Payment Transaction Manager

A console-based Java application that simulates digital payments through UPI and Card payment methods. The application validates payment details, manages simulated account balances, processes transactions, and maintains persistent transaction history using file-based storage.

## Features

- UPI and Card payment simulation.
- Payment amount and payment detail validation.
- Custom exception handling.
- Unique transaction ID generation using UUID.
- Transaction history and transaction search.
- Persistent account balances using Java Properties.
- Persistent transaction history using Java serialization.
- Payment rollback if transaction storage fails.
- Duplicate transaction ID protection.
- Insufficient balance handling.
- Input validation and error handling.

## Application Screenshots

### 1. Main Menu
![Main Menu](screenshots/main-menu.png)

### 2. Successful UPI Payment
![Successful Payment](screenshots/successful-payment.png)

### 3. Insufficient Balance
![Insufficient Balance](screenshots/insufficient-balance.png)

### 4. Transaction History
![Transaction History](screenshots/transaction-history.png)

### 5. Search Transaction
![Search Transaction](screenshots/search-transaction.png)

## Technologies Used

- **Java** – Core programming language.
- **Object-Oriented Programming** – Encapsulation, abstraction, inheritance, and polymorphism.
- **Java Collections Framework** – Transaction management.
- **Exception Handling** – Custom checked and unchecked exceptions.
- **File Handling and Serialization** – Persistent transaction storage.
- **BigDecimal** – Accurate monetary calculations.
- **UUID** – Unique transaction ID generation.
- **Java Properties** – Persistent account balance storage.

## Project Structure

```text
Mini-Payment-Transaction-Manager/
│
├── screenshots/
│   ├── main-menu.png
│   ├── successful-payment.png
│   ├── insufficient-balance.png
│   ├── transaction-history.png
│   └── search-transaction.png
│
├── Main.java
├── Transaction.java
├── TransactionStatus.java
├── PaymentResult.java
├── PaymentMethod.java
├── UpiPayment.java
├── CardPayment.java
├── PaymentManager.java
├── PaymentValidator.java
├── TransactionIdGenerator.java
├── TransactionRepository.java
├── FileTransactionRepository.java
├── BalanceRepository.java
├── FileBalanceRepository.java
├── PaymentException.java
├── InsufficientBalanceException.java
├── InvalidPaymentDetailsException.java
├── PaymentStorageException.java
├── .gitignore
└── README.md
```

## How to Run

### Prerequisites

- Java Development Kit (JDK 8 or later).
- Git (optional, for cloning the repository).

### Steps

**1. Clone the repository**

```bash
git clone https://github.com/himanshu21072006/Mini-Payment-Transaction-Manager.git
```

**2. Navigate to the project directory**

```bash
cd Mini-Payment-Transaction-Manager
```

**3. Compile the Java files**

```bash
javac *.java
```

**4. Run the application**

```bash
java Main
```

The application automatically creates the required local data files when needed.

## Application Menu

```text
===== Payment Transaction Manager =====
1. Make a Payment
2. View Transaction History
3. Search Transaction
4. Exit
```

## Payment Simulation

The application uses simulated UPI and Card account balances.

- Payments deduct the specified amount from the corresponding simulated balance.
- Payments are declined when the available balance is insufficient.
- Successful and failed transactions are stored in transaction history.
- Account balances and transaction history persist between application runs.
- If transaction storage fails after a successful payment, the application attempts to restore the deducted balance.

## Error Handling

The application handles:

- Invalid payment details.
- Invalid or non-positive payment amounts.
- Insufficient account balance.
- Invalid menu input.
- Transaction storage failures.
- Duplicate transaction IDs.
- Invalid transaction searches.

## Design Concepts

- Encapsulation
- Abstraction
- Inheritance
- Polymorphism
- Interfaces
- Separation of concerns
- Repository pattern
- Custom exception hierarchy
- File-based persistence

## Limitations

This is an educational payment simulation. It does not connect to banks, UPI networks, or real payment gateways. It does not process real financial transactions.

## Future Improvements

- Database integration using JDBC.
- User authentication.
- Idempotency support.
- GUI or web interface.
- Integration with a payment gateway in a secure test environment.

## Author

**Himanshu Samriya**

GitHub: [himanshu21072006](https://github.com/himanshu21072006)