package com.crud.spring.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value=HttpStatus.NOT_FOUND)
public class ResourceNotFoundexception extends RuntimeException{

	public ResourceNotFoundexception(String message) {
		super(message);
	}

}
