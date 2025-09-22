package com.example.demo.Entity;

import java.sql.Date;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "userATA")
public class UserEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long userId;
	private String name;
	private Date dob;
	private String gender;
	private String address;
	private Long mobileno;
	private String email;
	private String password;
	private List<String> role;
	
//	@OneToMany(cascade = CascadeType.PERSIST)
//	@JoinColumn(name = "userId")
//	private List<BookingEntity> booking;
	
//	@OneToOne(cascade = CascadeType.PERSIST)
//	@JoinColumn(name = "userId")
//	private VechileEntity vechile;
}
