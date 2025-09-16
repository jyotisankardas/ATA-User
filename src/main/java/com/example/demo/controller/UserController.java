package com.example.demo.controller;

import java.util.List;

import org.slf4j.LoggerFactory;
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
import com.example.demo.Exception.WrongInputUserCreationException;
import com.example.demo.model.InputModel;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/customer")
public class UserController {

	@Autowired
	private UserService userservice;
	
	private static final org.slf4j.Logger logger =  LoggerFactory.getLogger(UserController.class);


//	@Autowired
//	private PasswordEncoder passwordencoder;

	/**
	 * @author jyotisda
	 * @apiNote  This method will register new user who has customer or Administrator role (Signin)
	 * @param userinput
	 * @return Userdtooutput
	 * @throws WrongInputUserCreationException 
	 */
	
	@PostMapping("/customerregiseter")
	//@PreAuthorize("hasRole('customer') or hasRole('Administrator')")
	public ResponseEntity<Userdtooutput> userRegistration(@RequestBody UserdtoInput userinput) throws WrongInputUserCreationException {
		Userdtooutput creatUserRegistration=null;
		
		logger.info("userRegistration method start of UserController class");
		// String encode = passwordencoder.encode(userinput.getPasswrod());
		// userinput.setPasswrod(encode);
		//System.out.println("inside mehtids::");
		 creatUserRegistration = userservice.creatUserRegistration(userinput);
		 if(creatUserRegistration==null)
			 throw  new WrongInputUserCreationException("wrong input");
		
		 logger.info("userRegistration method end of UserController class");
		
		
		return new ResponseEntity<Userdtooutput>(creatUserRegistration, HttpStatus.CREATED);
	}
	
	/**
	 * @author jyotisda
	 * @apiNote  This method will return JWt token basic of role by using userid and password (login)
	 * @param username and password
	 * @return String (jwt token)
	 */
	

	@PostMapping("/login/{username}/{pws}")
	//@PreAuthorize("hasRole('customer') or hasRole('Administrator')")
	public ResponseEntity<String> getJWTtokenforlogin(@PathVariable("username") String username,
			@PathVariable("pws") String password) {
		// String encode = passwordencoder.encode(pws);
		logger.info("getJWTtokenforlogin method start of UserController class");
		String jwTtokenforlogin = userservice.getJWTtokenforlogin(username, password);
		//System.out.println(jwTtokenforlogin);
		logger.info("getJWTtokenforlogin method end of UserController class");
		return new ResponseEntity<String>(jwTtokenforlogin, HttpStatus.OK);
	}
	
	/**
	 * @author jyotisda
	 * @apiNote  Customer can create new booking by using this api
	 * @param Bookingdto
	 * @return Bookingdto
	 */

	@PostMapping("/createbookingbycustomer")
	@PreAuthorize("hasAuthority('customer') or hasAuthority('Administrator')")
	public ResponseEntity<Bookingdto> createbookingByUser(@RequestBody Bookingdto bookingdto) {
		logger.info("createbookingByUser method start of UserController class");
		Bookingdto createbookingByUser = userservice.createbookingByUser(bookingdto);
		logger.info("createbookingByUser method end of UserController class");
		return new ResponseEntity<Bookingdto>(createbookingByUser, HttpStatus.CREATED);
	}
	
	/**
	 * @author jyotisda
	 * @apiNote  Customer can delete  booking by using this api
	 * @param Bookingid
	 * @return String
	 */


	@DeleteMapping("/deletebookingbyuser/{bookingid}") // here bookingid is userId
	@PreAuthorize("hasAuthority('customer') or hasAuthority('Administrator')")
	public ResponseEntity<String> deleteviewbooking(@PathVariable(name = "bookingid") Long bookingid) {
		logger.info("deleteviewbooking method start of UserController class");
		String deleteviewbooking = userservice.deleteviewbooking(bookingid);
		logger.info("deleteviewbooking method end of UserController class");
		return new ResponseEntity<String>(deleteviewbooking, HttpStatus.OK);
	}
	
	/**
	 * @author jyotisda
	 * @apiNote  Customer can see  booking details by using this api
	 * @param userid and bookingid
	 * @return Userdtooutput
	 */

	@GetMapping("/viewbookingstatus")
	@PreAuthorize("hasAuthority('customer') or hasAuthority('Administrator')")
	public ResponseEntity<Object> viewbookingstatus(@RequestBody InputModel inputmodel) {
		logger.info("viewbookingstatus method start of UserController class");
	Object viewbookingstatus = userservice.viewbookingstatus(inputmodel);
	logger.info("viewbookingstatus method end of UserController class");
		return new ResponseEntity<Object>(viewbookingstatus, HttpStatus.OK);
	}
	
	/**
	 * @author jyotisda
	 * @apiNote  Administrator can remove Customer from DB
	 * @param userid 
	 * @return String
	 * 
	 */

	@DeleteMapping("/delete/{userid}")
	@PreAuthorize("hasAuthority('Administrator')")
	public ResponseEntity<String> deleteCustomer(@PathVariable("userid") Long userid) {
		logger.info("deleteCustomer method start of UserController class");
		String deleteCustomer = userservice.deleteCustomer(userid);
		logger.info("deleteCustomer method end of UserController class");
		return new ResponseEntity<String>(deleteCustomer, HttpStatus.OK);
	}
	
	/**
	 * @author jyotisda
	 * @apiNote  Administrator can see all Customer details
	 * @param  
	 * @return List<Userdtooutput>
	 * 
	 */

	@GetMapping("/viewallcustomer")
	@PreAuthorize("hasAuthority('Administrator')")
	public ResponseEntity<List<Userdtooutput>> viewAllCustomer() {
		logger.info("viewAllCustomer method start of UserController class");
		List<Userdtooutput> viewAllCustomer = userservice.viewAllCustomer();
		logger.info("viewAllCustomer method end of UserController class");
		return new ResponseEntity<List<Userdtooutput>>(viewAllCustomer, HttpStatus.OK);
	}
	
	/**
	 * @author jyotisda
	 * @apiNote  update customer details by using this api
	 * @param  userid
	 * @return Userdtooutput
	 * 
	 */

	@PostMapping("/edit")
	@PreAuthorize("hasAuthority('customer') or hasAuthority('Administrator')")
	public ResponseEntity<Userdtooutput> editCustomer(@PathVariable("userid") Long userid,
			@RequestBody UserdtoInput userdto) {
		logger.info("editCustomer method start of UserController class");
		Userdtooutput editCustomer = userservice.editCustomer(userid, userdto);
		logger.info("editCustomer method end of UserController class");
		return new ResponseEntity<Userdtooutput>(editCustomer, HttpStatus.OK);
	}

}
