package refactoring.notification;

import refactoring.domain.Patient;
import refactoring.domain.Invoice;

/**
 * Kênh thông báo - Strategy Pattern
 * Mỗi kênh thực hiện logic gửi thông báo riêng biệt
 */
public interface NotificationChannel {
    
    /**
     * Gửi thông báo hóa đơn cho bệnh nhân
     * @param patient Thông tin bệnh nhân
     * @param invoice Hóa đơn cần thông báo
     */
    void sendNotification(Patient patient, Invoice invoice);
    
    /**
     * Tên kênh thông báo
     * @return Tên kênh
     */
    String getChannelName();
}
