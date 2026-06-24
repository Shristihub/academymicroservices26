package com.productcatalog.exception;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.TypeMismatchException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingPathVariableException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.productcatalog.model.dtos.ApiErrors;

@RestControllerAdvice
public class GobalExceptionHandler extends ResponseEntityExceptionHandler {

	@Override
	protected @Nullable ResponseEntity<Object> handleHttpRequestMethodNotSupported(
			HttpRequestMethodNotSupportedException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
		// logic - Create ApiErrors object and fill it values
		LocalDateTime timestamp = LocalDateTime.now();
		String message = ex.getMessage();
		int errorCode = status.value();
		ApiErrors errors = new ApiErrors(timestamp, errorCode, message, status);
		// wrap using ResponseEntity
		return ResponseEntity.status(status).body(errors);
	}

	@Override
	protected @Nullable ResponseEntity<Object> handleHttpMediaTypeNotSupported(HttpMediaTypeNotSupportedException ex,
			HttpHeaders headers, HttpStatusCode status, WebRequest request) {
		// logic - Create ApiErrors object and fill it values
		LocalDateTime timestamp = LocalDateTime.now();
		String message = ex.getMessage();
		int errorCode = status.value();
		ApiErrors errors = new ApiErrors(timestamp, errorCode, message, status);
		// wrap using ResponseEntity
		return ResponseEntity.status(status).body(errors);
	}

	@Override
	protected @Nullable ResponseEntity<Object> handleMissingPathVariable(MissingPathVariableException ex,
			HttpHeaders headers, HttpStatusCode status, WebRequest request) {
		LocalDateTime timestamp = LocalDateTime.now();
		String message = ex.getMessage();
		int errorCode = status.value();
		ApiErrors errors = new ApiErrors(timestamp, errorCode, message, status);
		return ResponseEntity.status(status).body(errors);
	}

	@Override
	protected @Nullable ResponseEntity<Object> handleMissingServletRequestParameter(
			MissingServletRequestParameterException ex, HttpHeaders headers, HttpStatusCode status,
			WebRequest request) {
		LocalDateTime timestamp = LocalDateTime.now();
		String message = ex.getMessage();
		int errorCode = status.value();
		ApiErrors errors = new ApiErrors(timestamp, errorCode, message, status);
		return ResponseEntity.status(status).body(errors);
	}

	@Override
	protected @Nullable ResponseEntity<Object> handleTypeMismatch(TypeMismatchException ex, HttpHeaders headers,
			HttpStatusCode status, WebRequest request) {
		ApiErrors errors = new ApiErrors(LocalDateTime.now(), status.value(), ex.getMessage(), status);
		return ResponseEntity.status(status).body(errors);
	}
	


	@Override
	protected @Nullable ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
			HttpHeaders headers, HttpStatusCode status, WebRequest request) {
		String message = ex.getBindingResult()
				           .getFieldErrors()
				           .stream()
				           .map(error->error.getField()+": "+error.getDefaultMessage())
				           .collect(Collectors.joining(" , "));
				           
     	ApiErrors errors = new ApiErrors(LocalDateTime.now(), status.value(), message, status);
		return ResponseEntity.status(status).body(errors);
	}

	@ExceptionHandler(IllegalArgumentException.class)
	protected @Nullable ResponseEntity<Object> handleIllegalArgument(IllegalArgumentException e) {
		LocalDateTime timestamp = LocalDateTime.now();
		String message = e.getMessage();
		HttpStatusCode status = HttpStatus.INTERNAL_SERVER_ERROR;
		ApiErrors errors = new ApiErrors(timestamp, status.value(), message, status);
		return ResponseEntity.status(status).body(errors);
	}
	
	
	@ExceptionHandler({ ProductNotFoundException.class, BrandNotFoundException.class, CategoryNotFoundException.class })
	protected @Nullable ResponseEntity<Object> handleProductNotFound(Exception e) {
		LocalDateTime timestamp = LocalDateTime.now();
		String message = e.getMessage();
		HttpStatusCode status = HttpStatus.BAD_REQUEST;
		ApiErrors errors = new ApiErrors(timestamp, status.value(), message, status);
		return ResponseEntity.status(status).body(errors);
	}

}
