package refactoring.payment;

import refactoring.domain.Patient;

/**
 * Gateway thanh toán MoMo
 * Kết nối với cổng thanh toán MoMo Health
 */
public class MoMoGateway implements PaymentGateway {
    
    @Override
    public void processPayment(Patient patient, double amount) {
        System.out.println("Routing to MoMo Health portal...");
        System.out.println("Processing payment of " + amount + " VND for patient " + patient.getId());
    }
    
    @Override
    public String getGatewayName() {
        return "MoMo";
    }
}
