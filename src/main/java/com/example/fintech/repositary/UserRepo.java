package com.example.fintech.repositary;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fintech.entity.User;

public interface UserRepo extends JpaRepository<User, Integer>{

	boolean existsByUsername(String username);

	boolean existsByContactNo(long contactNo);
	
	Optional<User> findByContactNo(long contactNo);

}
