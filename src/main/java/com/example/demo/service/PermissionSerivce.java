package com.example.demo.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.dto.PageResponse;
import com.example.demo.dto.PermissionDTO;
import com.example.demo.entity.Permission;
import com.example.demo.exception.BadRequestException;
import com.example.demo.mapper.PermissionMapper;
import com.example.demo.repository.PermissionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PermissionSerivce {
	private final PermissionRepository permissionRepository;
	private final PermissionMapper permissionMapper;
	
	public void deleteById(Integer id) {
		this.permissionRepository.deleteById(id);
	}
	
	public Permission findById(Integer id) {
		return this.permissionRepository.findById(id)
				.orElseThrow(() ->  new BadRequestException("id permission không tồn tại"));
	}
	
	public void add(PermissionDTO dto) {
		Permission permission = this.permissionMapper.PermissionDTOToPermission(dto);
		System.out.println(permission.getDescription() +" " + permission.getName());
		this.permissionRepository.save(permission);
	}
	
	public void update(PermissionDTO dto) {
		this.permissionRepository.save(this.permissionMapper.PermissionDTOToPermission(dto));
	}
	
	public PageResponse<PermissionDTO> findAll(Integer page, Integer size){
		Pageable pageable = PageRequest.of(page, size);
		Page<Permission> pagePermission = this.permissionRepository.findAll(pageable);
		List<PermissionDTO> permissionDTOs = pagePermission.getContent()
				.stream()
				.map(p -> this.permissionMapper.PermissionToPermissionDTO(p))
				.toList();
		return PageResponse.<PermissionDTO>builder()
				.number(pagePermission.getNumber())
				.size(pagePermission.getSize())
				.totalElements(pagePermission.getTotalElements())
				.totalPages(pagePermission.getTotalPages())
				.content(permissionDTOs)
				.build();
	}
}
