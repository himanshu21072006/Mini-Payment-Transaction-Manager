public class PaymentResult {
    private boolean success;
    private String message;
    private String failureReason;

    public PaymentResult(boolean success, String message, String failureReason) {
        this.success = success;
        this.message = message;
        this.failureReason = failureReason;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public String getFailureReason() {
        return failureReason;
    }

    @Override
    public String toString() {
        return "PaymentResult{" +
                "success=" + success +
                ", message='" + message + '\'' +
                ", failureReason='" + failureReason + '\'' +
                '}';
    }
}
