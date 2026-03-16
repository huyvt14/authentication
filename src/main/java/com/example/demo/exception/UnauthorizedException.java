package com.example.demo.exception;

import lombok.Getter;

@Getter
public class UnauthorizedException extends RuntimeException{
	private static final long serialVersionUID = 1L;
	public UnauthorizedException(String mess) {
		super(mess);
	}
}
