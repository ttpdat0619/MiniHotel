package lab.gods.minihotel.config;

import lab.gods.minihotel.util.PasswordUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.bind.annotation.GetMapping;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new PasswordUtils();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                    // 1. Cho phép vào các trang giao diện cơ bản (View)
                    .requestMatchers("/login", "/register", "/error", "/admin/**", "/customer/**").permitAll()
                    // 2. Cho phép tải các file tĩnh
                    .requestMatchers("/css/**", "/js/**", "/images/**", "/webjars/**").permitAll()
                    // 3. Cho phép gọi API login/register
                    .requestMatchers("/api/auth/**").permitAll() 
                    // 4. Các API nghiệp vụ khác thì mới bắt buộc token
                    .anyRequest().authenticated());
        http.addFilterBefore(jwtAuthFilter(),
                org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public lab.gods.minihotel.config.JwtAuthFilter jwtAuthFilter() {
        return new lab.gods.minihotel.config.JwtAuthFilter();
    }
}
