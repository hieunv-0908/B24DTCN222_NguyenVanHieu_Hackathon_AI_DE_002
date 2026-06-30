package refactoring.app;

import refactoring.domain.Patient;
import refactoring.domain.VisitRecord;
import refactoring.domain.ServiceItem;
import refactoring.domain.Invoice;
import refactoring.billing.ClinicBillingService;
import refactoring.factory.InsuranceStrategyFactory;
import refactoring.factory.PaymentGatewayFactory;
import refactoring.factory.NotificationChannelFactory;

import java.util.List;

/**
 * Demo ứng dụng thanh toán phòng khám
 * Minh họa cách sử dụng hệ thống đã refactor
 */
public class BillingDemo {
    
    public static void main(String[] args) {
        // 1. Khởi tạo các factory
        InsuranceStrategyFactory insuranceFactory = new InsuranceStrategyFactory();
        PaymentGatewayFactory paymentFactory = new PaymentGatewayFactory();
        NotificationChannelFactory notificationFactory = new NotificationChannelFactory();
        
        // 2. Khởi tạo dịch vụ thanh toán với Dependency Injection
        ClinicBillingService billingService = new ClinicBillingService(
            insuranceFactory,
            paymentFactory,
            notificationFactory
        );
        
        // 3. Tạo dữ liệu test
        Patient patient = new Patient("P001", "Nguyen Van A", "0901234567", true);
        ServiceItem service1 = new ServiceItem("XRAY", "X-Ray", 300000);
        ServiceItem service2 = new ServiceItem("BLOOD", "Blood Test", 150000);
        VisitRecord visit = new VisitRecord("V001", 500000, List.of(service1, service2));
        
        System.out.println("=== DEMO 1: Thanh toán với BHYT + VNPay ===");
        Invoice invoice1 = billingService.calculateAndPay(patient, visit, "BHYT", "VNPay");
        System.out.println("Invoice created: " + invoice1);
        System.out.println();
        
        System.out.println("=== DEMO 2: Thanh toán với BaoViet + Cash ===");
        Invoice invoice2 = billingService.calculateAndPay(patient, visit, "BaoViet", "Cash");
        System.out.println("Invoice created: " + invoice2);
        System.out.println();
        
        System.out.println("=== DEMO 3: Thanh toán không bảo hiểm + VNPay ===");
        Invoice invoice3 = billingService.calculateAndPay(patient, visit, null, "VNPay");
        System.out.println("Invoice created: " + invoice3);
        System.out.println();
        
        System.out.println("=== DEMO 4: Test bệnh nhân không active ===");
        Patient inactivePatient = new Patient("P002", "Nguyen Van B", "0987654321", false);
        try {
            billingService.calculateAndPay(inactivePatient, visit, "BHYT", "VNPay");
        } catch (Exception e) {
            System.out.println("Expected exception: " + e.getMessage());
        }
        System.out.println();
        
        System.out.println("=== DEMO 5: Test gateway không hỗ trợ ===");
        try {
            billingService.calculateAndPay(patient, visit, "BHYT", "InvalidGateway");
        } catch (Exception e) {
            System.out.println("Expected exception: " + e.getMessage());
        }
        System.out.println();
        
        System.out.println("=== DEMO 6: Test bảo hiểm không hỗ trợ ===");
        try {
            billingService.calculateAndPay(patient, visit, "InvalidInsurance", "VNPay");
        } catch (Exception e) {
            System.out.println("Expected exception: " + e.getMessage());
        }
    }
}
