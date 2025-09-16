package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.regex.Pattern;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.example.demo.Dto.Bookingdto;
import com.example.demo.Dto.UserdtoInput;
import com.example.demo.Dto.Userdtooutput;
import com.example.demo.Entity.UserEntity;
import com.example.demo.Exception.WrongInputUserCreationException;
import com.example.demo.Repo.UserRepo;
import com.example.demo.convotor.UserMapper;
import com.example.demo.feginclint.BookingFeginclint;
import com.example.demo.security.Jwtutill;
import com.example.demo.service.UserServiceimpl;

//@SpringBootTest
@ExtendWith(MockitoExtension.class)
class UserAutomationTravelAgencyAtaApplicationTests {

	@Mock
	private UserRepo userrepo;
	@Mock
	private UserMapper usermapper;

	@InjectMocks
	private UserServiceimpl userservice;
	
	@Mock
	Jwtutill jwtutill;
	
	@Mock
	private BookingFeginclint bookingfeginclint;
	

	@Test
	void contextLoads() {
	}

//	@Override
//	public Userdtooutput creatUserRegistration(UserdtoInput userinput) throws WrongInputUserCreationException {
//		
//		UserEntity save = userrepo.save(usermapper.convertEntity(userinput));
//		 return usermapper.convertDto(save);
//	}

