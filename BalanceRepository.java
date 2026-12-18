
import java.math.BigDecimal;

public interface BalanceRepository {

    BigDecimal loadBalance(String accountId, BigDecimal defaultBalance);

    void saveBalance(String accountId, BigDecimal balance);
}
