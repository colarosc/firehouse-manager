package com.volytica.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.volytica.ems.service.ClaimsService;
import com.volytica.ems.service.EMSService;
import com.volytica.ems.service.InterceptService;
import com.volytica.ems.service.PCRService;
import com.volytica.model.storedprocedure.EMSGetActivity;
import com.volytica.model.storedprocedure.EMSGetClaims;
import com.volytica.model.storedprocedure.EMSGetPCRStatusList;
import com.volytica.model.storedprocedure.EMSGetPCRs;
import com.volytica.model.storedprocedure.EMSGetDashboardTotals;
import com.volytica.model.storedprocedure.EMSGetIntercepts;

@Controller
@RequestMapping("/EMS")
public class EMSController {
	
	@Autowired
	PCRService pcrService;
	
	@Autowired
	ClaimsService claimsService;
	
	@Autowired
	EMSService emsService;
	
	@Autowired
	InterceptService interceptService;
	
	@GetMapping("")
	public ModelAndView getMain(ModelAndView theModel) {
		
		EMSGetDashboardTotals dashboardTotals = emsService.getDashboardTotals();
		
		theModel.addObject("dashboardTotals", dashboardTotals);
		theModel.setViewName("EMS/index"); 
		
		return theModel;
	}
	
	@GetMapping("/GetBillingList")
	@ResponseBody
	public String getBillingList(String listType) {
		
		return null;
	}
	
	@RequestMapping("/GetPCRs")
	@ResponseBody
	public List<EMSGetPCRs> getPCRs(Integer pcrId, String externalSourceId, String incidentNumber, String startDate, String endDate, String firstName, String lastName) {
		
		return pcrService.getPCRs(pcrId, externalSourceId, incidentNumber, startDate, endDate, firstName, lastName);
	}
	
	@RequestMapping("/GetClaims")
	@ResponseBody
	public List<EMSGetClaims> getClaims(Integer emsClaimsId, String externalPcrId, String emsIncidentNumber, String externalSourceId, String startDate, String endDate, String firstName, String lastName) {
		
		return claimsService.getClaims(emsClaimsId, externalPcrId, emsIncidentNumber, externalSourceId, startDate, endDate, firstName, lastName);
	}

	@GetMapping("/GetPCRStatusList/{status}")
	@ResponseBody
	public List<EMSGetPCRStatusList> getPCRStatusLists(@PathVariable("status") String status) {
		
		return pcrService.getPCRStatusList(status);
	}
	
	@RequestMapping("/GetIntercepts")
	@ResponseBody
	public List<EMSGetIntercepts> getIntercepts(Integer interceptId, String pcrId, String emsIncidentNumber, String externalSourceId, String startDate, String endDate, String firstName, String lastName) {
		
		return interceptService.getIntercepts(interceptId, pcrId, emsIncidentNumber, externalSourceId, startDate, endDate, firstName, lastName);
	}
	
	@RequestMapping("/GetActivity")
	@ResponseBody
	public List<EMSGetActivity> getActivity(int activityId) {
		
		return emsService.getActivity(activityId);
	}
	
	@RequestMapping("/Intercepts")
	public ModelAndView interceptHome(ModelAndView theModel) {
		
		theModel.setViewName("EMS/intercept"); 
		
		return theModel;
	}
}