package refactoring.insurance;

/**
 * Chiến lược giảm giá Bảo Việt
 * Giảm cố định 500,000 VNĐ
 */
public class BaoVietDiscountStrategy implements InsuranceDiscountStrategy {
    
    private static final double FIXED_DISCOUNT = 500000.0;
    
    @Override
    public double applyDiscount(double originalAmount) {
        double discountedAmount = originalAmount - FIXED_DISCOUNT;
        return Math.max(0, discountedAmount); // Không âm
    }
    
    @Override
    public String getProviderName() {
        return "BaoViet";
    }
}
