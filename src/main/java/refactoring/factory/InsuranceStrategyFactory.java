package refactoring.factory;

import refactoring.insurance.InsuranceDiscountStrategy;
import refactoring.insurance.BHYTDiscountStrategy;
import refactoring.insurance.BaoVietDiscountStrategy;
import refactoring.insurance.NoInsuranceStrategy;
import refactoring.exception.InsuranceProviderNotFoundException;

import java.util.Map;
import java.util.HashMap;

/**
 * Factory tạo chiến lược bảo hiểm
 * Áp dụng Factory Pattern để đóng gói logic tạo object
 */
public class InsuranceStrategyFactory {
    
    private final Map<String, InsuranceDiscountStrategy> strategies;
    
    // Dependency Injection qua constructor
    public InsuranceStrategyFactory() {
        this.strategies = new HashMap<>();
        registerDefaultStrategies();
    }
    
    /**
     * Đăng ký các chiến lược mặc định
     * Có thể mở rộng để đăng ký thêm chiến lược mới
     */
    private void registerDefaultStrategies() {
        strategies.put("BHYT", new BHYTDiscountStrategy());
        strategies.put("BaoViet", new BaoVietDiscountStrategy());
        strategies.put("NONE", new NoInsuranceStrategy());
    }
    
    /**
     * Lấy chiến lược bảo hiểm theo tên provider
     * @param providerName Tên nhà cung cấp bảo hiểm
     * @return Chiến lược giảm giá tương ứng
     */
    public InsuranceDiscountStrategy getStrategy(String providerName) {
        if (providerName == null || providerName.trim().isEmpty()) {
            return strategies.get("NONE");
        }
        
        InsuranceDiscountStrategy strategy = strategies.get(providerName);
        if (strategy == null) {
            throw new InsuranceProviderNotFoundException("Insurance provider not supported: " + providerName);
        }
        
        return strategy;
    }
    
    /**
     * Đăng ký chiến lược mới (cho phép mở rộng)
     * @param providerName Tên provider
     * @param strategy Chiến lược tương ứng
     */
    public void registerStrategy(String providerName, InsuranceDiscountStrategy strategy) {
        strategies.put(providerName, strategy);
    }
}
