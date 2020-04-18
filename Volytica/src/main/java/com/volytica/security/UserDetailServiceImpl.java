package com.volytica.security;

import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.volytica.model.storedprocedure.UserGetUserDetails;
import com.volytica.model.storedprocedure.UserGetUserRoles;
import com.volytica.user.service.UserService;

//@Service
public class UserDetailServiceImpl implements UserDetailsService {
	
	@Autowired
	private UserService userService;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		UserGetUserDetails userDetails = userService.getUserDetails(username);
		List<UserGetUserRoles> userRoles = userService.getUserRoles(userDetails.getUserID());
		
		if(userDetails == null) {
			throw new UsernameNotFoundException(username);
		} else {
			UserDetails user = (UserDetails) new User(username, username, (Collection<? extends GrantedAuthority>) userRoles);
			return user;
		}
	}

}
