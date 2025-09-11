package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.Bookingdto;
import com.example.demo.Dto.UserdtoInput;
import com.example.demo.Dto.Userdtooutput;
import com.example.demo.model.InputModel;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/customer")
public class UserController {

	@Autowired
	private UserService userservice;

//	@Autowired
//	private PasswordEncoder passwordencoder;

	@PostMapping("/customerregiseter")
	public ResponseEntity<Userdtooutput> userRegistration(@RequestBody UserdtoInput userinput) {
		// String encode = passwordencoder.encode(userinput.getPasswrod());
		// userinput.setPasswrod(encode);
		System.out.println("inside mehtids::");
		Userdtooutput creatUserRegistration = userservice.creatUserRegistration(userinput);
		return new ResponseEntity<Userdtooutput>(creatUserRegistration, HttpStatus.CREATED);
	}

	@PostMapping("/login/{username}/{pws}")
	public ResponseEntity<String> getJWTtokenforlogin(@PathVariable("username") String username,
			@PathVariable("pws") String pws) {
		// String encode = passwordencoder.encode(pws);
		String jwTtokenforlogin = userservice.getJWTtokenforlogin(username, pws);
		return new ResponseEntity<String>(jwTtokenforlogin, HttpStatus.OK);
	}

	@PostMapping("/createbookingbycustomer")
	public ResponseEntity<Bookingdto> createbookingByUser(@RequestBody Bookingdto bookingdto) {
		Bookingdto createbookingByUser = userservice.createbookingByUser(bookingdto);
		return new ResponseEntity<Bookingdto>(createbookingByUser, HttpStatus.CREATED);
	}

	@DeleteMapping("/deletebookingbyuser/{bookingid}") // here bookingid is userId
	public ResponseEntity<String> deleteviewbooking(@PathVariable(name = "bookingid") Long bookingid) {
		String deleteviewbooking = userservice.deleteviewbooking(bookingid);
		return new ResponseEntity<String>(deleteviewbooking, HttpStatus.OK);
	}

	@GetMapping("/viewbookingstatus")
	public ResponseEntity<Userdtooutput> viewbookingstatus(@RequestBody InputModel inputmodel) {
		Userdtooutput viewbookingstatus = userservice.viewbookingstatus(inputmodel);
		return new ResponseEntity<Userdtooutput>(viewbookingstatus, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{userid}")
	public ResponseEntity<String> deleteCustomer(@PathVariable("userid") Long userid) {
		String deleteCustomer = userservice.deleteCustomer(userid);
		return new ResponseEntity<String>(deleteCustomer, HttpStatus.OK);
	}

	@GetMapping("/viewall")
	@PreAuthorize("hasRole('ADMIN1')")
	public ResponseEntity<List<Userdtooutput>> viewAllCustomer() {
		List<Userdtooutput> viewAllCustomer = userservice.viewAllCustomer();
		return new ResponseEntity<List<Userdtooutput>>(viewAllCustomer, HttpStatus.OK);
	}

	@PostMapping("/edit")
	public ResponseEntity<Userdtooutput> editCustomer(@PathVariable("userid") Long userid,
			@RequestBody UserdtoInput userdto) {
		Userdtooutput editCustomer = userservice.editCustomer(userid, userdto);
		return new ResponseEntity<Userdtooutput>(editCustomer, HttpStatus.OK);
	}

}
