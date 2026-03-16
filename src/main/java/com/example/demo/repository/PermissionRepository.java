package com.example.demo.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Permission;

public interface PermissionRepository extends JpaRepository<Permission, Integer>{
	Page<Permission> findAll(Pageable pageable);
}
