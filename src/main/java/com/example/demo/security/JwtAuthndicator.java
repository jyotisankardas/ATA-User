package com.example.demo.security;

import java.io.IOException;
import java.util.List;

import org.hibernate.annotations.Comment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthndicator extends OncePerRequestFilter {

	@Autowired
	private Jwtutill jwtutill;
//	
//	   public JwtAuthndicator(Jwtutill jwtutill2) {
//		this.jwtutill=jwtutill2;
//	}
//
//	   @Override
//	    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
//	        String path = request.getRequestURI();
//	        return path.equals("/customer/customerregiseter");
//	    }
//
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String header = request.getHeader("Authorization");
		String token = null;

		if (header != null && header.startsWith("Bearer ")) {
			token = header.substring(7);
			String username = jwtutill.getUsername(token);
			List<String> roles = jwtutill.getRoles(token);

			if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

				
	            if (jwtutill.validateToken(token)) {
	                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(username, roles);
	                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
	                SecurityContextHolder.getContext().setAuthentication(authToken);
	               
	               
	            }
	            
			}
		}
		filterChain.doFilter(request, response);
	}
	
	
//	private final Jwtutill jwtUtil;
//	 
//	public JwtAuthndicator(Jwtutill jwtUtil) {
//		this.jwtUtil = jwtUtil;
//	}
	/*
	 * @Override protected boolean shouldNotFilter(HttpServletRequest request)
	 * throws ServletException { String path = request.getServletPath(); return
	 * path.equals("/customer/login/**") || path.equals("/customer/custCreate"); }
	 */
 
//	@Override
//	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
//			throws ServletException, IOException {
// 
//		String authHeader = request.getHeader("Authorization");
// 
//		if (authHeader != null && authHeader.startsWith("Bearer ")) {
//			String token = authHeader.substring(7);
//			String username = jwtUtil.getUsername(token);
//			List<String> roles = jwtUtil.getRoles(token);
// 
//			if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
//				List<SimpleGrantedAuthority> authorities = roles.stream().map(SimpleGrantedAuthority::new)
//						.collect(Collectors.toList());
// 
//				UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(username, null,
//						authorities);
// 
//				SecurityContextHolder.getContext().setAuthentication(authToken);
//			}
//		}
// 
//		filterChain.doFilter(request, response);
//	}
}
