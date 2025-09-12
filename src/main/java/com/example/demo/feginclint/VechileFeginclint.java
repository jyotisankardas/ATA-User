package com.example.demo.feginclint;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.Dto.Vechiledto;

@FeignClient(name = "vechile-service",path = "/vechile")
public interface VechileFeginclint {
	
	@GetMapping("/getvechile/{bookingid}")
	public ResponseEntity<Vechiledto> getvechile(@PathVariable("bookingid")Long bookingId);


}
