package com.example.demo.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import com.example.demo.exception.AccessDeniedException;
import com.example.demo.exception.UnauthorizedException;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	@Autowired
	private HandlerExceptionResolver handlerExceptionResolver;
	
	@Bean
	public SecurityFilterChain securityFilterChain(
	    		HttpSecurity http,
	    		JwtFilter jwtFilter) throws Exception {
	    	
	    http.cors(Customizer.withDefaults())
	        .csrf(csrf -> csrf.disable())
	        .authorizeHttpRequests(auth -> auth
	            .requestMatchers("/login").permitAll()
	            .requestMatchers("/admin/**").hasRole("ADMIN")
	            .requestMatchers("/role/**").hasRole("ADMIN")
	            .requestMatchers("/permission/**").hasRole("ADMIN")
	            .requestMatchers("/user/**").hasAnyRole("USER","ADMIN")
	            .anyRequest().permitAll()
	        )
	        .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

	    http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
	    
	    http.exceptionHandling(ex -> ex
	            .accessDeniedHandler((request, response, accessDeniedException) -> {
	            	handlerExceptionResolver.resolveException(
	                    request, response, null,
	                    new AccessDeniedException("ACCESS DENIED")
	                );
	            })
	            .authenticationEntryPoint((request, response, authException) -> {
	            	handlerExceptionResolver.resolveException(
	                    request, response, null,
	                    new UnauthorizedException("UNAUTHORIZED")
	                );
	            })
	    );
	    return http.build();
	}

	@Bean
	public AuthenticationManager authenticationManager(
			AuthenticationConfiguration config) throws Exception {
		
	    return config.getAuthenticationManager();
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
	    return new BCryptPasswordEncoder();
	}
}
