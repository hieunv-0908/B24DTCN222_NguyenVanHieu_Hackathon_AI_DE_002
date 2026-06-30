package sercurity.exception;

import org.springframework.security.core.AuthenticationException;

/**
 * Exception tùy chỉnh cho các lỗi liên quan đến JWT authentication.
 * 
 * <p>Lớp này tồn tại để đóng gói tất cả các JWT-related exceptions
 * (MalformedJwtException, ExpiredJwtException, v.v.) vào một loại exception
 * mà Spring Security có thể hiểu và xử lý thông qua AuthenticationEntryPoint.</p>
 * 
 * <p><b>Trách nhiệm:</b></p>
 * <ul>
 *   <li>Kế thừa từ AuthenticationException để Spring Security nhận diện</li>
 *   <li>Đóng gói nguyên nhân gốc rễ (root cause) của lỗi JWT</li>
 *   <li>Cung cấp thông điệp lỗi thân thiện với người dùng</li>
 * </ul>
 * 
 * <p><b>Tại sao thiết kế này tốt hơn:</b></p>
 * <ul>
 *   <li>Tính nhất quán: Tất cả JWT errors đều được chuyển thành cùng một loại exception</li>
 *   <li>Tách biệt: JWT library exceptions không bị lộ ra ngoài security layer</li>
 *   <li>Khả năng mở rộng: Có thể thêm các trường mới (errorCode, errorType) mà không ảnh hưởng client</li>
 *   <li>Spring Security native: AuthenticationException được ExceptionTranslationFilter tự động bắt</li>
 * </ul>
 * 
 * <p><b>Luồng thực thi:</b></p>
 * <ol>
 *   <li>JwtService bắt exception từ JWT library (ví dụ: MalformedJwtException)</li>
 *   <li>JwtService wrap exception này vào JwtAuthenticationException</li>
 *   <li>JwtAuthenticationFilter ném JwtAuthenticationException</li>
 *   <li>ExceptionTranslationFilter bắt và chuyển cho AuthenticationEntryPoint</li>
 *   <li>AuthenticationEntryPoint trả về HTTP 401 với JSON response</li>
 * </ol>
 * 
 * <p><b>Cách exception truyền tải:</b></p>
 * <p>Exception truyền từ JwtService → JwtAuthenticationFilter → ExceptionTranslationFilter
 * → AuthenticationEntryPoint. Mỗi lớp chỉ xử lý trách nhiệm của mình.</p>
 * 
 * <p><b>Tại sao trả về HTTP 401:</b></p>
 * <p>Vì đây là AuthenticationException, Spring Security tự động ánh xạ sang HTTP 401.
 * Đây là hành vi chuẩn của framework và phù hợp với RFC 7235.</p>
 * 
 * <p><b>Cách thêm JWT exception mới:</b></p>
 * <p>Không cần sửa đổi class này. Chỉ cần thêm catch block mới trong JwtService
 * và wrap exception đó vào JwtAuthenticationException. AuthenticationEntryPoint
 * sẽ tự động xử lý.</p>
 */
public class JwtAuthenticationException extends AuthenticationException {

    /**
     * Constructor mặc định với thông điệp lỗi.
     * 
     * @param message Thông điệp lỗi thân thiện với người dùng
     */
    public JwtAuthenticationException(String message) {
        super(message);
    }

    /**
     * Constructor với thông điệp lỗi và nguyên nhân gốc rễ.
     * 
     * @param message Thông điệp lỗi thân thiện với người dùng
     * @param cause Exception gốc rễ từ JWT library
     */
    public JwtAuthenticationException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructor chỉ với nguyên nhân gốc rễ.
     * Sử dụng khi muốn hiển thị message của cause.
     * 
     * @param cause Exception gốc rễ từ JWT library
     */
    public JwtAuthenticationException(Throwable cause) {
        super(cause.getMessage(), cause);
    }
}
