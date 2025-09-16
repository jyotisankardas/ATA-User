package com.example.demo.Dto;

import java.sql.Date;
import java.util.List;

import lombok.Data;

@Data
public class UserdtoInput {
	
	private String name;
	private Date dob;
	private String gender;
	private String address;
	private Long mobileno;
	private String email;
	private  String passwrod;
	private List<String> role;
	
	//private List<Bookingdto> booking;

}
