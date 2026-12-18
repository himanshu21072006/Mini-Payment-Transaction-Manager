
import java.math.BigDecimal;

public class CardPayment implements PaymentMethod {

    private String cardNumber;
    private String cardHolderName;
    private BigDecimal simulatedBalance;
    private BalanceRepository balanceRepository;

    public CardPayment(
            String cardNumber,
            String cardHolderName,
            BigDecimal defaultBalance,
            BalanceRepository balanceRepository)
            throws InvalidPaymentDetailsException {

        PaymentValidator.validateCardNumber(cardNumber);
        PaymentValidator.validateCardHolderName(cardHolderName);
        PaymentValidator.validateBalance(defaultBalance);

        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.balanceRepository = balanceRepository;

        this.simulatedBalance = balanceRepository.loadBalance(
            "card.primary", defaultBalance
        );
    }

    @Override
    public PaymentResult processPayment(BigDecimal amount)
            throws InvalidPaymentDetailsException {

        PaymentValidator.validateAmount(amount);

        if (simulatedBalance.compareTo(amount) >= 0) {

            BigDecimal newBalance = simulatedBalance.subtract(amount);

            balanceRepository.saveBalance("card.primary", newBalance);
            simulatedBalance = newBalance;

            return new PaymentResult(
                true, "Payment successful via Card", null
            );
        }

        return new PaymentResult(
            false,
            "Insufficient balance",
            "Insufficient funds in Card account"
        );
    }


    @Override
    public void refundPayment(BigDecimal amount) {

        BigDecimal restoredBalance = simulatedBalance.add(amount);

        balanceRepository.saveBalance(
        "card.primary", restoredBalance);

        simulatedBalance = restoredBalance;
    }


    public String getCardHolderName() {
        return cardHolderName;
    }

    public BigDecimal getSimulatedBalance() {
        return simulatedBalance;
    }
}
