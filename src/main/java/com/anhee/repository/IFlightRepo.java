package com.anhee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.anhee.entity.Flight;

@Repository
public interface IFlightRepo extends JpaRepository<Flight, Long> {

	Flight findByFlightNumber(String flightNumber);

}
