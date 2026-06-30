package sercurity.config;

import sercurity.entrypoint.JwtAuthenticationEntryPoint;
import com.rikkei.security.filter.JwtAuthenticationFilter;
import sercurity.service.JwtService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Cấu hình Spring Security cho ứng dụng.
 * 
 * <p>Lớp này chịu trách nhiệm cấu hình toàn bộ Spring Security filter chain,
 * bao gồm:</p>
 * 
 * <p><b>Trách nhiệm:</b></p>
 * <ul>
 *   <li>Định nghĩa SecurityFilterChain</li>
 *   <li>Đăng ký JwtAuthenticationFilter vào filter chain</li>
 *   <li>Cấu hình AuthenticationEntryPoint</li>
 *   <li>Định nghĩa các endpoint cần authentication và không cần</li>
 *   <li>Cấu hình session management (stateless cho JWT)</li>
 *   <li>Tắt CSRF protection (không cần cho stateless API)</li>
 * </ul>
 * 
 * <p><b>Tại sao thiết kế này tốt hơn:</b></p>
 * <ul>
 *   <li>Centralized configuration: Tất cả security config ở một nơi</li>
 *   <li>Type-safe: Sử dụng builder pattern với compile-time checking</li>
 *   <li>Declarative: Security rules được định nghĩa rõ ràng</li>
 *   <li>Flexible: Dễ thêm filter, handler, hoặc rule mới</li>
 *   <li>Spring Security native: Sử dụng extension points chuẩn của framework</li>
 * </ul>
 * 
 * <p><b>Luồng thực thi:</b></p>
 * <ol>
 *   <li>Spring Boot khởi tạo SecurityConfig</li>
 *   <li>Tạo JwtService bean</li>
 *   <li>Tạo JwtAuthenticationFilter bean với JwtService</li>
 *   <li>Tạo JwtAuthenticationEntryPoint bean</li>
 *   <li>Cấu hình SecurityFilterChain với các filter và handler</li>
 *   <li>Filter chain được áp dụng cho tất cả HTTP requests</li>
 * </ol>
 * 
 * <p><b>Cách exception truyền tải:</b></p>
 * <p>SecurityConfig cấu hình AuthenticationEntryPoint. Khi exception xảy ra
 * trong filter chain, ExceptionTranslationFilter sẽ tự động gọi entry point này
 * để xử lý và trả về response.</p>
 * 
 * <p><b>Tại sao trả về HTTP 401:</b></p>
 * <p>AuthenticationEntryPoint được cấu hình trong SecurityConfig sẽ xử lý
 * tất cả AuthenticationException và trả về HTTP 401. Đây là hành vi mặc định
 * của Spring Security khi có authentication failure.</p>
 * 
 * <p><b>Cách thêm JWT exception mới:</b></p>
 * <p>Không cần sửa đổi SecurityConfig. Bất kỳ exception nào kế thừa từ
 * AuthenticationException đều được xử lý bởi AuthenticationEntryPoint đã cấu hình.</p>
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtService jwtService;
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    /**
     * Constructor injection cho dependencies.
     * Sử dụng constructor injection để đảm bảo tất cả dependencies
     * có sẵn khi SecurityConfig được khởi tạo.
     * 
     * @param jwtService Service xử lý JWT logic
     * @param jwtAuthenticationEntryPoint Entry point xử lý authentication failures
     */
    public SecurityConfig(JwtService jwtService, 
                         JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint) {
        this.jwtService = jwtService;
        this.jwtAuthenticationEntryPoint = jwtAuthenticationEntryPoint;
    }

    /**
     * Cấu hình SecurityFilterChain - chain của các security filters.
     * 
     * <p>Phương thức này cấu hình:</p>
     * <ul>
     *   <li>Tắt CSRF (không cần cho stateless JWT API)</li>
     *   <li>Set session management thành STATELESS (không dùng HTTP session)</li>
     *   <li>Định nghĩa các public endpoints (không cần authentication)</li>
     *   <li>Định nghĩa các protected endpoints (cần authentication)</li>
     *   <li>Đăng ký JwtAuthenticationFilter trước UsernamePasswordAuthenticationFilter</li>
     *   <li>Cấu hình AuthenticationEntryPoint cho authentication failures</li>
     * </ul>
     * 
     * <p><b>Vị trí của JwtAuthenticationFilter:</b></p>
     * <p>Filter được đặt trước UsernamePasswordAuthenticationFilter để JWT token
     * được xử lý trước khi Spring Security kiểm tra form-based authentication.</p>
     * 
     * @param http HttpSecurity builder
     * @return SecurityFilterChain đã cấu hình
     * @throws Exception Nếu có lỗi khi cấu hình
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Tắt CSRF protection vì chúng ta sử dụng JWT (stateless)
            .csrf(csrf -> csrf.disable())
            
            // Cấu hình exception handling
            .exceptionHandling(exception -> exception
                .authenticationEntryPoint(jwtAuthenticationEntryPoint)
            )
            
            // Cấu hình session management thành stateless
            // JWT không cần HTTP session, token chứa tất cả thông tin cần thiết
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            
            // Định nghĩa authorization rules
            .authorizeHttpRequests(auth -> auth
                // Public endpoints - không cần authentication
                .requestMatchers("/api/auth/**", "/api/public/**").permitAll()
                .requestMatchers("/actuator/health").permitAll()
                
                // Swagger/OpenAPI endpoints (cho development)
                .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
                
                // Tất cả các request khác đều cần authentication
                .anyRequest().authenticated()
            );
        
        // Thêm JwtAuthenticationFilter vào filter chain
        // Filter này sẽ chạy trước UsernamePasswordAuthenticationFilter
        http.addFilterBefore(
            jwtAuthenticationFilter(),
            UsernamePasswordAuthenticationFilter.class
        );
        
        return http.build();
    }

    /**
     * Tạo JwtAuthenticationFilter bean.
     * 
     * <p>Filter này được inject vào SecurityFilterChain và sẽ xử lý
     * JWT token từ mỗi HTTP request.</p>
     * 
     * @return JwtAuthenticationFilter instance
     */
    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter() {
        return new JwtAuthenticationFilter(jwtService);
    }
}
