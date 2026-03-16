package com.example.demo.dto;

import com.example.demo.validation.CreateGroup;
import com.example.demo.validation.UpdateGroup;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Setter
@Getter
public class PermissionDTO {
	@PositiveOrZero(groups = {UpdateGroup.class})
	@NotNull(groups = {UpdateGroup.class})
	@Null(groups = {CreateGroup.class})
	private Integer id;
	
	@NotNull(message = "không được bỏ trống tên quyền",
			groups = {CreateGroup.class, UpdateGroup.class})
	private String name;
	
	private String description;
}
