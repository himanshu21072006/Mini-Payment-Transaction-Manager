
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.math.BigDecimal;

public class FileBalanceRepository implements BalanceRepository {

    private final String filePath;

    public FileBalanceRepository(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public synchronized BigDecimal loadBalance(
            String accountId, BigDecimal defaultBalance) {

        Properties properties = new Properties();

        try {
            try (FileInputStream fis = new FileInputStream(filePath)) {
                properties.load(fis);
            } catch (FileNotFoundException e) {
                // First application run.
            }

            String savedBalance = properties.getProperty(accountId);

            if (savedBalance != null) {
                return new BigDecimal(savedBalance);
            }

            properties.setProperty(accountId, defaultBalance.toString());
            saveProperties(properties);

            return defaultBalance;

        } catch (IOException | NumberFormatException e) {
            throw new PaymentStorageException(
                "Unable to load account balance.", e
            );
        }
    }

    @Override
    public synchronized void saveBalance(
            String accountId, BigDecimal balance) {

        Properties properties = new Properties();

        try {
            try (FileInputStream fis = new FileInputStream(filePath)) {
                properties.load(fis);
            } catch (FileNotFoundException e) {
                // File will be created when saving.
            }

            properties.setProperty(accountId, balance.toString());
            saveProperties(properties);

        } catch (IOException e) {
            throw new PaymentStorageException(
                "Unable to save account balance.", e
            );
        }
    }

    private void saveProperties(Properties properties)
            throws IOException {

        try (FileOutputStream fos = new FileOutputStream(filePath)) {
            properties.store(fos, "Payment Account Balances");
        }
    }
}
