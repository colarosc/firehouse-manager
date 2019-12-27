package com.volytica.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.volytica.activity.service.ActivityService;
import com.volytica.model.storedprocedure.ActivityGetActivities;

@Controller
@RequestMapping("/Activity")
public class ActivityController {

	@Autowired
	private ActivityService activity;
	
	@RequestMapping("")
	public ModelAndView activity(ModelAndView theModel) {
		
		theModel.setViewName("Activity/incident");
		
		return theModel;
	}
	
	@RequestMapping("/GetOpenActivities")
	@ResponseBody
	public List<ActivityGetActivities> getOpenActivities() {
		
		return activity.getActivityList();
	}
	
	@RequestMapping("/GetClosedActivities")
	@ResponseBody
	public void getClosedActivities() {
		
	}
	
	@PostMapping("/SaveActivity")
	@ResponseBody
	public void saveActivity(Integer activityId) {
		
	}
	
	@PostMapping("/CreateActivity")
	@ResponseBody
	public void createActivity(String activityType) {
		
	}
	
	@PostMapping("/LockActivity")
	@ResponseBody
	public void lockActivity(Integer activityId) {
		
	}
	
	@PostMapping("/UnlockActivity")
	@ResponseBody
	public void unlockActivity(Integer activityId) {
		
	}
	
	@PostMapping("/DeleteActivity")
	@ResponseBody
	public void deleteActivity(Integer activityId) {
		
	}
}
