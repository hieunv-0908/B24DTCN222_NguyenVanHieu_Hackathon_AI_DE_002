package refactoring.notification;

import refactoring.domain.Patient;
import refactoring.domain.Invoice;

/**
 * Kênh thông báo Email
 * Gửi email cho bệnh nhân
 * Đây là class mới - KHÔNG sửa đổi class nào khác
 */
public class EmailNotificationChannel implements NotificationChannel {
    
    @Override
    public void sendNotification(Patient patient, Invoice invoice) {
        System.out.println("Sending email to patient " + patient.getName() + " for billing info...");
        System.out.println("Email: invoice@" + patient.getId() + ".clinic.com");
        System.out.println("Subject: Invoice #" + invoice.getInvoiceNumber());
        System.out.println("Body: Your invoice amount is " + invoice.getTotalAmount() + " VND - Status: " + invoice.getStatus());
    }
    
    @Override
    public String getChannelName() {
        return "Email";
    }
}
