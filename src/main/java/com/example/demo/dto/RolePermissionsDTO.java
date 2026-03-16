package com.example.demo.dto;

import java.util.Set;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;

@Getter
public class RolePermissionsDTO {
	@NotNull
	@PositiveOrZero
	private Integer id;
	
	@NotEmpty
	private Set<@NotNull @PositiveOrZero Integer> ids;
}
