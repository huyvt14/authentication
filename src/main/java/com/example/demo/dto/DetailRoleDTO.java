package com.example.demo.dto;

import java.util.HashSet;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@AllArgsConstructor
@Getter
public class DetailRoleDTO {
	private Integer id;
	private String name;
	private Set<PermissionDTO> permissions = new HashSet<PermissionDTO>();
}
