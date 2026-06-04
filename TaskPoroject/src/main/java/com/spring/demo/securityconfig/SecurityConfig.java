package com.spring.demo.securityconfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.spring.demo.security.JwtAuthenticationFilter;

@Configuration
public class SecurityConfig {
	
	@Autowired
	private JwtAuthenticationFilter jwtAuthenticationFilter;
	
	@Bean
	public PasswordEncoder passwordEncoder() {
	    return new BCryptPasswordEncoder();
	}
	
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            // Disable CSRF for REST APIs
            .csrf(csrf -> csrf.disable())

            
            // Authorize requests
            .authorizeHttpRequests(auth -> auth

            		
                // Public APIs (No Authentication Required)
                .requestMatchers(
                        "/",
                        "/login",
                        "/register",
                        "/api/public/**"
                ).permitAll()
                
                
                .requestMatchers(HttpMethod.POST,"/api/auth/**").permitAll()

                // All other APIs require authentication
                .anyRequest().authenticated()
            )

            // Enable form login
            .formLogin(form -> form
                .permitAll()
            )

            // Enable logout
            .logout(logout -> logout
                .permitAll()
            );
        
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
    
    @Bean
    public AuthenticationManager authenticationManager(
    		AuthenticationConfiguration authenticationConfiguration
    		) throws Exception{
    	
    	
    	return authenticationConfiguration.getAuthenticationManager();
    }
    
    
}