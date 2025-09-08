package com.example.demo.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration

public class UserSecurityConfiguration {
	@Autowired
	JwtAuthndicator jwtAuthndicator;
	
	@Bean
	public SecurityFilterChain securityapp(HttpSecurity http) throws Exception {
	  return  http.csrf(csrf -> csrf.disable())
	        .authorizeHttpRequests(auth -> auth
	            .requestMatchers("/customer/customerregiseter", "/customer/login/**").permitAll()
	            //.requestMatchers("/customer/viewall").authenticated()
	            .anyRequest().authenticated()
	        )
	        .addFilterBefore(jwtAuthndicator, UsernamePasswordAuthenticationFilter.class).

	    build();
		
	}	 


}
