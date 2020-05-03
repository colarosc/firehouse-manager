package com.volytica.security;

import java.io.IOException;
import java.security.Principal;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

@Component
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {
	
	static Logger log = Logger.getLogger(CustomAuthenticationSuccessHandler.class);

	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
			Authentication authentication) throws IOException, ServletException {
		/*
		String username = "";
		String domain = "";
		
		log.debug("!!! RUNNING CUSTOM AUTHENTICATION SUCCESS !!!");
		
		log.debug(authentication.getAuthorities().toString());
		
		Principal principal = (Principal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		username =  principal.getName();
		
		if(username.contains("@")) {
			domain = username.substring(username.indexOf("@") + 1);
			username = username.substring(0, username.indexOf("@") - 1);
		}
		
		log.debug("Username: " + username);
		log.debug("Domain: " + domain);
*/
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
		response.sendRedirect(request.getContextPath());
	}
}

