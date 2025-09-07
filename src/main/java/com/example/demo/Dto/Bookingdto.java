package com.example.demo.Dto;

import java.sql.Date;

import lombok.Data;

@Data
public class Bookingdto {
	
	private Date bookingDate;
	private Date journeyDate;
	private String boardingPoint;
	private String dropPoint;
	private Double fare;
	private Long contactNo;
	private Long customerId;
	
	
	//private VechileEntity vehicleentity;

}
