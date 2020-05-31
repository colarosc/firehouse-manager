package com.volytica.security;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ldap.core.DirContextAdapter;
import org.springframework.ldap.core.DirContextOperations;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.ldap.userdetails.UserDetailsContextMapper;
import org.springframework.stereotype.Component;

import com.volytica.model.storedprocedure.UserGetUserDetails;
import com.volytica.model.storedprocedure.UserGetUserPermissions;
import com.volytica.model.table.User;
import com.volytica.user.service.UserService;

@Component
public class CustomUserDetailsContextMapper implements UserDetailsContextMapper {
	
	static Logger log = Logger.getLogger(CustomUserDetailsContextMapper.class);
	
	@Autowired
	private UserService userService;

	@Override
	public UserDetails mapUserFromContext(DirContextOperations ctx, String username,
			Collection<? extends GrantedAuthority> authorities) {
		
		User user = new User();
		
		UserGetUserDetails userDetails = userService.getUserDetails(username);
		
		List<UserGetUserPermissions> userRoles = userService.getUserPermissions(userDetails.getUserID(),userDetails.getDefaultStationId());
		
		List<GrantedAuthority> authorityList = new ArrayList<>();
		
		for(UserGetUserPermissions role : userRoles) {
			SimpleGrantedAuthority authority  = new SimpleGrantedAuthority(role.getPermissionName());
						
			authorityList.add(authority);
		}
		
		user.setEmail(ctx.getStringAttribute("proxyAddresses"));
		user.setUsername(ctx.getStringAttribute("sAMAccountName"));
		user.setExternalId(ctx.getStringAttribute("userPrincipalName"));
		user.setAuthorities(authorityList);
		user.setUserId(userDetails.getUserID());
		user.setDefaultStation(userDetails.getDefaultStationId());
		
		log.debug(user.getAuthorities().toString());
		
		return user;
	}

	@Override
	public void mapUserToContext(UserDetails user, DirContextAdapter ctx) {
		
	}
}
