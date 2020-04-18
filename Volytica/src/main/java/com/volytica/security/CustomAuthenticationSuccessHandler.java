package com.volytica.security;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

@Component
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {
	
	static Logger log = Logger.getLogger(CustomAuthenticationSuccessHandler.class);

	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
			Authentication authentication) throws IOException, ServletException {
		
		log.debug("!!! RUNNING CUSTOM AUTHENTICATION SUCCESS !!!");
		
		log.debug(authentication.getAuthorities().toString());
		
		//UserDetails principal = (UserDetails)SecurityContextHolder.getContext().getAuthentication().getDetails();
		
		
		//log.debug(principal.getUsername());

		HttpSession session = request.getSession();
		
		//session.setAttribute("username", user);
		//session.setAttribute("authorities", authentication.getAuthorities().toString());
		session.setAttribute("departments", "1");
		session.setAttribute("stations", "1,2,3");
		session.setAttribute("defaultDepartment", "");
		session.setAttribute("defaultStation", "");
		
		// Update user information
		// Get user properties
		// Get roles
		
		// Redirect home
		response.sendRedirect("/Volytica");
	}
}

