package com.example.demo.Dto;

import java.sql.Time;

import lombok.Data;

@Data
public class Routedto {
	
	private String source;
	private String destination;
	private Float distance;
	private Time duration ;
	private Long vehileId;
	private Long userID;

}
