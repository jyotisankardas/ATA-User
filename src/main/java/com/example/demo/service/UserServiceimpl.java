package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.Dto.Bookingdto;
import com.example.demo.Dto.Driverdto;
import com.example.demo.Dto.Routedto;
import com.example.demo.Dto.UserdtoInput;
import com.example.demo.Dto.Userdtooutput;
import com.example.demo.Dto.Vechiledto;
import com.example.demo.Entity.UserEntity;
import com.example.demo.Exception.WrongInputUserCreationException;
import com.example.demo.Repo.UserRepo;
import com.example.demo.convotor.UserMapper;
import com.example.demo.feginclint.BookingFeginclint;
import com.example.demo.feginclint.DriverFeginclint;
import com.example.demo.feginclint.RoutesFeginclint;
import com.example.demo.feginclint.VechileFeginclint;
import com.example.demo.model.InputModel;
import com.example.demo.security.Jwtutill;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class UserServiceimpl implements UserService {
	
	    private final UserMapper usermapper;
	    private final UserRepo userrepo;
	    private final Jwtutill jwtutill;
	    private final BookingFeginclint bookingfeginclint;

	    //@Autowired
	    public UserServiceimpl(UserMapper usermapper, UserRepo userrepo,Jwtutill jwtutill,BookingFeginclint bookingfeginclint) {
	        this.usermapper = usermapper;
	        this.userrepo = userrepo;
	        this.jwtutill = jwtutill;
	        this.bookingfeginclint = bookingfeginclint;
	    }


//	@Autowired
//	private Jwtutill jwtutill;
	
//	@Autowired
//	private UserRepo userrepo;
	
//	@Autowired
//	private UserMapper usermapper;
	
//	@Autowired
//	private BookingFeginclint bookingfeginclint;
	
	@Autowired
	private VechileFeginclint vechilefeginclint;
	
	@Autowired
	private DriverFeginclint driverfeginclint;
	
	@Autowired
	private RoutesFeginclint routesfeginclint;
	
	
	

	@Override
	public Userdtooutput creatUserRegistration(UserdtoInput userinput) throws WrongInputUserCreationException {
		//UserMapper mapper=new UserMapper();
		UserEntity userentity=new UserEntity();
		BeanUtils.copyProperties(userinput, userentity);
		
		UserEntity save = userrepo.save(userentity);
		Userdtooutput opt=new Userdtooutput();
		BeanUtils.copyProperties(save, opt);
		 return opt;
	}
	@Override
	@CircuitBreaker(name="allservice",fallbackMethod = "fallbackBooking")
	public Object viewbookingstatus(InputModel inputmodel) {
		UserEntity byId = null;
		ResponseEntity<Bookingdto> getbookingdetails = null;
		ResponseEntity<Vechiledto> getvechile = null;
		Userdtooutput userdtooutput = new Userdtooutput();
		if (inputmodel.getUserId() != null) {
			byId = userrepo.findById(inputmodel.getUserId()).get();
			Userdtooutput convertDto = usermapper.convertDto(byId);
			getbookingdetails = bookingfeginclint.getbookingdetails(inputmodel.getUserId());
			userdtooutput.setBookingdto(getbookingdetails.getBody());
			userdtooutput.setName(convertDto.getName());
			userdtooutput.setDob(convertDto.getDob());
			userdtooutput.setGender(convertDto.getGender());
			userdtooutput.setAddress(convertDto.getAddress());
			userdtooutput.setMobileno(convertDto.getMobileno());
			userdtooutput.setEmail(convertDto.getEmail());
		}
		if (inputmodel.getBookingId() != null) {
			getvechile = vechilefeginclint.getvechile(inputmodel.getBookingId());
			userdtooutput.setVechiledto(getvechile.getBody());
			ResponseEntity<Driverdto> driver = driverfeginclint.getDriver(inputmodel.getBookingId());
			userdtooutput.setDriverdto(driver.getBody());
			ResponseEntity<Routedto> getroute = routesfeginclint.getroute(inputmodel.getBookingId());
			userdtooutput.setRoutedto(getroute.getBody());
		}

		return userdtooutput;
	}
	
	//fall back method
	public  Object fallbackBooking(InputModel inputmodel,Throwable t) {
        return "Time out issue please try after sometime"; 
    }

	



	@Override
	public String deleteviewbooking(Long bookingid) {
		ResponseEntity<String> deletbookingdetails = bookingfeginclint.deletbookingdetails(bookingid);
		return deletbookingdetails.getBody();
	}
	@Override
	public Bookingdto createbookingByUser(Bookingdto bookingdto) {
		ResponseEntity<Bookingdto> createabooking = bookingfeginclint.createabooking(bookingdto);
		return createabooking.getBody();
	}
	@Override
	//@PreAuthorize("hasAuthority('ADMIN')")
	public List<Userdtooutput> viewAllCustomer() {
		List<Userdtooutput> listalluserout=new ArrayList<>();
		Iterable<UserEntity> all = userrepo.findAll();
		for(UserEntity entity: all) {
		Userdtooutput convertDto = usermapper.convertDto(entity);
		listalluserout.add(convertDto);
		}
		
		return listalluserout;
	}
	
	@Override
	public String getJWTtokenforlogin(String username, String pws) {
		UserEntity byName = userrepo.findByName(username);
		
		if (byName != null && pws != null && pws.equals(byName.getPassword())) {
			return  jwtutill.generateToken(username, byName.getRole());
		}
		return null;
	}
	@Override
	public String deleteCustomer(Long userid) {
	    boolean existsById = userrepo.existsById(userid);
	    if (existsById) {
	        userrepo.deleteById(userid);
	        return userid + " userid successfully deleted";
	    } else {
	        return userid + " userid has not deleted";
	    }
	}
	@Override
	public Userdtooutput editCustomer(Long userid,UserdtoInput userdto) {
		if(userrepo.findById(userid)!=null) {
			UserEntity convertEntity = usermapper.convertEntity(userdto);
			convertEntity.setUserId(userid);
			UserEntity save = userrepo.save(convertEntity);
			return usermapper.convertDto(save);
			}
		return null;
	}
	

}
