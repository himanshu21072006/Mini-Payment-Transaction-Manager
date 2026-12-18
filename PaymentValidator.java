import java.math.BigDecimal;

public class PaymentValidator {

    public static void validateAmount(BigDecimal amount)
            throws InvalidPaymentDetailsException {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidPaymentDetailsException(
                    "Amount must be greater than zero."
            );
        }
    }

    public static void validateUpiId(String upiId)
            throws InvalidPaymentDetailsException {

        if (upiId == null || !upiId.matches("^[\\w.-]+@[\\w.-]+$")) {
            throw new InvalidPaymentDetailsException(
                    "Invalid UPI ID format."
            );
        }
    }

    public static void validateCardNumber(String cardNumber)
            throws InvalidPaymentDetailsException {

        if (cardNumber == null || !cardNumber.matches("^\\d{16}$")) {
            throw new InvalidPaymentDetailsException(
                    "Card number must contain exactly 16 digits."
            );
        }
    }

    public static void validateCardHolderName(String cardHolderName)
            throws InvalidPaymentDetailsException {

        if (cardHolderName == null || cardHolderName.trim().isEmpty()) {
            throw new InvalidPaymentDetailsException(
                    "Card holder name cannot be empty."
            );
        }
    }

    public static void validateBalance(BigDecimal balance)
            throws InvalidPaymentDetailsException {

        if (balance == null || balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidPaymentDetailsException(
                    "Balance cannot be negative."
            );
        }
    }


    public static void validateSender(String sender) throws InvalidPaymentDetailsException {
        if (sender == null || sender.trim().isEmpty()) {
            throw new InvalidPaymentDetailsException("Sender name cannot be empty.");
        }
    }

    public static void validateReceiver(String receiver) throws InvalidPaymentDetailsException {
        if (receiver == null || receiver.trim().isEmpty()) {
            throw new InvalidPaymentDetailsException("Receiver name cannot be empty.");
        }
    }
}
