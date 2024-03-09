package com.volytica.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.volytica.model.storedprocedure.SettingsGetActivityTypes;
import com.volytica.model.storedprocedure.SettingsGetAssignments;
import com.volytica.model.storedprocedure.SettingsGetLookupListValues;
import com.volytica.model.storedprocedure.SettingsSaveActivityType;
import com.volytica.model.storedprocedure.SettingsSaveLookupListValue;
import com.volytica.security.SecurityConfig;
import com.volytica.settings.service.ActivitySettingsService;
import com.volytica.settings.service.LookupListSettingsService;

@Controller
@RequestMapping("/Settings")
public class SettingsController {
	
	static Logger log = Logger.getLogger(SecurityConfig.class);
	
	@Autowired
	private ActivitySettingsService activitySettings;
	
	@Autowired
	private LookupListSettingsService lookupListSettings;
	
	@Autowired
	private HttpSession session;
	
	@GetMapping("")
	public String settingsMain() {
		
		return "redirect:/Settings/Activity";
	}
	
	@GetMapping("/Stations")
	public String stationSettings() {
		
		return "Settings/station";
	}
	
	@GetMapping("/Apparatus")
	public String apparatusSettings() {
		
		return "Settings/apparatus";
	}
	
	@GetMapping("/Assignment")
	public String assignmentSettings() {
		
		return "Settings/assignment";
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
	
	@GetMapping(path="Activity/GetActivityTypes",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public List<SettingsGetActivityTypes> getActivityTypes(SettingsGetActivityTypes activityTypes){
		
		activityTypes.setStationId((Integer) session.getAttribute("defaultStation"));
		
		return activitySettings.getActivityTypes(activityTypes);
	}
	
	@GetMapping(path="Activity/GetActivityType",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public SettingsGetActivityTypes getActivityType(SettingsGetActivityTypes activityTypes){
		
		activityTypes.setStationId((Integer) session.getAttribute("defaultStation"));
		
		return activitySettings.getActivityType(activityTypes);
	}
	
	@PostMapping(path="Activity/SaveActivityType",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public SettingsSaveActivityType saveActivityType(SettingsSaveActivityType activityType) {
		
		activityType.setStationId((Integer) session.getAttribute("defaultStation"));
		activityType.setUsername(SecurityContextHolder.getContext().getAuthentication().getName());
		
		return activitySettings.saveActivityType(activityType);
	}
	
	@GetMapping(path="LookupList/GetLookupListValues",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public List<SettingsGetLookupListValues> getLookupListValues(SettingsGetLookupListValues lookupList){
		
		lookupList.setStationId((Integer) session.getAttribute("defaultStation"));
		
		return lookupListSettings.getLookupListValues(lookupList);
	}
	
	@GetMapping(path="LookupList/GetLookupListValue",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public SettingsGetLookupListValues getLookupListValue(SettingsGetLookupListValues lookupList){
		
		lookupList.setStationId((Integer) session.getAttribute("defaultStation"));
		
		return lookupListSettings.getLookupListValue(lookupList);
	}
	
	@PostMapping(path="LookupList/SaveLookupList",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public SettingsSaveLookupListValue saveLookupList(SettingsSaveLookupListValue lookupList) {
		
		lookupList.setStationId((Integer) session.getAttribute("defaultStation"));
		lookupList.setUsername(SecurityContextHolder.getContext().getAuthentication().getName());
		log.info(lookupList.toString());
		return lookupListSettings.saveLookupListValue(lookupList);
	}
	
	@GetMapping(path="Assignment/GetAllApparatus",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public List<SettingsGetAssignments> getAllApparatus(SettingsGetAssignments assignments) {
		
		assignments.setStationId((Integer) session.getAttribute("defaultStation"));;
		
		return activitySettings.getAllApparatus(assignments);
	}
	
	@GetMapping(path="Assignment/GetAssignments",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public List<SettingsGetAssignments> getAssignments(SettingsGetAssignments assignments) {
		
		assignments.setStationId((Integer) session.getAttribute("defaultStation"));;
		
		return activitySettings.getAssignments(assignments);
	}
}
