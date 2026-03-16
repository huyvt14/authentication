package com.example.demo.dto;

import java.time.LocalDate;

import com.example.demo.enums.Gender;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class RegisterDTO {
	@Email(message = "email không đúng định dạng")
	@NotNull(message = "tên đăng nhập không được để trống")
	private String email;
	
	@NotBlank(message = "tên không được để trống")
	private String name;
	
	@NotBlank(message = "mật khẩu được để trống")
	@Min(value = 6, message = "password ít nhất 6 kí tự")
	private String password;
	
	private Gender gender;
	private LocalDate dob;
}
