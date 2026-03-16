package com.example.demo.dto;

import java.time.LocalDate;

import com.example.demo.enums.Gender;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UpdateUserDTO {
	@NotNull
	@PositiveOrZero
	private Integer id;
	
	@Email(message = "phải có định dạng email")
	private String email;
	
	@NotBlank(message = "tên không bỏ trống")
	private String name;
	
	@NotNull(message = "giới tính không bỏ trống")
	private Gender gender;
	
	@NotNull(message = "không được bỏ trống ngày sinh")
	@Past(message = "ngày sinh không hợp lệ")
	private LocalDate dob;
}
