package com.anhee.service;

import java.util.List;

import com.anhee.dto.FlightDeleteDto;
import com.anhee.dto.FlightDto;
import com.anhee.dto.FlightRegisterDto;

public interface IFlighService {

	List<FlightDto> showAll();

	String registerFlight(FlightRegisterDto dto);

	String updateFlight(FlightRegisterDto dto);

	String deleteFlight(FlightDeleteDto dto);

}
