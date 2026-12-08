package com.bookmyshow.customerservice.exception;

import java.util.Map;
import java.util.HashMap;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpStatusCodeException;

import com.bookmyshow.customerservice.dto.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(CustomerAlreadyExistWithPhoneException.class)
	public ResponseEntity<ResponseStructure<String>> handlingCustomerAlreadyExistWithPhoneException() {
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatuscode(HttpStatus.FOUND.value());
		rs.setMessage("Customer Already Present With Phone Number");
		rs.setData("Already Exist");
		
		return new ResponseEntity<ResponseStructure<String>>(rs,HttpStatus.FOUND);
	}
	
	@ExceptionHandler(CustomerNotFoundWithIdException.class)
	public ResponseEntity<ResponseStructure<String>> handlingCustomerNotFoundWithIdException() {
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
		rs.setMessage("Customer Not Found");
		rs.setData("Customer Not Exist");
		
		return new ResponseEntity<ResponseStructure<String>>(rs,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(TicketNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleTicketNotFoundException() {

		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
		rs.setMessage("Ticket Not Found");
		rs.setData("Ticket Not Exist");
		
		return new ResponseEntity<ResponseStructure<String>>(rs,HttpStatus.NOT_FOUND);
    }
	
	@ExceptionHandler(HttpStatusCodeException.class)
    public ResponseEntity<ResponseStructure<String>> handleException(HttpStatusCodeException e) {

        ResponseStructure<String> structure = new ResponseStructure<>();

        structure.setStatuscode(e.getStatusCode().value());
        structure.setMessage(e.getResponseBodyAsString());
        structure.setData(null);

        return new ResponseEntity<>(structure,e.getStatusCode());
    }
	
	
	
// --------------- Handling User Validation Exception -----------------------
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseStructure<Map<String, String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
		ResponseStructure<Map<String, String>> rs = new ResponseStructure<Map<String,String>>();
		rs.setStatuscode(HttpStatus.BAD_REQUEST.value());
		rs.setMessage("Data Validation Failed, Error count: "+ex.getErrorCount());
		Map<String, String> map = new HashMap<String, String>();
		List<ObjectError> objectErrors = ex.getAllErrors();    // ObjectError is an object it contains all the errors.
		for (ObjectError objectError : objectErrors) {
			FieldError fielderror = (FieldError)objectError;   // FieldError is an object it contains all the fields.
			map.put(fielderror.getField(), objectError.getDefaultMessage());
		}
		rs.setData(map);

		return rs;
	}
	
}
