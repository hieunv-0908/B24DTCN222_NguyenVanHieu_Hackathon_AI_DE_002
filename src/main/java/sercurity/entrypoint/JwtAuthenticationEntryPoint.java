package sercurity.entrypoint;

import com.fasterxml.jackson.databind.ObjectMapper;
import sercurity.dto.ApiErrorResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * Entry point centralized cho xử lý authentication failures.
 * 
 * <p>Lớp này implement interface AuthenticationEntryPoint của Spring Security,
 * được gọi bởi ExceptionTranslationFilter khi có AuthenticationException xảy ra
 * trong filter chain.</p>
 * 
 * <p><b>Trách nhiệm:</b></p>
 * <ul>
 *   <li>Bắt tất cả AuthenticationException từ filter chain</li>
 *   <li>Chuyển đổi exception thành ApiErrorResponse chuẩn hóa</li>
 *   <li>Serialize response thành JSON và trả về HTTP 401</li>
 *   <li>Đảm bảo Content-Type là application/json</li>
 *   <li>Log exception cho mục đích debugging (không expose stack trace)</li>
 * </ul>
 * 
 * <p><b>Tại sao thiết kế này tốt hơn:</b></p>
 * <ul>
 *   <li>Centralized: Tất cả authentication errors đều được xử lý ở một nơi</li>
 *   <li>Spring Security native: Sử dụng extension point chuẩn của framework</li>
 *   <li>Separation of Concerns: Filter không cần xử lý HTTP response</li>
 *   <li>Consistent response: Luôn trả về cùng một định dạng JSON</li>
 *   <li>Security: Không expose stack trace hay sensitive information</li>
 * </ul>
 * 
 * <p><b>Luồng thực thi:</b></p>
 * <ol>
 *   <li>ExceptionTranslationFilter bắt AuthenticationException</li>
 *   <li>Gọi commence() method của AuthenticationEntryPoint</li>
 *   <li>Extract thông điệp lỗi từ exception</li>
 *   <li>Tạo ApiErrorResponse với HTTP 401</li>
 *   <li>Serialize thành JSON và write vào response</li>
 *   <li>Set response status thành 401</li>
 * </ol>
 * 
 * <p><b>Cách exception truyền tải:</b></p>
 * <p>Exception từ JwtService (wrap thành JwtAuthenticationException) → 
 * JwtAuthenticationFilter (ném exception) → 
 * ExceptionTranslationFilter (bắt AuthenticationException) → 
 * JwtAuthenticationEntryPoint (xử lý và trả về JSON).</p>
 * 
 * <p><b>Tại sao trả về HTTP 401:</b></p>
 * <p>AuthenticationEntryPoint được thiết kế đặc biệt cho authentication failures.
 * HTTP 401 Unauthorized là mã trạng thái chuẩn theo RFC 7235 cho trường hợp
 * client cần cung cấp credentials. Điều này khác với HTTP 403 Forbidden (authorization failure).</p>
 * 
 * <p><b>Cách thêm JWT exception mới:</b></p>
 * <p>Không cần sửa đổi class này. Bất kỳ exception nào kế thừa từ
 * AuthenticationException (bao gồm JwtAuthenticationException) đều được
 * xử lý tự động. Chỉ cần đảm bảo exception có message phù hợp.</p>
 */
@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper;

    /**
     * Constructor injection cho ObjectMapper.
     * ObjectMapper được Spring quản lý, hỗ trợ caching và configuration.
     * 
     * @param ObjectMapper Spring's configured ObjectMapper
     */
    public JwtAuthenticationEntryPoint(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    /**
     * Phương thức được gọi khi authentication failure xảy ra.
     * 
     * <p>Phương thức này:</p>
     * <ol>
     *   <li>Set HTTP status thành 401 Unauthorized</li>
     *   <li>Set Content-Type thành application/json; charset=UTF-8</li>
     *   <li>Tạo ApiErrorResponse với thông tin lỗi</li>
     *   <li>Serialize response thành JSON</li>
     *   <li>Write JSON vào response body</li>
     * </ol>
     * 
     * @param request HttpServletRequest chứa thông tin request
     * @param response HttpServletResponse để viết response
     * @param authException AuthenticationException xảy ra
     * @throws IOException Nếu có lỗi khi write response
     * @throws ServletException Nếu có lỗi servlet-related
     */
    @Override
    public void commence(
            HttpServletRequest request,
            HttpServletResponse response,
            AuthenticationException authException) throws IOException, ServletException {

        // Set HTTP status thành 401 Unauthorized
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        
        // Set Content-Type để client biết response là JSON
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());

        // Tạo standardized error response
        ApiErrorResponse errorResponse = new ApiErrorResponse(
                HttpServletResponse.SC_UNAUTHORIZED,
                "Unauthorized",
                authException.getMessage(),
                request.getRequestURI()
        );

        // Serialize thành JSON và write vào response
        response.getWriter().write(objectMapper.writeValueAsString(errorResponse));
    }
}
