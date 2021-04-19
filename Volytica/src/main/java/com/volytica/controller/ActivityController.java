package com.volytica.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.volytica.activity.service.ActivityService;
import com.volytica.model.storedprocedure.ActivityAssignRole;
import com.volytica.model.storedprocedure.ActivityAssignStaff;
import com.volytica.model.storedprocedure.ActivityDeleteActivity;
import com.volytica.model.storedprocedure.ActivityGetActivities;
import com.volytica.model.storedprocedure.ActivityGetActivityDetail;
import com.volytica.model.storedprocedure.ActivityGetActivityImportDetail;
import com.volytica.model.storedprocedure.ActivityGetActivityTypes;
import com.volytica.model.storedprocedure.ActivityGetAssignedStaff;
import com.volytica.model.storedprocedure.ActivityGetIncidentApparatus;
import com.volytica.model.storedprocedure.ActivityGetIncidentAssignments;
import com.volytica.model.storedprocedure.ActivityGetIncidentPositions;
import com.volytica.model.storedprocedure.ActivityGetIncidentRoles;
import com.volytica.model.storedprocedure.ActivityGetIncidentStaff;
import com.volytica.model.storedprocedure.ActivityGetNonIncidentStaff;
import com.volytica.model.storedprocedure.ActivityLockActivity;
import com.volytica.model.storedprocedure.ActivitySaveActivity;
import com.volytica.model.storedprocedure.ActivityUnassignStaff;
import com.volytica.model.storedprocedure.ActivityUnlockActivity;
import com.volytica.model.storedprocedure.LookupList;
import com.volytica.util.service.LookupListService;

@Controller
@RequestMapping("/Activity")
@Secured("ROLE_ACTIVITY_READ")
public class ActivityController {

	static Logger log = Logger.getLogger(ActivityController.class);
	
	@Autowired
	private ActivityService activityService;
	
	@Autowired
	private HttpSession session;
	
	@Autowired
	private LookupListService lookupListService;
	
	@RequestMapping("")
	public String redirect() {

		return "redirect:/Activity/Incidents";
	}
	
	@RequestMapping("/Incidents")
	public ModelAndView incident(ModelAndView theModel) {
		
		theModel.setViewName("Activity/incident");
		
		return theModel;
	}
	
	@RequestMapping("/NonIncidents")
	public ModelAndView nonIncident(ModelAndView theModel) {
		
		theModel.setViewName("Activity/nonIncident");
		
		return theModel;
	}

	@RequestMapping("/GetOpenActivities")
	@ResponseBody
	public List<ActivityGetActivities> getOpenActivities(ActivityGetActivities activity) {
		
		activity.setLocked(0);
		activity.setDefaultStationId((Integer) session.getAttribute("defaultStation"));
		
		return activityService.getActivityList(activity);
	}
	
	@RequestMapping("/GetClosedActivities")
	@ResponseBody
	public List<ActivityGetActivities> getClosedActivities(ActivityGetActivities activity, Model model) {
		
		activity.setLocked(1);
		activity.setDefaultStationId((Integer) session.getAttribute("defaultStation"));
		
		return activityService.getActivityList(activity);
	}
	
	@PostMapping("/SaveActivity")
	@ResponseBody
	public ActivitySaveActivity saveActivity(ActivitySaveActivity activity) {
		
		activity.setStationId((Integer) session.getAttribute("defaultStation"));
		activity.setUsername(SecurityContextHolder.getContext().getAuthentication().getName());
		
		return activityService.saveActivity(activity);
	}
	
	@PostMapping("/LockActivity")
	@ResponseBody
	public ActivityLockActivity lockActivity(int activityId) {
		
		String userName = SecurityContextHolder.getContext().getAuthentication().getName();
		Integer stationId = (Integer) session.getAttribute("defaultStation");
		
		return activityService.lockActivity(activityId, stationId, userName);
	}
	
	@PostMapping("/UnlockActivity")
	@ResponseBody
	public ActivityUnlockActivity unlockActivity(int activityId) {
		
		String userName = SecurityContextHolder.getContext().getAuthentication().getName();
		Integer stationId = (Integer) session.getAttribute("defaultStation");
		
		return activityService.unlockActivity(activityId, stationId, userName);
	}
	
	@GetMapping("/IncidentDetail")
	public ModelAndView getIncidentDetail(ModelAndView model, @RequestParam("activityId") int activityId) {
		
		int stationId = (Integer) session.getAttribute("defaultStation");
		
		try {
			ActivityGetActivityDetail activityDetail = activityService.getActivityDetail(activityId, stationId);
		
			List<ActivityGetIncidentApparatus> apparatus = activityService.getIncidentApparatus(activityId);
			List<ActivityGetIncidentPositions> positions = activityService.getIncidentPositions(activityId);
			List<ActivityGetIncidentAssignments> assignments = activityService.getIncidentAssignments(activityId);
			List<ActivityGetActivityTypes> incidentType = activityService.getIncidentTypes(activityId, stationId);
			List<LookupList> city = lookupListService.getLookupList("Activity", "City");
			List<LookupList> emsOutcome = lookupListService.getLookupList("Activity", "EMSOutcome");
			List<LookupList> als = lookupListService.getLookupList("Activity", "ALS");
			List<LookupList> destination = lookupListService.getLookupList("Activity", "Destination");
			List<ActivityGetIncidentStaff> staff = activityService.getIncidentStaff(activityId);
			List<ActivityGetIncidentRoles> roles = activityService.getIncidentRoles(activityId, stationId);
			ActivityGetActivityImportDetail importDetail = activityService.getActivityImportDetail(activityId, stationId);
			
			model.addObject("activityDetail",activityDetail);
			model.addObject("apparatus", apparatus);
			model.addObject("positions",positions);
			model.addObject("assignments", assignments);
			model.addObject("incidentType", incidentType);
			model.addObject("city", city);
			model.addObject("emsOutcome", emsOutcome);
			model.addObject("als", als);
			model.addObject("destination", destination);
			model.addObject("staff", staff);
			model.addObject("roles", roles);
			model.addObject("importDetail", importDetail);
			model.setViewName("Activity/incidentDetail");
			
			activityId = activityDetail.getActivityId();
			
			return model;
		} catch (Exception e) {
			model.setViewName("/FHM/error");
			
			return model;
		}
	}
	
