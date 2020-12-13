package com.volytica.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.volytica.model.storedprocedure.SettingsGetActivityTypes;
import com.volytica.settings.service.ActivitySettingsService;

@Controller
@RequestMapping("/Settings")
public class SettingsController {
	
	@Autowired
	private ActivitySettingsService activitySettings;
	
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
	
	@GetMapping("Activity/GetActivityTypes")
	@ResponseBody
	public List<SettingsGetActivityTypes> getActivityTypes(){
		
		return activitySettings.getActivityTypes(1);
	}
}
