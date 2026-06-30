package refactoring.factory;

import refactoring.payment.PaymentGateway;
import refactoring.payment.VNPayGateway;
import refactoring.payment.CashGateway;
import refactoring.exception.PaymentGatewayNotSupportedException;

import java.util.Map;
import java.util.HashMap;

/**
 * Factory tạo gateway thanh toán
 * Áp dụng Factory Pattern để đóng gói logic tạo object
 */
public class PaymentGatewayFactory {
    
    private final Map<String, PaymentGateway> gateways;
    
    // Dependency Injection qua constructor
    public PaymentGatewayFactory() {
        this.gateways = new HashMap<>();
        registerDefaultGateways();
    }
    
    /**
     * Đăng ký các gateway mặc định
     * Có thể mở rộng để đăng ký thêm gateway mới
     */
    private void registerDefaultGateways() {
        gateways.put("VNPay", new VNPayGateway());
        gateways.put("Cash", new CashGateway());
    }
    
    /**
     * Lấy gateway thanh toán theo tên
     * @param gatewayName Tên gateway
     * @return Gateway tương ứng
     */
    public PaymentGateway getGateway(String gatewayName) {
        PaymentGateway gateway = gateways.get(gatewayName);
        if (gateway == null) {
            throw new PaymentGatewayNotSupportedException("Payment gateway not supported: " + gatewayName);
        }
        
        return gateway;
    }
    
    /**
     * Đăng ký gateway mới (cho phép mở rộng)
     * @param gatewayName Tên gateway
     * @param gateway Gateway tương ứng
     */
    public void registerGateway(String gatewayName, PaymentGateway gateway) {
        gateways.put(gatewayName, gateway);
    }
}
