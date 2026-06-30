package refactoring.insurance;

/**
 * Chiến lược giảm giá Prudential
 * Giảm 30% chi phí (trả 70%)
 */
public class PrudentialDiscountStrategy implements InsuranceDiscountStrategy {
    
    private static final double DISCOUNT_RATE = 0.7; // Trả 70%
    
    @Override
    public double applyDiscount(double originalAmount) {
        return originalAmount * DISCOUNT_RATE;
    }
    
    @Override
    public String getProviderName() {
        return "Prudential";
    }
}
