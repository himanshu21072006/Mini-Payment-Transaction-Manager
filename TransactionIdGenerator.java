
import java.util.UUID;

public class TransactionIdGenerator {

    private TransactionIdGenerator() {
    }

    public static String generateTransactionId() {
        return "TXN-" + UUID.randomUUID().toString();
    }
}
