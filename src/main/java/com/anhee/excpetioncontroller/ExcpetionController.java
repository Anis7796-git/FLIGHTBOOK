package com.anhee.excpetioncontroller;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.anhee.error.ApiError;
import com.anhee.excptionclasses.FlightNullPointerException;
import com.anhee.excptionclasses.FlightUpdateNullPointerException;
import com.anhee.excptionclasses.FlightdeleteNullPointerException;
import com.anhee.excptionclasses.FlightshowAllNullPointerException;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class ExcpetionController {

    @ExceptionHandler(FlightNullPointerException.class)
    public ResponseEntity<ApiError> handleFlightNull(FlightNullPointerException ex, HttpServletRequest request) {
        ApiError error = new ApiError(
        		LocalDateTime.now(),
            HttpStatus.BAD_REQUEST.value(),
            "Flight Registration Error",
            ex.getMessage(),
            request.getRequestURI()
        );
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(FlightUpdateNullPointerException.class)
    public ResponseEntity<ApiError> handleFlightUpdate(FlightUpdateNullPointerException ex, HttpServletRequest request) {
        ApiError error = new ApiError(
        		LocalDateTime.now(),
            HttpStatus.NOT_FOUND.value(),
            "Flight Update Error",
            ex.getMessage(),
            request.getRequestURI()
        );
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(FlightdeleteNullPointerException.class)
    public ResponseEntity<ApiError> handleFlightDelete(FlightdeleteNullPointerException ex, HttpServletRequest request) {
        ApiError error = new ApiError(
        		LocalDateTime.now(),
            HttpStatus.NOT_FOUND.value(),
            "Flight Deletion Error",
            ex.getMessage(),
            request.getRequestURI()
        );
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(FlightshowAllNullPointerException.class)
    public ResponseEntity<ApiError> handleShowAll(FlightshowAllNullPointerException ex, HttpServletRequest request) {
        ApiError error = new ApiError(
        		LocalDateTime.now(),
            HttpStatus.BAD_REQUEST.value(),
            "Show All Flights Error",
            ex.getMessage(),
            request.getRequestURI()
        );
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // Optional: fallback handler for any other unhandled exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleOtherExceptions(Exception ex, HttpServletRequest request) {
        ApiError error = new ApiError(
        		LocalDateTime.now(),
            HttpStatus.INTERNAL_SERVER_ERROR.value(),
            "Unexpected Error",
            ex.getMessage(),
            request.getRequestURI()
        );
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
