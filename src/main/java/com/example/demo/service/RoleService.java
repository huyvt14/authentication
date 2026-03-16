package com.example.demo.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.dto.DetailRoleDTO;
import com.example.demo.dto.PageResponse;
import com.example.demo.dto.RoleDTO;
import com.example.demo.dto.RolePermissionsDTO;
import com.example.demo.entity.Role;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.ServerException;
import com.example.demo.mapper.RoleMapper;
import com.example.demo.repository.PermissionRepository;
import com.example.demo.repository.RoleRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoleService {
	private final RoleRepository roleRepository;
	private final PermissionRepository permissionRepository;
	private final RoleMapper roleMapper;
	
	
	public PageResponse<RoleDTO> findAll(Integer pageNumber, Integer size){
		Pageable pageable = PageRequest.of(pageNumber, size);
		Page<Role> page = this.roleRepository.findAll(pageable);
		
		List<RoleDTO> roleDTOs = page.getContent()
				.stream()
				.map(r -> new RoleDTO(r.getId(), r.getName()))
				.toList();
		
		return PageResponse.<RoleDTO> builder()
			.number(page.getNumber())
			.size(page.getSize())
			.totalElements(page.getTotalElements())
			.totalPages(page.getTotalPages())
			.content(roleDTOs)
			.build();
	}
	
	public DetailRoleDTO getDetailRole(Integer id) {
		Role role = this.roleRepository.findById(id).orElseThrow(
				() -> new BadRequestException("id role không tồn tại"));
		
		DetailRoleDTO detailRoleDTO = this.roleMapper.RoleToDetailRoleDTO(role);
		return detailRoleDTO;
	}
	
	public void update(RoleDTO roleDTO) {
		this.roleRepository.save(this.roleMapper.RoleDTOToRole(roleDTO));
	}
	
	public void add(RoleDTO roleDTO) {
		this.roleRepository.save(this.roleMapper.RoleDTOToRole(roleDTO));
	}
	
	public void delete(int id) {
		this.roleRepository.deleteById(id);
	}
	
	public Role findById(int id) {
		return this.roleRepository.findById(id)
				.orElseThrow(() -> new ServerException("lỗi server, id không tồn tại"));
	}
	
	public void addPermissionsForRole(RolePermissionsDTO rolePermissionsDTO) {
		Role role = this.findById(rolePermissionsDTO.getId());
		role.getPermissions().clear();
		for(Integer id : rolePermissionsDTO.getIds()) {
			role.getPermissions().add(this.permissionRepository.getReferenceById(id));
		}
		this.roleRepository.save(role);
	}
}
