package com.example.demo.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;

import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.example.demo.dto.RegisterDTO;
import com.example.demo.dto.UpdateUserDTO;
import com.example.demo.dto.UserDTO;
import com.example.demo.entity.User;

@Mapper
public interface UserMapper {
	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	void updateUserDTOtoUser(UpdateUserDTO dto, @MappingTarget User entity);
	
	UpdateUserDTO usertoUpdateUserDTO(User user);
	
	UserDTO usertoUserDTO(User user);
	
	User registerDTOtoUser(RegisterDTO dto);
}
