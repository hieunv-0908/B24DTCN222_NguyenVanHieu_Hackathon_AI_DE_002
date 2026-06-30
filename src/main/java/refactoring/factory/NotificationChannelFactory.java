package refactoring.factory;

import refactoring.notification.NotificationChannel;
import refactoring.notification.SMSNotificationChannel;

import java.util.Map;
import java.util.HashMap;

/**
 * Factory tạo kênh thông báo
 * Áp dụng Factory Pattern để đóng gói logic tạo object
 */
public class NotificationChannelFactory {
    
    private final Map<String, NotificationChannel> channels;
    
    // Dependency Injection qua constructor
    public NotificationChannelFactory() {
        this.channels = new HashMap<>();
        registerDefaultChannels();
    }
    
    /**
     * Đăng ký các kênh mặc định
     * Có thể mở rộng để đăng ký thêm kênh mới
     */
    private void registerDefaultChannels() {
        channels.put("SMS", new SMSNotificationChannel());
    }
    
    /**
     * Lấy kênh thông báo theo tên
     * @param channelName Tên kênh
     * @return Kênh tương ứng
     */
    public NotificationChannel getChannel(String channelName) {
        NotificationChannel channel = channels.get(channelName);
        if (channel == null) {
            throw new IllegalArgumentException("Notification channel not supported: " + channelName);
        }
        
        return channel;
    }
    
    /**
     * Đăng ký kênh mới (cho phép mở rộng)
     * @param channelName Tên kênh
     * @param channel Kênh tương ứng
     */
    public void registerChannel(String channelName, NotificationChannel channel) {
        channels.put(channelName, channel);
    }
}
