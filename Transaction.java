import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.io.Serializable;

public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;
    private String transactionId;
    private String sender;
    private String receiver;
    private BigDecimal amount;
    private String paymentMethod;
    private TransactionStatus status;
    private LocalDateTime timestamp;
    private String failureReason;

    public Transaction(String transactionId, String sender, String receiver, BigDecimal amount, String paymentMethod, TransactionStatus status, LocalDateTime timestamp, String failureReason) {
        this.transactionId = transactionId;
        this.sender = sender;
        this.receiver = receiver;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.status = status;
        this.timestamp = timestamp;
        this.failureReason = failureReason;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getSender() {
        return sender;
    }

    public String getReceiver() {
        return receiver;
    }
    
    public BigDecimal getAmount() {
        return amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getFailureReason() {
        return failureReason;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }

    public void setFailureReason(String failureReason) {
        this.failureReason = failureReason;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId='" + transactionId + '\'' +
                ", sender='" + sender + '\'' +
                ", receiver='" + receiver + '\'' +
                ", amount=" + amount +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", status=" + status +
                ", timestamp=" + timestamp +
                ", failureReason='" + failureReason + '\'' +
                '}';
    }
}
