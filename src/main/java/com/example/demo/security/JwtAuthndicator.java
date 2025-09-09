package com.example.demo.security;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.annotations.Comment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import org.springframework.security.core.authority.SimpleGrantedAuthority;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JwtAuthndicator extends OncePerRequestFilter {

	@Autowired
	private Jwtutill jwtutill;
	
	   public JwtAuthndicator(Jwtutill jwtutill2) {
		this.jwtutill=jwtutill2;
	}

	   @Override
	    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
	        String path = request.getRequestURI();
	        return path.equals("/customer/customerregiseter");
	    }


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
		String token = "";

		if (header != null && header.startsWith("Bearer ")) {
			  token = header.substring(7);
			String username = jwtutill.getUsername(token);
			List<String> roles = jwtutill.getRoles(token);

			if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

				
	            if (jwtutill.validateToken(token)) {
	            	List<SimpleGrantedAuthority> authorities = roles.stream().map(SimpleGrantedAuthority::new)
							.collect(Collectors.toList());

					UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(username, null,
							authorities);
	             //   UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(username, roles);
	               // authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
	                SecurityContextHolder.getContext().setAuthentication(authToken);
	                Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
	                System.out.println(authentication);
	               
	               
	            }
				
				if (jwtutill.validateToken(token)) {
					
				   
				    UsernamePasswordAuthenticationToken authToken =
				        new UsernamePasswordAuthenticationToken(username, roles);

				    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				    SecurityContextHolder.getContext().setAuthentication(authToken);
				    //Authentication
				}
	            
			}
		}
		filterChain.doFilter(request, response);
	}
	
	

}
