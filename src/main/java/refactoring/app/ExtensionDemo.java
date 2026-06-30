package refactoring.app;

import refactoring.domain.Patient;
import refactoring.domain.VisitRecord;
import refactoring.domain.ServiceItem;
import refactoring.domain.Invoice;
import refactoring.billing.ClinicBillingService;
import refactoring.factory.InsuranceStrategyFactory;
import refactoring.factory.PaymentGatewayFactory;
import refactoring.factory.NotificationChannelFactory;
import refactoring.insurance.PrudentialDiscountStrategy;
import refactoring.payment.MoMoGateway;
import refactoring.notification.EmailNotificationChannel;

import java.util.List;

/**
 * Demo mở rộng hệ thống
 * Minh họa việc thêm mới mà KHÔNG sửa đổi class business logic
 */
public class ExtensionDemo {
    
    public static void main(String[] args) {
        // 1. Khởi tạo các factory
        InsuranceStrategyFactory insuranceFactory = new InsuranceStrategyFactory();
        PaymentGatewayFactory paymentFactory = new PaymentGatewayFactory();
        NotificationChannelFactory notificationFactory = new NotificationChannelFactory();
        
        // 2. ĐĂNG KÝ CÁC CHIẾN LƯỢC MỚI - Chỉ thêm code mới, không sửa code cũ
        insuranceFactory.registerStrategy("Prudential", new PrudentialDiscountStrategy());
        paymentFactory.registerGateway("MoMo", new MoMoGateway());
        notificationFactory.registerChannel("Email", new EmailNotificationChannel());
        
        // 3. Khởi tạo dịch vụ thanh toán với Dependency Injection
        // ClinicBillingService KHÔNG bị sửa đổi
        ClinicBillingService billingService = new ClinicBillingService(
            insuranceFactory,
            paymentFactory,
            notificationFactory
        );
        
        // 4. Tạo dữ liệu test
        Patient patient = new Patient("P003", "Tran Thi C", "0912345678", true);
        ServiceItem service1 = new ServiceItem("MRI", "MRI Scan", 2000000);
        ServiceItem service2 = new ServiceItem("CT", "CT Scan", 1500000);
        VisitRecord visit = new VisitRecord("V002", 1000000, List.of(service1, service2));
        
        System.out.println("=== DEMO MỞ RỘNG 1: Thanh toán với Prudential + MoMo + Email ===");
        Invoice invoice1 = billingService.calculateAndPay(patient, visit, "Prudential", "MoMo");
        System.out.println("Invoice created: " + invoice1);
        System.out.println();
        
        System.out.println("=== DEMO MỞ RỘNG 2: Thanh toán với Prudential + VNPay + Email ===");
        Invoice invoice2 = billingService.calculateAndPay(patient, visit, "Prudential", "VNPay");
        System.out.println("Invoice created: " + invoice2);
        System.out.println();
        
        System.out.println("=== DEMO MỞ RỘNG 3: Thanh toán với BHYT + MoMo + Email ===");
        Invoice invoice3 = billingService.calculateAndPay(patient, visit, "BHYT", "MoMo");
        System.out.println("Invoice created: " + invoice3);
        System.out.println();
        
        System.out.println("=== TÓM TẮT ===");
        System.out.println("Đã thêm thành công:");
        System.out.println("- Bảo hiểm: Prudential");
        System.out.println("- Thanh toán: MoMo");
        System.out.println("- Thông báo: Email");
        System.out.println("KHÔNG sửa đổi class business logic nào cả!");
    }
}
