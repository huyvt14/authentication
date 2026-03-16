package com.example.demo.exception;

public class MethodNotAllowed extends RuntimeException{
	private static final long serialVersionUID = 1L;

	public MethodNotAllowed(String mess) {
		super(mess);
	}
}
