package com.example.demo.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ChangePasswordDTO;
import com.example.demo.dto.PageResponse;
import com.example.demo.dto.RegisterDTO;
import com.example.demo.dto.UpdateUserDTO;
import com.example.demo.dto.UserDTO;
import com.example.demo.dto.UserRoleDTO;
import com.example.demo.entity.User;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.ServerException;
import com.example.demo.mapper.UserMapper;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService{
	private final UserRepository userRepository;
	private final RoleRepository roleRepository;
	private final UserMapper userMapper;
	private final PasswordEncoder encoder;

	@Override
	public UserDetails loadUserByUsername(String username) {
		List<User> users = this.userRepository.findByEmail(username);
		if (!users.isEmpty()) {
			return users.get(0);
		}
		throw new UsernameNotFoundException("tên đăng nhập không tồn tại");
	}
	
	public void updateInfor(UpdateUserDTO userDTO) {
		User targetUser =  this.userRepository.findById(userDTO.getId())
				.orElseThrow(() -> new BadRequestException("id user không tồn tại"));
		
		this.userMapper.updateUserDTOtoUser(userDTO, targetUser);
		this.userRepository.save(targetUser);
	}
	
	public void changePassword(ChangePasswordDTO userDTO) {
		User targetUser =  this.userRepository.findById(userDTO.getId())
				.orElseThrow(() -> new BadRequestException("id user không tồn tại"));
		
		if(encoder.matches(userDTO.getOldPassword(),targetUser.getPassword())) {
			targetUser.setPassword(encoder.encode(userDTO.getNewPassword()));
			this.userRepository.save(targetUser);
		}
		else {
			throw new BadRequestException("mật khẩu không đúng");
		}
	}
	
	public void register(RegisterDTO dto) {
		User newUser = userMapper.registerDTOtoUser(dto);
		try {
			newUser.setPassword(encoder.encode(newUser.getPassword()));
			this.userRepository.save(newUser);
		}
		catch(DataIntegrityViolationException e){
			throw new BadRequestException("tên đăng nhập đã tồn tại");
		}
		catch (Exception e) {
			System.out.println(e.getStackTrace());
			throw new BadRequestException("lỗi server");
		}
	}
	
	public User findByUsername(String username) {
		List<User> users = this.userRepository.findByEmail(username);
		if (!users.isEmpty()) {
			return users.get(0);
		}
		System.out.println("không tồn tại username trong seruritycontextholder");
		throw new ServerException("lỗi server");
	}
	
	public User findById(int id) {
		return this.userRepository.findById(id)
				.orElseThrow(() -> new ServerException("lỗi server, id không tồn tại"));
	}
	
	public PageResponse<UpdateUserDTO> findAll(int pageNumber, int size) {
		Pageable pageable = PageRequest.of(pageNumber, size);
		Page<User> page = this.userRepository.findAll(pageable);
		List<UpdateUserDTO> updateUserDTOs = page.getContent()
				.stream()
				.map(u -> userMapper.usertoUpdateUserDTO(u))
				.toList();
		
		return PageResponse.<UpdateUserDTO>builder()
				.number(page.getNumber())
				.size(page.getSize())
				.totalElements(page.getTotalElements())
				.totalPages(page.getTotalPages())
				.content(updateUserDTOs)
				.build();
	}
	
	public void addRolesForUser(UserRoleDTO userRoleDTO) {
		User user = this.findById(userRoleDTO.getId());
		user.getRoles().clear();
		for(Integer id : userRoleDTO.getIds()) {
			user.getRoles().add(this.roleRepository.getReferenceById(id));
		}
		this.userRepository.save(user);
	}
	
	public boolean isOwner(Integer id, String username) {
		try {
			String email = this.findById(id).getEmail();
			return email.equals(username);
		}
		catch(Exception e){
			return false;
		}
	}
	
	public UserDTO getById(Integer id) {
		return userMapper.usertoUserDTO(this.findById(id));
	}
	
	public UserDTO getByUsername(String username) {
		List<User> users = this.userRepository.findByEmail(username);
		if (!users.isEmpty()) {
			return userMapper.usertoUserDTO(users.get(0));
		}
		System.out.println("không tồn tại username trong seruritycontextholder");
		throw new ServerException("lỗi server");
	}
}
