package com.example.demo.convotor;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.example.demo.Dto.UserdtoInput;
import com.example.demo.Dto.Userdtooutput;
import com.example.demo.Entity.UserEntity;

@Service
public class UserMapper {
	
	private final ModelMapper modelmapper;
	
	public UserMapper() {
		this.modelmapper=new ModelMapper();
	}
	
	
	public Userdtooutput  convertDto(UserEntity userentity) {
	return	modelmapper.map(userentity, Userdtooutput.class);
	}
	
	public UserEntity  convertEntity(UserdtoInput userdtoinput) {
		return	modelmapper.map(userdtoinput, UserEntity.class);
		}
	
	public Userdtooutput  convertuserbookinDto(UserBookingMapper userbooking) {
		return	modelmapper.map(userbooking, Userdtooutput.class);
		}

}
