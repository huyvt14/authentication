package com.example.demo.controller.user;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.ChangePasswordDTO;
import com.example.demo.dto.LoginDTO;
import com.example.demo.dto.UpdateUserDTO;
import com.example.demo.dto.UserDTO;
import com.example.demo.entity.User;
import com.example.demo.service.AuthenticationService;
import com.example.demo.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequiredArgsConstructor
@Validated
public class UserController {
	private final AuthenticationService authenticationService;
	private final UserService userService;
	private final Authentication authentication = 
			SecurityContextHolder.getContext().getAuthentication();
	
	@PostMapping("/login")
	public ResponseEntity<ApiResponse> handleLogin(
			@Valid @RequestBody LoginDTO account) {
		
		String token = authenticationService.handleLogin(account);
		return  ResponseEntity.ok(
				ApiResponse.builder()
				.code(200)
				.message("đăng nhập thành công")
				.data(token)
				.build());	
	}
	
    @PutMapping("/user/update")
    @PreAuthorize("@userSecurity.isOwner(#userDTO.id, authentication) or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse> updateInfo(
    		@Valid @RequestBody UpdateUserDTO userDTO) {
    	
    	userService.updateInfor(userDTO);
        return ResponseEntity.ok(
        		ApiResponse.builder()
				.code(200)
				.message("cập nhật thành công")
				.build()); 
    }
    
    @PutMapping("/user/changepassword")
    @PreAuthorize("@userSecurity.isOwner(#userDTO.id, authentication) or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse> changePassword(
    		@Valid @RequestBody ChangePasswordDTO userDTO) {
    	
    	userService.changePassword(userDTO);
        return ResponseEntity.ok(
        		ApiResponse.builder()
				.code(200)
				.message("thay đổi mật khẩu thành công")
				.build()); 
    }
    
    @GetMapping("/user")
    public ResponseEntity<ApiResponse> getInfoByUsername() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        UserDTO user= this.userService.getByUsername(
        		authentication.getName());
        
        return ResponseEntity.ok(
        		ApiResponse.builder()
				.code(200)
				.data(user)
				.build()); 
    }
    
}
