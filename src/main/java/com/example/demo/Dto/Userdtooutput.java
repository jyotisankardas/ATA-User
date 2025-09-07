package com.example.demo.Dto;

import java.sql.Date;

import lombok.Data;

@Data
public class Userdtooutput {
	
	private String name;
	private Date dob;
	private String gender;
	private String address;
	private Long mobileno;
	private String email;
	private String role;
	private Bookingdto bookingdto;
	private Vechiledto vechiledto;
	private Driverdto  driverdto;
	private Routedto  routedto;
	
	  

}
