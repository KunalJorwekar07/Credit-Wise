package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.User;
import java.util.List;


public interface Userrepo extends JpaRepository<User, Long>{
	Optional<User> findByEmail(String email);
	
	boolean ExistByEmail(String email);
}
