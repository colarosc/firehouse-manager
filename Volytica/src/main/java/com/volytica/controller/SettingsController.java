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
	
	@GetMapping("/Stations")
	public String stationSettings() {
		
		return "Settings/station";
	}
	
	@GetMapping("/Apparatus")
	public String apparatusSettings() {
		
		return "Settings/apparatus";
	}
	
	@GetMapping("/Activity")
	public String activitySettings() {
		
		return "Settings/activity";
	}
	
	@GetMapping("/EMS")
	public String emsSettings() {
		
		return "Settings/ems";
	}
	
	@GetMapping("/Fundraising")
	public String fundraisingSettings() {
		
		return "Settings/fundraising";
	}
}
