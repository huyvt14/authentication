package com.example.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;

@Getter
public class ChangePasswordDTO {
	@NotNull
	@PositiveOrZero
	private Integer id;
	
	@NotBlank(message = "không được bỏ trống, khoảng trắng")
	@Min(value = 6, message = "password ít nhất 6 kí tự")
	private String oldPassword;
	
	@NotBlank(message = "không được bỏ trống, khoảng trắng")
	@Min(value = 6, message = "password ít nhất 6 kí tự")
	private String newPassword;
}
