
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

public class FileTransactionRepository implements TransactionRepository {

    private final String filePath;

    public FileTransactionRepository(String filePath) {
        this.filePath = filePath;
    }

    @Override
    @SuppressWarnings("unchecked")
    public synchronized List<Transaction> findAll() {

        File file = new File(filePath);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (FileInputStream fis = new FileInputStream(file);
                ObjectInputStream ois = new ObjectInputStream(fis)) {

            Object data = ois.readObject();

            if (!(data instanceof List<?>)) {
                throw new PaymentStorageException(
                        "Invalid transaction file format.");
            }

            return (List<Transaction>) data;

        } catch (IOException | ClassNotFoundException | ClassCastException e) {

            throw new PaymentStorageException(
                    "Unable to read transaction history.", e);
        }
    }

    @Override
    public synchronized void save(Transaction transaction) {

        if (transaction.getTransactionId() == null ||
                transaction.getTransactionId().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Transaction ID cannot be null or empty.");
        }

        List<Transaction> transactions = findAll();
        for (Transaction existing : transactions) {
            if (existing.getTransactionId().equals(transaction.getTransactionId())) {
                throw new PaymentStorageException(
                        "Duplicate transaction ID: " + transaction.getTransactionId());
            }
        }
        transactions.add(transaction);

        Path target = new File(filePath).toPath();
        Path temporary = new File(filePath + ".tmp").toPath();

        try {
            try (FileOutputStream fos = new FileOutputStream(temporary.toFile());
                    ObjectOutputStream oos = new ObjectOutputStream(fos)) {

                oos.writeObject(transactions);
                oos.flush();
                fos.getFD().sync();
            }

            try {
                Files.move(
                        temporary,
                        target,
                        StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.ATOMIC_MOVE);
            } catch (java.nio.file.AtomicMoveNotSupportedException e) {
                Files.move(
                        temporary,
                        target,
                        StandardCopyOption.REPLACE_EXISTING);
            }

        } catch (IOException e) {
            try {
                Files.deleteIfExists(temporary);
            } catch (IOException cleanupError) {
                e.addSuppressed(cleanupError);
            }

            throw new PaymentStorageException(
                    "Unable to save transaction history.", e);
        }
    }

    @Override
    public synchronized Transaction findById(String transactionId) {

        if (transactionId == null) {
            return null;
        }

        List<Transaction> transactions = findAll();

        for (Transaction transaction : transactions) {
            if (transactionId.equals(transaction.getTransactionId())) {
                return transaction;
            }
        }

        return null;
    }
}
