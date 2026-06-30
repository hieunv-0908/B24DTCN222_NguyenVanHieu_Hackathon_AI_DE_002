package refactoring.exception;

public class InsuranceProviderNotFoundException extends RuntimeException {
    public InsuranceProviderNotFoundException(String message) {
        super(message);
    }
}
