package com.anhee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anhee.dto.FlightDeleteDto;
import com.anhee.dto.FlightDto;
import com.anhee.dto.FlightRegisterDto;
import com.anhee.excptionclasses.FlightNullPointerException;
import com.anhee.excptionclasses.FlightUpdateNullPointerException;
import com.anhee.excptionclasses.FlightdeleteNullPointerException;
import com.anhee.excptionclasses.FlightshowAllNullPointerException;
import com.anhee.service.IFlighService;

import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "Flight", description = "Flight CRUD Operation APIs")
@RequestMapping("/flight")
public class FlightController {

    @Autowired
    private IFlighService service;

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Flights listed successfully"),
        @ApiResponse(responseCode = "404", description = "No flights found"),
        @ApiResponse(responseCode = "500", description = "Server error occurred")
    })
    @GetMapping("/showAll")
    public ResponseEntity<List<FlightDto>> showAll() {
    	
    	List<FlightDto> list=service.showAll();
        if (list != null) {
           
            return new ResponseEntity<>(list,HttpStatus.OK) ;
        } else {
            throw new FlightshowAllNullPointerException("Flight details missing while trying to show all flights.");
        }
    }
    
    
    
    
    

    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Flight registered successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid flight data"),
        @ApiResponse(responseCode = "500", description = "Server error occurred")
    })
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody FlightRegisterDto dto) {
        if (dto != null) {
         String msg=  service.registerFlight(dto);
            return new ResponseEntity<>(msg,HttpStatus.OK) ;
        } else {
            throw new FlightNullPointerException("Flight data cannot be null during registration.");
        }
    }

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Flight updated successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid flight update data"),
        @ApiResponse(responseCode = "404", description = "Flight not found")
    })
    @PutMapping("/update")
    public ResponseEntity<?> flightUpdate(@RequestBody FlightRegisterDto dto) {
        if (dto != null) {
             String msg= service.updateFlight(dto);
             return new ResponseEntity<>(msg,HttpStatus.OK) ;
        } else {
            throw new FlightUpdateNullPointerException("Flight data missing for update operation.");
        }
    }

    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Flight deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Flight not found"),
        @ApiResponse(responseCode = "500", description = "Server error occurred")
    })
    @DeleteMapping("/delete")
    public ResponseEntity<?> delete(@RequestBody FlightDeleteDto dto) {
        if (dto != null) {
          String msg =service.deleteFlight(dto);
          return new ResponseEntity<>(msg,HttpStatus.OK) ;
        } else {
            throw new FlightdeleteNullPointerException("Flight details missing for deletion.");
        }
    }
}
