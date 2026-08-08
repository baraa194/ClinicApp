package com.netpoint.session2.controller;


import com.netpoint.session2.DTO.ErrorResponse;
import com.netpoint.session2.Exceptions.AppointmentConflictException;
import com.netpoint.session2.Exceptions.PatientNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(PatientNotFoundException.class)
    public ResponseEntity<ErrorResponse> patientVotFound(PatientNotFoundException ex, HttpServletRequest request){

        log.warn(" Patient Exception: {} path:{}", ex.getMessage(), request.getRequestURI());
        ErrorResponse patienterror=new ErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND.value(),request.getRequestURI());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(patienterror);

    }
    @ExceptionHandler(AppointmentConflictException.class)
    public ResponseEntity<ErrorResponse> appointmentConflict(AppointmentConflictException ex, HttpServletRequest request){
        log.warn(" Appointment Exception: {} path:{}", ex.getMessage(), request.getRequestURI());
        ErrorResponse appointmenterror=new ErrorResponse
                (ex.getMessage(),HttpStatus.CONFLICT.value(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(appointmenterror);

    }



}
