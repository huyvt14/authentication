package com.example.demo.security;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import com.example.demo.service.UserService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class UserSecurity {
	private final UserService userService;
	
    public boolean isOwner(Integer id, Authentication authentication) {
        String username = authentication.getName();
        System.out.println("...........................................");
        System.out.println(username);
        return this.userService.isOwner(id, username);
    }
}