	@Test
	void testCreatUserRegistration() throws WrongInputUserCreationException, ParseException {

		UserdtoInput userinput = new UserdtoInput();
		Userdtooutput Excepteduseroutput = new Userdtooutput();

		userinput.setName("jyoti");
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		java.util.Date parsedDate = sdf.parse("1990-05-15");
		Date sqlDate = new Date(parsedDate.getTime());
		userinput.setDob(sqlDate);
		userinput.setGender("Male");
		userinput.setAddress("123 Main Street, Odisha, India");
		userinput.setMobileno(9876543210l);
		userinput.setEmail("jje@example.com");
		userinput.setPasswrod("Personal97@");
		userinput.setRole(Arrays.asList("customer","administrator"));

		Excepteduseroutput.setName("jyoti");
		Excepteduseroutput.setDob(sqlDate);
		Excepteduseroutput.setGender("Male");
		Excepteduseroutput.setAddress("123 Main Street, Odisha, India");
		Excepteduseroutput.setMobileno(9876543210l);
		Excepteduseroutput.setEmail("jje@example.com");
		// useroutput.setPasswrod("Personal97@");
		Excepteduseroutput.setRole(Arrays.asList("customer","administrator"));
		Excepteduseroutput.setUserId(11l);

		UserEntity entity = new UserEntity();
		entity.setName("jyoti");
		entity.setDob(sqlDate);
		entity.setGender("Male");
		entity.setAddress("123 Main Street, Odisha, India");
		entity.setMobileno(9876543210l);
		entity.setEmail("jje@example.com");
		entity.setPasswrod("Personal97@");
		entity.setRole(Arrays.asList("customer","administrator"));
		entity.setUserId(11l);

		when(userrepo.save(any())).thenReturn(entity);
		when(usermapper.convertDto(entity)).thenReturn(Excepteduseroutput);
		Userdtooutput creatUserRegistration = userservice.creatUserRegistration(userinput);

		// Assert check
		assertNotNull(creatUserRegistration);
		assertEquals(Excepteduseroutput.getName(), creatUserRegistration.getName());
		assertEquals(Excepteduseroutput.getEmail(), creatUserRegistration.getEmail());
		assertEquals(Excepteduseroutput.getDob(), creatUserRegistration.getDob());
		assertEquals(Excepteduseroutput.getAddress(), creatUserRegistration.getAddress());
		assertEquals(Excepteduseroutput.getGender(), creatUserRegistration.getGender());
		assertEquals(Excepteduseroutput.getMobileno(), creatUserRegistration.getMobileno());
		assertEquals(Excepteduseroutput.getRole(), creatUserRegistration.getRole());

	}
	
//	@Override
//	public String getJWTtokenforlogin(String username, String pws) {
//		UserEntity byName = userrepo.findByName(username);
//		List<String> asList = Arrays.asList(byName.getRole());
//		
//		if(byName.getPasswrod().equals(pws)) {
//			return  jwtutill.generateToken(username, asList);
//		}
//		return null;
//	}
	
	
	@Test
	public void testGetJWTtokenforlogin() throws ParseException {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		java.util.Date parsedDate = sdf.parse("1990-05-15");
		Date sqlDate = new Date(parsedDate.getTime());
		String testname="jyoti";
		String password="Personal97@";
		String token="eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiYWRtaW4iOnRydWUsImlhdCI6MTUxNjIzOTAyMn0.KMUFsIDTnFmyG3nMiGM6H9FNFUROf3wh7SmqJp-QV30";
		
		UserEntity entity = new UserEntity();
		entity.setName("jyoti");
		entity.setDob(sqlDate);
		entity.setGender("Male");
		entity.setAddress("123 Main Street, Odisha, India");
		entity.setMobileno(9876543210l);
		entity.setEmail("jje@example.com");
		entity.setPasswrod("Personal97@");
		entity.setRole(Arrays.asList("customer","administrator"));
		entity.setUserId(11l);
		
		when (userrepo.findByName(testname)).thenReturn(entity);
		when (jwtutill.generateToken(testname, Arrays.asList("customer","administrator"))).thenReturn(token);
		String jwTtokenforlogin = userservice.getJWTtokenforlogin(testname,password);
		
		assertNotNull(jwTtokenforlogin);
		assertTrue(jwTtokenforlogin instanceof String);
		assertFalse(jwTtokenforlogin.isEmpty());
		assertTrue(Pattern.compile("[a-zA-Z]").matcher(jwTtokenforlogin).find(), "Should contain a letter");
		assertTrue(Pattern.compile("[0-9]").matcher(jwTtokenforlogin).find(), "Should contain a digit");
		assertTrue(Pattern.compile("[^a-zA-Z0-9]").matcher(jwTtokenforlogin).find(), "Should contain a special character");
		
		when(userrepo.findByName(testname)).thenReturn(null);
		String jwTtokenforlogin2 = userservice.getJWTtokenforlogin(testname, password);
		assertNull(jwTtokenforlogin2);
	
	}
	
//	@PostMapping("/createbookingbycustomer")
//	@PreAuthorize("hasAuthority('customer') or hasAuthority('Administrator')")
//	public ResponseEntity<Bookingdto> createbookingByUser(@RequestBody Bookingdto bookingdto) {
//		logger.info("createbookingByUser method start of UserController class");
//		Bookingdto createbookingByUser = userservice.createbookingByUser(bookingdto);
//		logger.info("createbookingByUser method end of UserController class");
//		return new ResponseEntity<Bookingdto>(createbookingByUser, HttpStatus.CREATED);
//	}
	
	
	@Test
	public void  testCreatebookingByUser() throws ParseException {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
		java.util.Date bookingdate = sdf.parse("2025-09-03T10:30:00");
		Date finabookingdate = new Date(bookingdate.getTime());
		
		java.util.Date journeyDate = sdf.parse("2025-09-05T08:00:00");
		Date finajourneyDate = new Date(journeyDate.getTime());
		
		Bookingdto bookingdto=new Bookingdto();
		bookingdto.setBookingDate(finabookingdate);
		bookingdto.setJourneyDate(finajourneyDate);
		bookingdto.setBoardingPoint("Hydebad");
		bookingdto.setDropPoint("Odisha");
		bookingdto.setFare(4000.50);
		bookingdto.setContactNo(6366208734l);
		bookingdto.setCustomerId(1l);
		ResponseEntity<Bookingdto> responsebookingdto=new ResponseEntity<Bookingdto>(bookingdto,HttpStatus.CREATED);
		
		when(bookingfeginclint.createabooking(any(Bookingdto.class))).thenReturn(responsebookingdto);
		Bookingdto actualresult = userservice.createbookingByUser(bookingdto);
		
		assertNotNull(actualresult);
		assertEquals(bookingdto.getBookingDate(), actualresult.getBookingDate());
		assertEquals(bookingdto.getJourneyDate(), actualresult.getJourneyDate());
		assertEquals(bookingdto.getBoardingPoint(), actualresult.getBoardingPoint());
		assertEquals(bookingdto.getDropPoint(), actualresult.getDropPoint());
		assertEquals(bookingdto.getFare(), actualresult.getFare());
		assertEquals(bookingdto.getContactNo(), actualresult.getContactNo());
		assertEquals(bookingdto.getCustomerId(), actualresult.getCustomerId());
	}
	
//	@Override
//	public String deleteviewbooking(Long bookingid) {
//		ResponseEntity<String> deletbookingdetails = bookingfeginclint.deletbookingdetails(bookingid);
//		return deletbookingdetails.getBody();
//	}
//	
	@Test
	public void testDeleteviewbooking() {
		
		 Long id=1l;
		 ResponseEntity<String> stringres=new ResponseEntity<String>("delete success",HttpStatus.OK);
			
		 when(bookingfeginclint.deletbookingdetails(id)).thenReturn(stringres);
		 
		//ResponseEntity<String> deletbookingdetails = bookingfeginclint.deletbookingdetails(id);
		 String deleteviewbooking = userservice.deleteviewbooking(id);
		 assertTrue(deleteviewbooking instanceof String);
		 assertEquals("delete success", deleteviewbooking);
	}
	
//	@DeleteMapping("/delete/{userid}")
//	@PreAuthorize("hasAuthority('Administrator')")
//	public ResponseEntity<String> deleteCustomer(@PathVariable("userid") Long userid) {
//		logger.info("deleteCustomer method start of UserController class");
//		String deleteCustomer = userservice.deleteCustomer(userid);
//		logger.info("deleteCustomer method end of UserController class");
//		return new ResponseEntity<String>(deleteCustomer, HttpStatus.OK);
//	}
	
	@Test
	public void testDeleteCustomer_Success() {
	    Long id = 1L;
	    when(userrepo.existsById(id)).thenReturn(true);
	    String result = userservice.deleteCustomer(id);
	    assertEquals(id + " userid successfully deleted",result);
	}

	
	@Test
	public void testDeleteCustomer_Failure() {
	    Long id = 0L;
	    when(userrepo.existsById(id)).thenReturn(false);
	    String result = userservice.deleteCustomer(id);
	    assertEquals(id+" userid has not deleted", result);
	}
	
	
	
	
	

}
