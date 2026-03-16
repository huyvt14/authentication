package com.example.demo.controller.admin;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.RoleDTO;
import com.example.demo.dto.RolePermissionsDTO;
import com.example.demo.service.RoleService;
import com.example.demo.validation.CreateGroup;
import com.example.demo.validation.UpdateGroup;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("/role")
public class RoleController {
	private final RoleService roleService;
	
	@GetMapping("/all/{page}/{size}")
	public ResponseEntity<ApiResponse> handleGetAll(
			@NotNull @PositiveOrZero @PathVariable Integer page,
			@NotNull @Positive @PathVariable Integer size ) {
		
		return ResponseEntity.ok(
				ApiResponse.builder()
				.code(200)
				.data(this.roleService.findAll(page, size))
				.build());
	}
	
	@GetMapping("/detail/{id}")
	public ResponseEntity<ApiResponse> handleGetDetail(
			@NotNull @PositiveOrZero @PathVariable Integer id){
		
		return ResponseEntity.ok(
				ApiResponse.builder()
				.code(200)
				.data(this.roleService.getDetailRole(id))
				.build());	
	}
	
	@PostMapping("")
	public ResponseEntity<ApiResponse> handleAdd(
			@Validated(CreateGroup.class) @RequestBody RoleDTO roleDTO){
		
		this.roleService.add(roleDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(
				ApiResponse.builder()
				.code(201)
				.message("thêm thành công")
				.build());	
	}

	@PutMapping("")
	public ResponseEntity<ApiResponse> handleUpdateName(
			@Validated(UpdateGroup.class) @RequestBody RoleDTO roleDTO){
		
		this.roleService.add(roleDTO);
		return ResponseEntity.ok(
				ApiResponse.builder()
				.code(200)
				.message("cập nhật tên thành công")
				.build());	
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse> handleDelete(
			@NotNull @PositiveOrZero @PathVariable Integer id){
		
		this.roleService.delete(id);
		return ResponseEntity.ok(
				ApiResponse.builder()
				.code(200)
				.message("xóa thành công")
				.build());	
	}
	
    @PostMapping("/permission")
    public ResponseEntity<ApiResponse> handleAssignPermission(
    		@Valid @RequestBody RolePermissionsDTO rolePermissionsDTO) {
    	
        this.roleService.addPermissionsForRole(rolePermissionsDTO);
        return ResponseEntity.ok(
        		ApiResponse.builder()
				.code(200)
				.data("gắn quyền thành công")
				.build());
    }
	
}
