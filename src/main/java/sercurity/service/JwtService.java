package sercurity.service;

import sercurity.exception.JwtAuthenticationException;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SecurityException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * Service chịu trách nhiệm xử lý tất cả các thao tác liên quan đến JWT.
 * 
 * <p>Lớp này tồn tại để tách biệt logic JWT khỏi filter, giúp:
 * - Dễ test unit test
 * - Dễ tái sử dụng ở nhiều nơi
 * - Dễ thay đổi JWT library implementation</p>
 * 
 * <p><b>Trách nhiệm:</b></p>
 * <ul>
 *   <li>Parse và validate JWT token</li>
 *   <li>Trích xuất username từ token</li>
 *   <li>Kiểm tra token expiration</li>
 *   <li>Xử lý tất cả JWT-related exceptions</li>
 * </ul>
 * 
 * <p><b>Tại sao thiết kế này tốt hơn:</b></p>
 * <ul>
 *   <li>Single Responsibility: Chỉ xử lý JWT, không xử lý HTTP hay security context</li>
 *   <li>Dependency Injection: Secret key được inject qua @Value, dễ cấu hình</li>
 *   <li>Centralized exception handling: Tất cả JWT exceptions đều được xử lý ở đây</li>
 *   <li>Testability: Có thể mock service để test filter</li>
 * </ul>
 * 
 * <p><b>Luồng thực thi:</b></p>
 * <ol>
 *   <li>Filter gọi extractUsername(token)</li>
 *   <li>Service parse token với secret key</li>
 *   <li>Nếu có exception, wrap thành JwtAuthenticationException</li>
 *   <li>Trả về username nếu thành công</li>
 * </ol>
 * 
 * <p><b>Cách exception truyền tải:</b></p>
 * <p>Tất cả JWT exceptions (MalformedJwtException, ExpiredJwtException, v.v.)
 * được bắt và wrap thành JwtAuthenticationException. Exception này sau đó
 * truyền lên filter và được Spring Security xử lý.</p>
 * 
 * <p><b>Tại sao trả về HTTP 401:</b></p>
 * <p>Service không trực tiếp trả về HTTP. Service ném JwtAuthenticationException,
 * Spring Security sẽ ánh xạ thành HTTP 401 thông qua AuthenticationEntryPoint.</p>
 * 
 * <p><b>Cách thêm JWT exception mới:</b></p>
 * <p>Thêm catch block mới trong extractUsername() và wrap exception đó
 * vào JwtAuthenticationException với thông điệp phù hợp. Không cần sửa
 * filter hay entry point.</p>
 */
@Service
public class JwtService {

    @Value("${jwt.secret:rikkei_default_secret_key_change_in_production}")
    private String secretKey;

    @Value("${jwt.expiration:86400000}") // 24 hours in milliseconds
    private long jwtExpiration;

    /**
     * Trích xuất username từ JWT token.
     * 
     * @param token JWT token từ Authorization header
     * @return Username từ token
     * @throws JwtAuthenticationException Nếu token invalid, expired, hoặc malformed
     */
    public String extractUsername(String token) {
        try {
            Claims claims = Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
            
            return claims.getSubject();
            
        } catch (ExpiredJwtException e) {
            // Token đã hết hạn
            throw new JwtAuthenticationException("JWT token has expired", e);
            
        } catch (UnsupportedJwtException e) {
            // Token không được hỗ trợ (ví dụ: sai algorithm)
            throw new JwtAuthenticationException("JWT token is unsupported", e);
            
        } catch (MalformedJwtException e) {
            // Token malformed (sai format, thiếu phần, v.v.)
            throw new JwtAuthenticationException("Invalid JWT token format", e);
            
        } catch (SecurityException e) {
            // Signature không hợp lệ (token bị thay đổi hoặc sai secret key)
            throw new JwtAuthenticationException("JWT signature validation failed", e);
            
        } catch (IllegalArgumentException e) {
            // Token null hoặc empty
            throw new JwtAuthenticationException("JWT token cannot be null or empty", e);
            
        } catch (JwtException e) {
            // Bất kỳ JWT exception nào khác
            throw new JwtAuthenticationException("JWT token validation failed", e);
        }
    }

    /**
     * Kiểm tra xem token có hợp lệ hay không.
     * 
     * @param token JWT token cần kiểm tra
     * @return true nếu token hợp lệ, false nếu không
     */
    public boolean isTokenValid(String token) {
        try {
            extractUsername(token);
            return true;
        } catch (JwtAuthenticationException e) {
            return false;
        }
    }

    /**
     * Tạo JWT signing key từ secret key string.
     * Sử dụng HS256 algorithm với key đủ dài (256 bits).
     * 
     * @return SecretKey cho JWT signing
     */
    private SecretKey getSigningKey() {
        byte[] keyBytes = secretKey.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    /**
     * Tạo JWT token cho username.
     * Phương thức này có thể được sử dụng khi user login thành công.
     * 
     * @param username Username cần tạo token
     * @return JWT token string
     */
    public String generateToken(String username) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + jwtExpiration);

        return Jwts.builder()
                .subject(username)
                .issuedAt(now)
                .expiration(expiryDate)
                .signWith(getSigningKey())
                .compact();
    }
}
