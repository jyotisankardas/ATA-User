package com.example.demo.Dto;

import java.sql.Date;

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
	private String role;
	
	//private List<Bookingdto> booking;

}
