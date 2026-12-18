import java.util.List;
public interface TransactionRepository {
    public void save(Transaction transaction);
    public List<Transaction> findAll();
    public Transaction findById(String transactionId);
}
