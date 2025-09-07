package com.example.demo.feginclint;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.Dto.Bookingdto;

@FeignClient(name = "BOOKING-AUTOMATION-TRAVEL-AGENCY-ATA",path = "/booking")
public interface BookingFeginclint {
	
	@GetMapping("/get/{id}")
	public ResponseEntity<Bookingdto> getbookingdetails(@PathVariable("id") Long id);
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deletbookingdetails(@PathVariable("id") Long id);
	
	@PostMapping("/create")
	public ResponseEntity<Bookingdto> createabooking(@RequestBody Bookingdto bookingdto);
	
	
}
