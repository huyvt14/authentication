package com.example.demo.controller.admin;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.PageResponse;
import com.example.demo.dto.RegisterDTO;
import com.example.demo.dto.UpdateUserDTO;
import com.example.demo.dto.UserRoleDTO;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("/admin")
public class AdminUserController {
	private final UserService userService;
	
	@PostMapping("/register")
	public ResponseEntity<ApiResponse> handleRegister(
			@Valid @RequestBody RegisterDTO registerDTO) {
		
		this.userService.register(registerDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(
				ApiResponse.builder()
				.code(201)
				.message("thêm mới thành công")
				.build());
	}
	
	@GetMapping("/users/{pagenumber}/{size}")
	public ResponseEntity<ApiResponse> handleGetAll(
			@NotNull @PositiveOrZero @PathVariable Integer pagenumber,
			@NotNull @Positive @PathVariable Integer size) {
		
		PageResponse<UpdateUserDTO> pageResponse = 
				this.userService.findAll(pagenumber, size);
		
		return ResponseEntity.ok(
				ApiResponse.builder()
				.code(200)
				.data(pageResponse)
				.build());
	}
	
    @GetMapping("/user/{id}")
    public ResponseEntity<ApiResponse> handleGetInfoById(
    		@NotNull @PositiveOrZero @PathVariable Integer id) {

        return ResponseEntity.ok(
        		ApiResponse.builder()
				.code(200)
				.data(this.userService.getById(id))
				.build()); 
    }
	
    @PostMapping("/user/addrole")
    public ResponseEntity<ApiResponse> handleAssignRoles(
    		@Valid @RequestBody UserRoleDTO userRoleDTO) {
    	
        this.userService.addRolesForUser(userRoleDTO);
        return ResponseEntity.ok(
        		ApiResponse.builder()
				.code(200)
				.data("gắn vai trò thành công")
				.build());
    }
    
}
