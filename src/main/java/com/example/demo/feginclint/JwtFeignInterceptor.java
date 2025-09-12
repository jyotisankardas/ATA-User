package com.example.demo.feginclint;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import feign.RequestInterceptor;
import feign.RequestTemplate;

@Component
public class JwtFeignInterceptor implements RequestInterceptor {

	@Override
	public void apply(RequestTemplate template) {
System.out.println("inside RequestInterceptor:::::::::::::::::::::::::::::::");
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth != null && auth.getDetails() instanceof String) {
			String jwt = (String) auth.getDetails();
			template.header("Authorization", "Bearer " + jwt);
		}

	}

}
