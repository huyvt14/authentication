package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class LoginDTO {
	@Email(message = "email không đúng định dạng")
	private String username;
	
	@NotBlank(message = "không được bỏ trống, khoảng trắng")
	@Min(value = 6, message = "password ít nhất 6 kí tự")
	private String password;
}
