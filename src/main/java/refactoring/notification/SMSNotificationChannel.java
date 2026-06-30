package refactoring.notification;

import refactoring.domain.Patient;
import refactoring.domain.Invoice;

/**
 * Kênh thông báo SMS
 * Gửi tin nhắn về số điện thoại bệnh nhân
 */
public class SMSNotificationChannel implements NotificationChannel {
    
    @Override
    public void sendNotification(Patient patient, Invoice invoice) {
        System.out.println("Sending SMS to " + patient.getPhone() + " for billing info...");
        System.out.println("Invoice #" + invoice.getInvoiceNumber() + " - Amount: " + invoice.getTotalAmount() + " VND - Status: " + invoice.getStatus());
    }
    
    @Override
    public String getChannelName() {
        return "SMS";
    }
}
