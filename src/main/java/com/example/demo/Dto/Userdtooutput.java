package com.example.demo.Dto;

import java.sql.Date;
import java.util.List;

import lombok.Data;

@Data
public class Userdtooutput {
	
	private Long userId;
	private String name;
	private Date dob;
	private String gender;
	private String address;
	private Long mobileno;
	private String email;
	private List<String> role;
	private Bookingdto bookingdto;
	private Vechiledto vechiledto;
	private Driverdto  driverdto;
	private Routedto  routedto;
	
	  

}
