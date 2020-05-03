package com.volytica.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/Settings")
public class SettingsController {
	
	@GetMapping("")
	public String settingsMain() {
		
		return "Settings/index";
	}

}
