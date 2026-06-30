package refactoring.insurance;

/**
 * Chiến lược tính toán giảm giá bảo hiểm
 * Áp dụng nguyên tắc Open/Closed: mở rộng bằng cách thêm class mới, không sửa đổi interface
 */
public interface InsuranceDiscountStrategy {
    
    /**
     * Tính toán số tiền sau khi áp dụng giảm giá bảo hiểm
     * @param originalAmount Số tiền gốc
     * @return Số tiền sau giảm giá
     */
    double applyDiscount(double originalAmount);
    
    /**
     * Tên nhà cung cấp bảo hiểm
     * @return Tên provider
     */
    String getProviderName();
}
