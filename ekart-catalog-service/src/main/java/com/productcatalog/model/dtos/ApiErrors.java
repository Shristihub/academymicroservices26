package com.productcatalog.model.dtos;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatusCode;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class ApiErrors {
	
	LocalDateTime timestamp;
	int errorCode;
	String message;
	HttpStatusCode statusCode;

}
