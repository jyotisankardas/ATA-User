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
		http.csrf(rez->rez.disable()).
		authorizeHttpRequests(sec->
		sec.requestMatchers("/customer/customerregiseter","/customer/login/**")
				.permitAll()
		.anyRequest()
				//.requestMatchers("/customer/booking")
				.authenticated())
		.addFilterBefore(jwtAuthndicator, UsernamePasswordAuthenticationFilter.class);
		return http.build();		
	}
	
//	@Bean
//	public PasswordEncoder passwordEncoder() {
//		return new BCryptPasswordEncoder();
//	}
	 
	 
//		@Bean
//		public JwtAuthndicator jwtAuthenticationFilter(Jwtutill jwtUtil) {
//			return new JwtAuthndicator(jwtUtil);
//		}
//	 
//		@Bean
//		SecurityFilterChain filterChain(HttpSecurity http ,JwtAuthndicator jwtAuthenticationFilter) throws Exception {
//	 
//			http.csrf(csrf -> csrf.disable())
//					.authorizeHttpRequests(
//							auth -> auth.requestMatchers("/customer/login/**","/customer/customerregiseter").permitAll().anyRequest().authenticated())
//					//.addFilterAfter(jwtUsernamePwdFilter, UsernamePasswordAuthenticationFilter.class)
//					.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
//					
//					
//			
//					//.formLogin(Customizer.withDefaults());
//			return http.build();
//	 
//		}
//	 
//		@Bean
//		public Jwtutill jwtUtil() {
//			return new Jwtutill();
//		}
//	 


}
