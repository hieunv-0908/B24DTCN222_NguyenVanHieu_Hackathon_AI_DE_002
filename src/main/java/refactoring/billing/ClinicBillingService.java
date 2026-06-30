package refactoring.billing;

import refactoring.domain.Patient;
import refactoring.domain.VisitRecord;
import refactoring.domain.Invoice;
import refactoring.domain.ServiceItem;
import refactoring.insurance.InsuranceDiscountStrategy;
import refactoring.payment.PaymentGateway;
import refactoring.notification.NotificationChannel;
import refactoring.factory.InsuranceStrategyFactory;
import refactoring.factory.PaymentGatewayFactory;
import refactoring.factory.NotificationChannelFactory;
import refactoring.exception.PatientInactiveException;

/**
 * Dịch vụ thanh toán phòng khám - Refactored
 * Áp dụng SOLID Principles và Clean Architecture
 * 
 * Dependency Injection qua constructor
 * Mọi dependency được inject từ bên ngoài
 */
public class ClinicBillingService {
    
    private final InsuranceStrategyFactory insuranceFactory;
    private final PaymentGatewayFactory paymentFactory;
    private final NotificationChannelFactory notificationFactory;
    
    /**
     * Constructor Dependency Injection
     * Tất cả dependencies được inject từ bên ngoài
     * Áp dụng Dependency Inversion Principle
     */
    public ClinicBillingService(InsuranceStrategyFactory insuranceFactory,
                                PaymentGatewayFactory paymentFactory,
                                NotificationChannelFactory notificationFactory) {
        this.insuranceFactory = insuranceFactory;
        this.paymentFactory = paymentFactory;
        this.notificationFactory = notificationFactory;
    }
    
    /**
     * Tính toán và thanh toán hóa đơn
     * @param patient Thông tin bệnh nhân
     * @param visit Hồ sơ khám bệnh
     * @param insuranceType Loại bảo hiểm
     * @param paymentGateway Cổng thanh toán
     * @return Hóa đơn đã thanh toán
     */
    public Invoice calculateAndPay(Patient patient,
                                   VisitRecord visit,
                                   String insuranceType,
                                   String paymentGateway) {
        
        // 1. Validate bệnh nhân
        validatePatient(patient);
        
        // 2. Tính toán tổng phí khám
        double totalFee = calculateTotalFee(visit);
        
        // 3. Áp dụng giảm giá bảo hiểm
        InsuranceDiscountStrategy insuranceStrategy = insuranceFactory.getStrategy(insuranceType);
        totalFee = insuranceStrategy.applyDiscount(totalFee);
        
        // 4. Thực hiện thanh toán
        PaymentGateway gateway = paymentFactory.getGateway(paymentGateway);
        gateway.processPayment(patient, totalFee);
        
        // 5. Tạo hóa đơn
        Invoice invoice = new Invoice(patient, totalFee, "PAID");
        
        // 6. Gửi thông báo
        NotificationChannel notificationChannel = notificationFactory.getChannel("SMS");
        notificationChannel.sendNotification(patient, invoice);
        
        return invoice;
    }
    
    /**
     * Validate trạng thái bệnh nhân
     * @param patient Thông tin bệnh nhân
     */
    private void validatePatient(Patient patient) {
        if (!patient.isActive()) {
            throw new PatientInactiveException("Patient record locked: " + patient.getId());
        }
    }
    
    /**
     * Tính toán tổng phí khám
     * @param visit Hồ sơ khám bệnh
     * @return Tổng phí
     */
    private double calculateTotalFee(VisitRecord visit) {
        double totalFee = visit.getBaseFee();
        
        for (ServiceItem item : visit.getExtraServices()) {
            totalFee += item.getFee();
        }
        
        return totalFee;
    }
}
