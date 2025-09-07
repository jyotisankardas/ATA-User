package com.example.demo.feginclint;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.Dto.Routedto;

@FeignClient(name = "Routes-Automation-Travel-Agency-ATA",path = "/route")
public interface RoutesFeginclint {
	
	@GetMapping("/getroute/{bookingId}")//here bookingid is userid
	public ResponseEntity<Routedto> getroute(@PathVariable("bookingId")Long bookingId);

}
