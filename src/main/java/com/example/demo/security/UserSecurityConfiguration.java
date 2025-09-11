package com.example.demo.security;
 
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
 
@Configuration
public class UserSecurityConfiguration {
	
	
		@Bean
		public JwtAuthndicator jwtAuthenticationFilter(Jwtutill jwtUtil) {
			System.out.println("2");
			return new JwtAuthndicator(jwtUtil);
		}
	
		@Bean
		SecurityFilterChain filterChain(HttpSecurity http ,JwtAuthndicator jwtAuthenticationFilter) throws Exception {
			System.out.println("3");
			http.csrf(csrf -> csrf.disable())
				.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
					.authorizeHttpRequests(
							auth -> auth.requestMatchers("/customer/login/**","/customer/customerregiseter").permitAll()
						
							//.requestMatchers("/customer/viewall").authenticated()
					//.anyRequest().hasRole("ADMIN"))
							.anyRequest().authenticated())
					
					//.addFilterAfter(jwtUsernamePwdFilter, UsernamePasswordAuthenticationFilter.class)
					.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
					
					
			
					//.formLogin(Customizer.withDefaults());
		return http	.build();
	
		}
	
		@Bean
		public Jwtutill jwtUtil() {
			System.out.println("1");
			return new Jwtutill();
		}
	
 
 
}
 
 