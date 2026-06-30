package refactoring.payment;

import refactoring.domain.Patient;

/**
 * Gateway thanh toán tiền mặt
 * In biên lai tại quầy
 */
public class CashGateway implements PaymentGateway {
    
    @Override
    public void processPayment(Patient patient, double amount) {
        System.out.println("Print receipt for counter...");
        System.out.println("Cash payment of " + amount + " VND received from patient " + patient.getName());
    }
    
    @Override
    public String getGatewayName() {
        return "Cash";
    }
}
