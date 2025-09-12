package com.example.demo.service;

import java.util.List;

import com.example.demo.Dto.Bookingdto;
import com.example.demo.Dto.UserdtoInput;
import com.example.demo.Dto.Userdtooutput;
import com.example.demo.Exception.WrongInputUserCreationException;
import com.example.demo.model.InputModel;

public interface UserService {
	
	public Userdtooutput creatUserRegistration(UserdtoInput userinput) throws WrongInputUserCreationException;
	
	public Object viewbookingstatus(InputModel inputmodel);
	
	public String deleteviewbooking(Long id);
	
	public Bookingdto createbookingByUser( Bookingdto bookingdto);
	
	public List<Userdtooutput> viewAllCustomer() ;
	
	public Userdtooutput editCustomer(Long userid,UserdtoInput userdto);
	
	public String  getJWTtokenforlogin(String username,String pws) ;
		
	public String deleteCustomer(Long userid);

}
