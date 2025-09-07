package com.example.demo.convotor;

import com.example.demo.Dto.Bookingdto;
import com.example.demo.Dto.Userdtooutput;

import lombok.Data;

@Data
public class UserBookingMapper {
	
	private Userdtooutput useroutput;
	
	private Bookingdto     bookingoutput;

}
