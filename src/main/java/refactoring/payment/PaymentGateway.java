package refactoring.payment;

import refactoring.domain.Patient;

/**
 * Gateway thanh toán - Strategy Pattern
 * Mỗi gateway thực hiện logic thanh toán riêng biệt
 */
public interface PaymentGateway {
    
    /**
     * Thực hiện thanh toán
     * @param patient Thông tin bệnh nhân
     * @param amount Số tiền cần thanh toán
     */
    void processPayment(Patient patient, double amount);
    
    /**
     * Tên gateway thanh toán
     * @return Tên gateway
     */
    String getGatewayName();
}
