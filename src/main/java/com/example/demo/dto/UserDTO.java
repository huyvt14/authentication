package com.example.demo.dto;

import java.time.LocalDate;

import com.example.demo.enums.Gender;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class UserDTO {
	private int id;
	private String email;
	private String name;
	private Gender gender;
	private LocalDate dob;
}
