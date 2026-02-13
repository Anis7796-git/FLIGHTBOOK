package com.anhee.dto;

import com.anhee.entity.Flight;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor

public class FlightRegisterDto {

	

	    private String flightNumber;
	    private String airline;
	    private String source;
	    private String destination;
	    private String departureTime; 
	    private String arrivalTime;    
	    private Double price;
	    private String status; 
	

}
