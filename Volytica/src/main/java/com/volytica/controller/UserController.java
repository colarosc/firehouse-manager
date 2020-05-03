package com.volytica.controller;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/User")
public class UserController {

	@GetMapping("")
	@ResponseBody
	public String getUserDetails(Principal prinicipal) {
		String username = prinicipal.toString();
		
		return username;
	}
}
