package com.example.demo.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.example.demo.entity.User;
import com.example.demo.repository.Userrepo;

public class CustomUserDetailsService implements UserDetailsService{
	
	private final Userrepo repo;
	
	public CustomUserDetailsService(Userrepo repo) {
		this.repo=repo;
	}

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		
		User user =  repo.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("Username name not found" + email));
		return new CustomUserDetails(user);
	}

}
