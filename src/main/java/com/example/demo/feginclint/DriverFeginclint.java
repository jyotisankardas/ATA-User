package com.example.demo.feginclint;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.Dto.Driverdto;

@FeignClient(name = "Driver-Automation-Travel-Agency-ATA",path = "/driver")
public interface DriverFeginclint {
	
	@GetMapping("/getdriver/{bookingID}") //here bookigid is userid
	public ResponseEntity<Driverdto> getDriver(@PathVariable(name = "bookingID") Long bookingID);

}
