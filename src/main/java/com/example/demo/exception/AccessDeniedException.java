package com.example.demo.exception;

import lombok.Getter;

@Getter
public class AccessDeniedException extends RuntimeException{
	private static final long serialVersionUID = 1L;
	public AccessDeniedException(String mess) {
		super(mess);
	}
}
