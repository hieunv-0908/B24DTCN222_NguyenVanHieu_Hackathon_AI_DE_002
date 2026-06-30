package sercurity.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

/**
 * DTO chuẩn hóa cho tất cả các phản hồi lỗi API của hệ thống.
 * 
 * <p>Lớp này tồn tại để đảm bảo tính nhất quán của phản hồi lỗi trên toàn bộ hệ thống.
 * Mọi endpoint trả về lỗi đều sử dụng cùng một định dạng JSON, giúp client dễ dàng xử lý
 * và hiển thị thông báo lỗi cho người dùng cuối.</p>
 * 
 * <p><b>Trách nhiệm:</b></p>
 * <ul>
 *   <li>Đóng gói thông tin lỗi theo định dạng chuẩn</li>
 *   <li>Cung cấp timestamp theo chuẩn ISO 8601</li>
 *   <li>Trả về mã trạng thái HTTP, loại lỗi, thông điệp và đường dẫn request</li>
 * </ul>
 * 
 * <p><b>Tại sao thiết kế này tốt hơn:</b></p>
 * <ul>
 *   <li>Tính nhất quán: Client chỉ cần xử lý một định dạng JSON duy nhất</li>
 *   <li>Khả năng mở rộng: Có thể thêm các trường mới mà không ảnh hưởng client hiện tại</li>
 *   <li>An toàn: Sử dụng @JsonInclude để không lộ null values</li>
 *   <li>Chuẩn quốc tế: Timestamp theo ISO 8601 với timezone</li>
 * </ul>
 * 
 * <p><b>Luồng thực thi:</b></p>
 * <ol>
 *   <li>Exception xảy ra trong hệ thống</li>
 *   <li>AuthenticationEntryPoint hoặc @ExceptionHandler bắt exception</li>
 *   <li>Tạo instance ApiErrorResponse với thông tin lỗi</li>
 *   <li>Serialize thành JSON và trả về client với HTTP 401</li>
 * </ol>
 * 
 * <p><b>Cách exception truyền tải:</b></p>
 * <p>Exception được bắt ở AuthenticationEntryPoint, thông điệp lỗi được trích xuất
 * và ánh xạ sang message thân thiện với người dùng. Không có stack trace được trả về
 * để bảo mật theo OWASP.</p>
 * 
 * <p><b>Tại sao trả về HTTP 401:</b></p>
 * <p>HTTP 401 Unauthorized là mã trạng thái chuẩn cho authentication failures.
 * Client có thể phân biệt giữa authentication errors (401) và authorization errors (403).</p>
 * 
 * <p><b>Cách thêm JWT exception mới:</b></p>
 * <p>Không cần sửa đổi class này. Chỉ cần thêm exception mới vào JwtService,
 * AuthenticationEntryPoint sẽ tự động xử lý và trả về cùng định dạng.</p>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiErrorResponse {

    /**
     * Thời điểm lỗi xảy ra theo chuẩn ISO 8601 với timezone.
     * Giúp client hiển thị thời gian chính xác theo múi giờ của người dùng.
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSZ")
    private final ZonedDateTime timestamp;

    /**
     * Mã trạng thái HTTP (ví dụ: 401, 403, 500).
     * Giúp client xác định loại lỗi và xử lý phù hợp.
     */
    private final int status;

    /**
     * Tên lỗi theo chuẩn HTTP (ví dụ: "Unauthorized", "Forbidden").
     * Là tiêu chuẩn RFC 7231, giúp hiểu rõ loại lỗi.
     */
    private final String error;

    /**
     * Thông điệp lỗi chi tiết nhưng thân thiện với người dùng.
     * Không chứa thông tin nhạy cảm hay stack trace.
     */
    private final String message;

    /**
     * Đường dẫn của request gây ra lỗi.
     * Giúp client và developer xác định endpoint có vấn đề.
     */
    private final String path;

    /**
     * Constructor đầy đủ cho ApiErrorResponse.
     * 
     * @param status Mã trạng thái HTTP
     * @param error Tên lỗi theo chuẩn HTTP
     * @param message Thông điệp lỗi thân thiện
     * @param path Đường dẫn request
     */
    public ApiErrorResponse(int status, String error, String message, String path) {
        this.timestamp = ZonedDateTime.now(ZoneId.of("UTC"));
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
    }

    /**
     * Constructor rút gọn cho các trường hợp không cần path.
     * Sử dụng khi path không có sẵn hoặc không cần thiết.
     */
    public ApiErrorResponse(int status, String error, String message) {
        this(status, error, message, null);
    }

    // Getters - Jackson cần các getter này để serialize thành JSON

    public ZonedDateTime getTimestamp() {
        return timestamp;
    }

    public int getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }

    public String getMessage() {
        return message;
    }

    public String getPath() {
        return path;
    }

    @Override
    public String toString() {
        return "ApiErrorResponse{" +
                "timestamp=" + timestamp +
                ", status=" + status +
                ", error='" + error + '\'' +
                ", message='" + message + '\'' +
                ", path='" + path + '\'' +
                '}';
    }
}
