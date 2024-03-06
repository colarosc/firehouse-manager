package com.volytica.security;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.savedrequest.HttpSessionRequestCache;
import org.springframework.security.web.savedrequest.SavedRequest;
import org.springframework.stereotype.Component;

import com.volytica.model.storedprocedure.UserSaveUser;
import com.volytica.model.table.User;
import com.volytica.user.service.UserService;

@Component
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {
	
	static Logger log = Logger.getLogger(CustomAuthenticationSuccessHandler.class);
	
	@Autowired
	private UserService userService;

	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
		Authentication authentication) throws IOException, ServletException {
		
		User user = (User)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		UserSaveUser saveUser = new UserSaveUser();
		saveUser.setUsername(user.getUsername());
		saveUser.setExternalId(user.getExternalId());
		
		// Save or update user in user table
		saveUser = userService.saveUser(saveUser);
		
		HttpSession session = request.getSession();
		
		session.setAttribute("username", user.getUsername());
		session.setAttribute("userId", user.getUserId());
		session.setAttribute("defaultStation", user.getDefaultStation());
		session.setAttribute("currentStation", user.getDefaultStation());
		
		// Redirect to requested page or home
		HttpSessionRequestCache requestCache = new HttpSessionRequestCache();
		SavedRequest savedRequest = requestCache.getRequest(request, response);
		
		if(savedRequest != null) {
			response.sendRedirect(savedRequest.getRedirectUrl());
		} else {
			response.sendRedirect(request.getContextPath());
		}
	}
}

