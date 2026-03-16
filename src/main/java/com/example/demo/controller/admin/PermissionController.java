package com.example.demo.controller.admin;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.PermissionDTO;
import com.example.demo.service.PermissionSerivce;
import com.example.demo.validation.CreateGroup;
import com.example.demo.validation.UpdateGroup;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("/permission")
public class PermissionController {
	private final PermissionSerivce permissionSerivce;
	
	@GetMapping("/all/{page}/{size}")
	public ResponseEntity<ApiResponse> handleGetAll(
			@NotNull @PositiveOrZero @PathVariable Integer page,
			@NotNull @Positive @PathVariable Integer size ) {
		
		return ResponseEntity.ok(
				ApiResponse.builder()
				.code(200)
				.data(this.permissionSerivce.findAll(page, size))
				.build());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse> handleGetDetail(
			@NotNull @PositiveOrZero @PathVariable Integer id){
		
		return ResponseEntity.ok(
				ApiResponse.builder()
				.code(202)
				.data(this.permissionSerivce.findById(id))
				.build());	
	}
	
	@PostMapping("")
	public ResponseEntity<ApiResponse> handleAdd(
			@Validated(CreateGroup.class) @RequestBody PermissionDTO permissionDTO){
		
		this.permissionSerivce.add(permissionDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(
				ApiResponse.builder()
				.code(201)
				.message("thêm thành công")
				.build());	
	}

	@PutMapping("")
	public ResponseEntity<ApiResponse> handleUpdate(
			@Validated(UpdateGroup.class) @RequestBody PermissionDTO permissionDTO){
		
		this.permissionSerivce.update(permissionDTO);
		return ResponseEntity.ok(
				ApiResponse.builder()
				.code(200)
				.message("cập nhật tên thành công")
				.build());	
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse> handleDelete(
			@NotNull @PositiveOrZero @PathVariable Integer id){
		
		this.permissionSerivce.deleteById(id);
		return ResponseEntity.ok(
				ApiResponse.builder()
				.code(200)
				.message("xóa thành công")
				.build());	
	}
	
}
