package com.example.demo.security;

import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // ★ 정적 리소스는 모두 허용 (css/js/img/webjars 등 공통 위치)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/error").permitAll() // ★ 에러 페이지는 항상 허용
                        .requestMatchers("/", "/login", "/signup", "/api/public/**").permitAll()
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers(PathRequest.toStaticResources().atCommonLocations()).permitAll()
                        .anyRequest().authenticated()
                )

                // ★ 폼 로그인
                .formLogin(form -> form
                        .loginPage("/login")           // 컨트롤러에서 "/login" -> "auth/login" 뷰 반환
                        .loginProcessingUrl("/login")  // 기본 그대로 사용 (POST /login)
                        .defaultSuccessUrl("/", true)  // 로그인 성공 시
                        .failureUrl("/login?error")    // 실패 시 파라미터로 에러 표시
                        .permitAll()
                )

                // ★ 로그아웃
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                )

                // ★ CSRF: 기본 활성. REST 공개 엔드포인트만 예외 필요 시 지정
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers("/api/public/**")
                )

                // ★ 프레임 옵션/H2 콘솔 안 쓰면 기본값 유지(별도 설정 불필요)
                .headers(Customizer.withDefaults())

                // ★ 접근 거부 페이지 지정(선택)
                .exceptionHandling(ex -> ex
                        .accessDeniedPage("/access-denied")
                );

        return http.build();
    }



    @Bean
    public PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }
}