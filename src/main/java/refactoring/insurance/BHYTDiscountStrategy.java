package refactoring.insurance;

/**
 * Chiến lược giảm giá Bảo hiểm Y tế (BHYT)
 * Giảm 80% chi phí (chỉ trả 20%)
 */
public class BHYTDiscountStrategy implements InsuranceDiscountStrategy {
    
    private static final double DISCOUNT_RATE = 0.2; // Chỉ trả 20%
    
    @Override
    public double applyDiscount(double originalAmount) {
        return originalAmount * DISCOUNT_RATE;
    }
    
    @Override
    public String getProviderName() {
        return "BHYT";
    }
}
