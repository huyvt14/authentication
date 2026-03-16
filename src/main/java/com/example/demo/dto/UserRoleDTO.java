package com.example.demo.dto;

import java.util.Set;

import lombok.Getter;

@Getter
public class UserRoleDTO {
	private Integer id;
	private Set<Integer> ids;
}
