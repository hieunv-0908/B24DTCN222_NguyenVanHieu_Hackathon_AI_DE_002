package sercurity;

import sercurity.exception.JwtAuthenticationException;
import sercurity.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

/**
 * Filter chịu trách nhiệm xác thực JWT token từ mỗi HTTP request.
 * 
 * <p>Lớp này kế thừa từ OncePerRequestFilter của Spring, đảm bảo filter
 * chỉ được thực thi một lần cho mỗi request. Filter này nằm trong Spring Security
 * filter chain và chịu trách nhiệm:</p>
 * 
 * <p><b>Trách nhiệm:</b></p>
 * <ul>
 *   <li>Extract JWT token từ Authorization header</li>
 *   <li>Delegates token validation cho JwtService</li>
 *   <li>Tạo Authentication object nếu token hợp lệ</li>
 *   <li>Set Authentication vào SecurityContext</li>
 *   <li>Ném JwtAuthenticationException nếu token invalid</li>
 * </ul>
 * 
 * <p><b>Tại sao thiết kế này tốt hơn:</b></p>
 * <ul>
 *   <li>Single Responsibility: Chỉ xử lý authentication, không xử lý exception hay HTTP response</li>
 *   <li>Delegation: JWT logic được delegate cho JwtService, dễ test và tái sử dụng</li>
 *   <li>Fail Fast: Exception được ném ngay lập tức, Spring Security sẽ xử lý</li>
 *   <li>No try-catch: Không bắt exception trong filter, để ExceptionTranslationFilter xử lý</li>
 *   <li>Constructor Injection: JwtService được inject, dễ mock cho unit test</li>
 * </ul>
 * 
 * <p><b>Luồng thực thi:</b></p>
 * <ol>
 *   <li>Request đến filter</li>
 *   <li>Extract Authorization header</li>
 *   <li>Kiểm tra header có bắt đầu bằng "Bearer " không</li>
 *   <li>Extract token từ header</li>
 *   <li>Gọi JwtService.extractUsername(token)</li>
 *   <li>Nếu thành công, tạo UsernamePasswordAuthenticationToken</li>
 *   <li>Set vào SecurityContextHolder</li>
 *   <li>Chain tiếp tục với filter tiếp theo</li>
 * </ol>
 * 
 * <p><b>Cách exception truyền tải:</b></p>
 * <p>Nếu JwtService ném JwtAuthenticationException, exception này truyền ra khỏi filter
 * mà không bị bắt. ExceptionTranslationFilter (một filter khác trong chain) sẽ bắt
 * AuthenticationException và gọi AuthenticationEntryPoint để trả về HTTP 401.</p>
 * 
 * <p><b>Tại sao không try-catch trong filter:</b></p>
 * <p>Theo Spring Security architecture, exception handling nên được tập trung ở
 * AuthenticationEntryPoint, không phân tán trong các filter. Điều này đảm bảo:
 * - Tính nhất quán của error response
 * - Dễ maintain và extend
 * - Tuân thủ Single Responsibility Principle</p>
 * 
 * <p><b>Cách thêm JWT exception mới:</b></p>
 * <p>Không cần sửa đổi filter. Chỉ cần thêm catch block trong JwtService và wrap
 * exception thành JwtAuthenticationException. Filter sẽ tự động ném exception đó
 * và Spring Security sẽ xử lý.</p>
 */
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    /**
     * Constructor injection cho JwtService.
     * Sử dụng constructor injection thay vì field injection để:
     * - Bắt buộc dependency khi tạo instance
     * - Dễ mock cho unit test
     * - Hỗ trợ immutability
     * 
     * @param jwtService Service xử lý JWT logic
     */
    public JwtAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    /**
     * Phương thức chính của filter, được gọi cho mỗi request.
     * 
     * <p>Phương thức này:</p>
     * <ol>
     *   <li>Extract Authorization header</li>
     *   <li>Validate và parse JWT token</li>
     *   <li>Set Authentication vào SecurityContext nếu valid</li>
     *   <li>Chain đến filter tiếp theo</li>
     * </ol>
     * 
     * <p><b>Quan trọng:</b> Phương thức này KHÔNG bắt exception.
     * Tất cả JWT exceptions sẽ truyền lên và được ExceptionTranslationFilter xử lý.</p>
     * 
     * @param request HttpServletRequest
     * @param response HttpServletResponse
     * @param filterChain FilterChain để chain đến filter tiếp theo
     * @throws ServletException Nếu có servlet-related error
     * @throws IOException Nếu có I/O error
     */
    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        // Chỉ xử lý nếu Authorization header tồn tại và có định dạng Bearer token
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);

            try {
                // Delegate token validation cho JwtService
                // JwtService sẽ ném JwtAuthenticationException nếu token invalid
                String username = jwtService.extractUsername(token);

                // Chỉ set authentication nếu chưa có trong SecurityContext
                if (username != null && 
                    SecurityContextHolder.getContext().getAuthentication() == null) {
                    
                    // Tạo Authentication object với authorities
                    // Trong production, authorities nên được load từ database hoặc token claims
                    Authentication authentication = new UsernamePasswordAuthenticationToken(
                            username,
                            null,
                            Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"))
                    );

                    // Set vào SecurityContext
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            } catch (JwtAuthenticationException e) {
                // Ném lại exception để ExceptionTranslationFilter xử lý
                // KHÔNG catch và xử lý ở đây
                throw e;
            }
        }

        // Luôn chain đến filter tiếp theo
        filterChain.doFilter(request, response);
    }
}