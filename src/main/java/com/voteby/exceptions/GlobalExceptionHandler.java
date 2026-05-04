package com.voteby.exceptions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException e){
		ErrorResponse err = new ErrorResponse(HttpStatus.NOT_FOUND.value(), e.getMessage());
		
		return new ResponseEntity<>(err,HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(DuplicateResourceException.class)
	public ResponseEntity<ErrorResponse> handleDuplicateResourceException(DuplicateResourceException e){
		ErrorResponse err = new ErrorResponse(HttpStatus.CONFLICT.value(), e.getMessage());
		
		return new ResponseEntity<>(err,HttpStatus.CONFLICT);
	}
	@ExceptionHandler(VoteNotAllowedException.class)
	public ResponseEntity<ErrorResponse> handleVoteNotAllowedException(VoteNotAllowedException e){
		ErrorResponse err = new ErrorResponse(HttpStatus.FORBIDDEN.value(), e.getMessage());
		
		return new ResponseEntity<>(err,HttpStatus.FORBIDDEN);
	}
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String,String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e){
		Map<String, String> errors = new HashMap<>();
		BindingResult bResult = e.getBindingResult();
		List<FieldError> errorList = bResult.getFieldErrors();
		for(FieldError error: errorList) {
			errors.put(error.getField(),error.getDefaultMessage());
		}
		return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGeneralException(Exception e){
		ErrorResponse err = new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(), e.getMessage());
		
		return new ResponseEntity<>(err,HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
