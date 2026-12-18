
import java.math.BigDecimal;

public class UpiPayment implements PaymentMethod {

    private String upiId;
    private BigDecimal simulatedBalance;
    private BalanceRepository balanceRepository;

    public UpiPayment(
            String upiId,
            BigDecimal defaultBalance,
            BalanceRepository balanceRepository)
            throws InvalidPaymentDetailsException {

        PaymentValidator.validateUpiId(upiId);
        PaymentValidator.validateBalance(defaultBalance);

        this.upiId = upiId;
        this.balanceRepository = balanceRepository;

        this.simulatedBalance = balanceRepository.loadBalance(
            "upi." + upiId, defaultBalance
        );
    }

    @Override
    public PaymentResult processPayment(BigDecimal amount)
            throws InvalidPaymentDetailsException {

        PaymentValidator.validateAmount(amount);

        if (simulatedBalance.compareTo(amount) >= 0) {

            BigDecimal newBalance = simulatedBalance.subtract(amount);

            // Save first, then update the in-memory balance.
            balanceRepository.saveBalance("upi." + upiId, newBalance);
            simulatedBalance = newBalance;

            return new PaymentResult(
                true, "Payment successful via UPI", null
            );
        }

        return new PaymentResult(
            false,
            "Insufficient balance",
            "Insufficient funds in UPI account"
        );
    }


    @Override
    public void refundPayment(BigDecimal amount) {

        BigDecimal restoredBalance = simulatedBalance.add(amount);

        balanceRepository.saveBalance(
        "upi." + upiId, restoredBalance);

        simulatedBalance = restoredBalance;
    }


    public String getUpiId() {
        return upiId;
    }

    public BigDecimal getSimulatedBalance() {
        return simulatedBalance;
    }
}
