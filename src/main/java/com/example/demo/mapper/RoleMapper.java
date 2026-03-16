package com.example.demo.mapper;

import org.mapstruct.Mapper;

import com.example.demo.dto.DetailRoleDTO;
import com.example.demo.dto.RoleDTO;
import com.example.demo.entity.Role;

@Mapper(uses = PermissionMapper.class)
public interface RoleMapper {
	DetailRoleDTO RoleToDetailRoleDTO(Role role);
	RoleDTO RoleToRoleDTO(Role role);
	Role RoleDTOToRole(RoleDTO role);
}
