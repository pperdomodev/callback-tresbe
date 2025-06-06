package com.tresbe_redsis.back.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationEntryPoint;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    	http
        .csrf(csrf -> csrf.disable())
        .authorizeHttpRequests(requests -> requests
            .requestMatchers(
                "/dataPayCallBack/swagger-ui.html",
                "/dataPayCallBack/swagger-ui/**",
                "/dataPayCallBack/api-docs/**"
            ).permitAll()
            .requestMatchers("/api/**").authenticated()
            .anyRequest().permitAll()
        )
        .httpBasic(basic -> basic
                .authenticationEntryPoint(customBasicAuthEntryPoint())
            );
    return http.build();
    }
    
    @Bean
    BasicAuthenticationEntryPoint customBasicAuthEntryPoint() {
        return new BasicAuthenticationEntryPoint() {
            @Override
            public void commence(HttpServletRequest request, HttpServletResponse response,
                               AuthenticationException authException) throws IOException {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write("""
                    {
                        "State": "003",
                        "Message": "Autenticación fallida",
                        "data": { "Id": "null"}
                    }
                    """);
            }

            @Override
            public void afterPropertiesSet() {
                setRealmName("TresbeRedSIS");
                super.afterPropertiesSet();
            }
        };
    }

}
