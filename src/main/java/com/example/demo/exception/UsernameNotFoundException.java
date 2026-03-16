package com.example.demo.exception;

import lombok.Getter;

@Getter
public class UsernameNotFoundException extends RuntimeException{
	private static final long serialVersionUID = 1L;
	private String message;
}
