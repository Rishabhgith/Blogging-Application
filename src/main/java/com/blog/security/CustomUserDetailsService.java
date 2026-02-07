package com.blog.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.blog.entities.User;
import com.blog.exceptions.ResourceNotFoundException;
import com.blog.repositories.UserRepo;

@Service
public class CustomUserDetailsService implements UserDetailsService
{
	//UserDetailsService Spring Security ka core interface hai jo 
	//username ke basis par user ka data load karta hai.
	
	@Autowired
	private UserRepo userRepo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException 
	{
		// loading user from database by username
		// loading user from database by username
		User user = this.userRepo.findByEmail(username)
			.orElseThrow(()-> new ResourceNotFoundException("User", "email: "+username, 0));
			// passed '0' because in our custom 'ResourceNotFoundException' 3rd para is long.
			// Later make new exception ad do it(pass proper one).
		
		return user;
	}
	
}
