import java.util.List;
import java.util.ArrayList;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaymentManager {

    private final List<Transaction> transactions;
    private final TransactionRepository transactionRepository;

    public PaymentManager(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
        this.transactions = transactionRepository.findAll();
    }

    public Transaction makePayment(
            String sender,
            String receiver,
            BigDecimal amount,
            PaymentMethod paymentMethod) throws InvalidPaymentDetailsException {

        PaymentValidator.validateSender(sender);
        PaymentValidator.validateReceiver(receiver);
        PaymentValidator.validateAmount(amount);

        if (paymentMethod == null) {
            throw new InvalidPaymentDetailsException(
                    "Payment method cannot be null.");
        }

        PaymentResult result = paymentMethod.processPayment(amount);

        TransactionStatus status;

        if (result.isSuccess()) {
            status = TransactionStatus.SUCCESS;
        } else {
            status = TransactionStatus.FAILED;
        }

        Transaction transaction = new Transaction(
                TransactionIdGenerator.generateTransactionId(),
                sender,
                receiver,
                amount,
                paymentMethod.getClass().getSimpleName(),
                status,
                LocalDateTime.now(),
                result.getFailureReason());

        try {
            // Save transaction before adding it to memory.
            transactionRepository.save(transaction);

        } catch (PaymentStorageException saveException) {

            if (result.isSuccess()) {
                try {
                    // Restore the deducted balance.
                    paymentMethod.refundPayment(amount);

                } catch (RuntimeException rollbackException) {

                    saveException.addSuppressed(rollbackException);

                    throw new PaymentStorageException(
                            "Transaction saving and payment rollback both failed. "
                                    + "Manual balance reconciliation is required.",
                            saveException);
                }
            }

            throw saveException;
        }

        transactions.add(transaction);

        return transaction;
    }

    public List<Transaction> getTransactionHistory() {
        return new ArrayList<>(transactions);
    }

    public Transaction searchTransaction(String transactionId) {
        return transactionRepository.findById(transactionId);
    }

    public BigDecimal getTotalSuccessfulPayments() {
        BigDecimal total = BigDecimal.ZERO;

        for (Transaction transaction : transactions) {
            if (transaction.getStatus() == TransactionStatus.SUCCESS) {
                total = total.add(transaction.getAmount());
            }
        }

        return total;
    }
}
