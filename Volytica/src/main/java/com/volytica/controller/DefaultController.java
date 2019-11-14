package com.volytica.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

@Controller
@SessionAttributes("username")
public class DefaultController {
	
	@RequestMapping("/")
	public String home() {
		return "index";
	}
	
}
