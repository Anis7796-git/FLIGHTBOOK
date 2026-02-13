package com.anhee.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.anhee.dto.FlightDeleteDto;
import com.anhee.dto.FlightDto;
import com.anhee.dto.FlightRegisterDto;
import com.anhee.entity.Flight;
import com.anhee.excptionclasses.FlightNumberMisMatch;
import com.anhee.repository.IFlightRepo;

@Service
public class FlightService implements IFlighService {
	
	
	@Autowired private IFlightRepo repo;

	@Override
	public List<FlightDto> showAll() {
		
		List<Flight> all = repo.findAll();
		List<FlightDto> list= all.stream().map((entity)->{
			FlightDto dto= new FlightDto();
			BeanUtils.copyProperties(entity,dto);
			return dto;

			
			}
		
				).toList();
		return list;
		//		
		
	}

	@Override
	public String registerFlight(FlightRegisterDto dto) {
		
		 Flight entity= new Flight();
		BeanUtils.copyProperties(dto,entity);
		String flightNumber = repo.save(entity).getFlightNumber();
		
		return "Successfully Flight Registred flight Number is "+flightNumber;
	}

	@Override
	public String updateFlight(FlightRegisterDto dto) {
		
		
		Flight byFlightNumber = repo.findByFlightNumber(dto.getFlightNumber());
		
		if(dto.getFlightNumber().equals(byFlightNumber.getFlightNumber())) {
		 Flight entity= new Flight();
		 BeanUtils.copyProperties(dto,entity);
			entity.setId(byFlightNumber.getId());
			String flightNumber = repo.save(entity).getFlightNumber();
			
			return "Successfully Flight updated flight Number is "+flightNumber;
		}else {
		  throw new FlightNumberMisMatch("Please Enter Valid Flight Number For Updating the flight"); 
		}
	}
	
	
	
	
	

	@Override
	public String deleteFlight(FlightDeleteDto dto) {
		
		
		Flight byFlightNumber = repo.findByFlightNumber(dto.getFlightNumber());
			if(dto.getFlightNumber().equals(byFlightNumber.getFlightNumber()) && dto.getAirline().equals(byFlightNumber.getAirline())) {
			repo.deleteById(byFlightNumber.getId());
			return "Successfully deleted ";
			}else {
				  throw new FlightNumberMisMatch("Please Enter Valid Flight Number For delete the flight"); 
			}
		
		
	}

}