	@GetMapping("/GetAssignedStaff")
	@ResponseBody
	public List<ActivityGetAssignedStaff> getAssignedStaff(Integer activityId) {
		
		if(activityId == null) {
			activityId = 0;
		}
		
		return activityService.getAssignedStaff(activityId, (Integer) session.getAttribute("defaultStation"));
	}
	
	@PostMapping("/AssignStaffToActivity")
	@ResponseBody
	public ActivityAssignStaff assignStaffToActivity(ActivityAssignStaff assignment) {
		
		assignment.setStationId((Integer) session.getAttribute("defaultStation"));
		assignment.setUsername(SecurityContextHolder.getContext().getAuthentication().getName());
		
		return activityService.assignStaffToActivity(assignment);
	}
	
	@PostMapping("/UnassignStaffFromActivity")
	@ResponseBody
	public ActivityUnassignStaff unassignStaffToActivity(ActivityUnassignStaff assignment) {
		
		assignment.setStationId((Integer) session.getAttribute("defaultStation"));
		assignment.setUsername(SecurityContextHolder.getContext().getAuthentication().getName());
		
		return activityService.unassignStaffToActivity(assignment);
	}
	
	@PostMapping("/AssignStaffToRole")
	@ResponseBody
	public ActivityAssignRole assignStaffToRole(ActivityAssignRole role) {
		
		role.setStationId((Integer) session.getAttribute("defaultStation"));
		role.setUsername(SecurityContextHolder.getContext().getAuthentication().getName());
		
		return activityService.assignStaffToRole(role);
	}
	
	@PostMapping("/CreateNewActivity")
	@ResponseBody
	public ActivitySaveActivity createNewActivity(ActivitySaveActivity activity) {
		
		activity.setStationId((Integer) session.getAttribute("defaultStation"));
		activity.setUsername(SecurityContextHolder.getContext().getAuthentication().getName());
		
		return activityService.saveActivity(activity);
	}
	
	@GetMapping("/NonIncidentDetail")
	public ModelAndView getNonIncidentDetail(ModelAndView theModel, @RequestParam("activityId") int activityId) {
		
		ActivityGetActivityDetail activityDetail = activityService.getActivityDetail(activityId, (Integer) session.getAttribute("defaultStation"));
		List<ActivityGetActivityTypes> activityType = activityService.getNonIncidentTypes(activityId, (Integer) session.getAttribute("defaultStation"));
		List<ActivityGetNonIncidentStaff> staff = activityService.getNonIncidentStaff(activityId);
		List<ActivityGetIncidentAssignments> assignments = activityService.getIncidentAssignments(activityId);
		
		theModel.addObject("activityDetail", activityDetail);
		theModel.addObject("activityType", activityType);
		theModel.addObject("staff", staff);
		theModel.addObject("assignments", assignments);
		theModel.setViewName("Activity/nonIncidentDetail");
		
		return theModel;
	}
	
	@PostMapping("/DeleteActivity")
	@ResponseBody
	public ActivityDeleteActivity deleteActivity(int activityId) {
		
		int stationId = (Integer) session.getAttribute("defaultStation");
		String userName = SecurityContextHolder.getContext().getAuthentication().getName();
		
		return activityService.deleteActivity(activityId, stationId, userName);
	}
	
	@GetMapping("/GetActivityImportDetail")
	@ResponseBody
	public ActivityGetActivityImportDetail getActivityImportDetail(int activityId) {
		
		int stationId = (Integer) session.getAttribute("defaultStation");
		
		return activityService.getActivityImportDetail(activityId, stationId);
	}
	
	@GetMapping("/PrintIncidentDetail")
	public ModelAndView printIncidentDetail(ModelAndView model, @RequestParam("activityId") int activityId) {
		
		int stationId = (Integer) session.getAttribute("defaultStation");
		
		try {
			ActivityGetActivityDetail activityDetail = activityService.getActivityDetail(activityId, stationId);
		
			List<ActivityGetIncidentApparatus> apparatus = activityService.getIncidentApparatus(activityId);
			List<ActivityGetIncidentPositions> positions = activityService.getIncidentPositions(activityId);
			List<ActivityGetIncidentRoles> roles = activityService.getIncidentRoles(activityId, stationId);
			List<ActivityGetAssignedStaff> assignments = activityService.getAssignedStaff(activityId, stationId);
			
			model.addObject("activityDetail",activityDetail);
			model.addObject("apparatus", apparatus);
			model.addObject("positions",positions);
			model.addObject("roles", roles);
			model.setViewName("Activity/incidentDetailPrint");
			
			activityId = activityDetail.getActivityId();
			
			return model;
		} catch (Exception e) {
			model.setViewName("/FHM/error");
			
			return model;
		}
	}
}
