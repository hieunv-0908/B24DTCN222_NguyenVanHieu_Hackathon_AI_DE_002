package refactoring.insurance;

/**
 * Chiến lược không có bảo hiểm
 * Không áp dụng giảm giá
 */
public class NoInsuranceStrategy implements InsuranceDiscountStrategy {
    
    @Override
    public double applyDiscount(double originalAmount) {
        return originalAmount;
    }
    
    @Override
    public String getProviderName() {
        return "NONE";
    }
}
