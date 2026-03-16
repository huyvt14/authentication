package com.example.demo.mapper;

import org.mapstruct.Mapper;

import com.example.demo.dto.PermissionDTO;
import com.example.demo.entity.Permission;

@Mapper
public interface PermissionMapper {
	PermissionDTO PermissionToPermissionDTO(Permission permission);
	Permission PermissionDTOToPermission(PermissionDTO permissionDTO);
}
