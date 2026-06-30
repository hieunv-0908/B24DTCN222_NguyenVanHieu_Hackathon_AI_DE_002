package refactoring.payment;

import refactoring.domain.Patient;

/**
 * Gateway thanh toán VNPay
 * Kết nối với cổng thanh toán trực tuyến VNPay Health
 */
public class VNPayGateway implements PaymentGateway {
    
    @Override
    public void processPayment(Patient patient, double amount) {
        System.out.println("Routing to VNPay Health portal...");
        System.out.println("Processing payment of " + amount + " VND for patient " + patient.getId());
    }
    
    @Override
    public String getGatewayName() {
        return "VNPay";
    }
}
