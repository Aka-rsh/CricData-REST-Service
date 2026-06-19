package com.cricketapi.stats;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(NoRecordAvailableException.class)
    public ResponseEntity<ResponseStructure<String>> handleNoRecordAvailableException(NoRecordAvailableException exception){
    	ResponseStructure<String> response = new ResponseStructure<String>();
    	response.setStatusCode(HttpStatus.NOT_FOUND.value());
    	response.setMessage("No Record Available in the DB");
    	response.setData(exception.getMessage());
    	return new ResponseEntity<ResponseStructure<String>>(response , HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(PlayerAlreadyExistsException.class)
    public ResponseEntity<ResponseStructure<String>> handlePlayerAlreadyExistsException(PlayerAlreadyExistsException exception){
    	ResponseStructure<String> response = new ResponseStructure<String>();
    	response.setStatusCode(HttpStatus.NOT_FOUND.value());
    	response.setMessage("Player already present in the Database");
    	response.setData(exception.getMessage());
    	return new ResponseEntity<ResponseStructure<String>>(response , HttpStatus.NOT_FOUND);
    }
}
