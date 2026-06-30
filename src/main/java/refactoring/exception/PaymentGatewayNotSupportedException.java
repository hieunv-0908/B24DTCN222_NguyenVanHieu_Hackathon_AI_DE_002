package refactoring.exception;

public class PaymentGatewayNotSupportedException extends RuntimeException {
    public PaymentGatewayNotSupportedException(String message) {
        super(message);
    }
}
