package com.example.demo.exception;

public class ServerException extends RuntimeException{
	private static final long serialVersionUID = 1L;
	public ServerException(String mess) {
		super(mess);
	}
}
