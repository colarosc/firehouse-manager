package com.volytica.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.volytica.activity.service.ActivityService;
import com.volytica.model.storedprocedure.ActivityGetActivities;
import com.volytica.model.storedprocedure.ActivityGetActivityDetail;
import com.volytica.model.storedprocedure.ActivityGetIncidentApparatus;
import com.volytica.model.storedprocedure.ActivityGetIncidentPositions;
import com.volytica.model.storedprocedure.LookupList;
import com.volytica.util.service.LookupListService;

@Controller
@RequestMapping("/Activity")
public class ActivityController {

	@Autowired
	private ActivityService activityService;
	
	@Autowired
	private LookupListService lookupListService;
	
	@RequestMapping("")
	public ModelAndView activity(ModelAndView theModel) {
		
		List<LookupList> incidentTypeList = lookupListService.getLookupList("Activity", "IncidentType");
		
		theModel.addObject("incidentType", incidentTypeList);
		
		theModel.setViewName("Activity/incident");
		
		return theModel;
	}
	
	@RequestMapping("/GetOpenActivities")
	@ResponseBody
	public List<ActivityGetActivities> getOpenActivities(ActivityGetActivities activity) {
		
		activity.setLocked(0);
		
		return activityService.getActivityList(activity);
	}
	
	@RequestMapping("/GetClosedActivities")
	@ResponseBody
	public List<ActivityGetActivities> getClosedActivities(ActivityGetActivities activity) {
		
		activity.setLocked(1);
		
		return activityService.getActivityList(activity);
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
	
	@GetMapping("/IncidentDetail")
	public ModelAndView getIncidentDetail(ModelAndView model, @RequestParam("activityId") int activityId) {
		
		ActivityGetActivityDetail activityDetail = activityService.getActivityDetail(activityId);
		List<ActivityGetIncidentApparatus> apparatus = activityService.getIncidentApparatus(activityId);
		List<ActivityGetIncidentPositions> positions = activityService.getIncidentPositions(activityId);
		List<LookupList> incidentType = lookupListService.getLookupList("Activity", "IncidentType");
		
		model.addObject("activityDetail",activityDetail);
		model.addObject("apparatus", apparatus);
		model.addObject("positions",positions);
		model.addObject("incidentType", incidentType);
		model.setViewName("Activity/incidentDetail");
		
		return model;
	}
}
