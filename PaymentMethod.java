
import java.math.BigDecimal;

public interface PaymentMethod {

    PaymentResult processPayment(BigDecimal amount)
            throws InvalidPaymentDetailsException;

    void refundPayment(BigDecimal amount);
}
