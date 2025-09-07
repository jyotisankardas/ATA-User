package com.example.demo.Dto;

import lombok.Data;

@Data
public class Vechiledto {

    private String vehicleNo;

    private String vehicleName;

    private Integer seatingCapacity;

    private Double farePerKm;

    private String vehicleType;
    
    private Long bookingId;

//    @OneToOne(cascade = CascadeType.PERSIST)
//    @JoinColumn(name = "vehileId") // Changed to avoid conflict with primary key
//    @Valid // Ensures nested validation for DriverEntity
//    private DriverEntity driverentiy;
//    
//    @OneToMany(cascade = CascadeType.PERSIST)
//    @JoinColumn(name = "vehileId")
//    private List<RouteEntity> allroutes;
}