package com.app.todoapp.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(NoTaskFound.class)
	public ResponseEntity<?> handleOtherExceptions(NoTaskFound ex, WebRequest request) {

		ErrorResponse response = new ErrorResponse(ex.getMessage(), request.getDescription(false));

		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);

	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> handleOtherExceptions(Exception ex, WebRequest request) {

		ErrorResponse response = new ErrorResponse(ex.getMessage(), request.getDescription(false));

		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);

	}

}
