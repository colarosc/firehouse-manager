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
import com.volytica.ems.service.PCRService;
import com.volytica.model.storedprocedure.EMSGetClaims;
import com.volytica.model.storedprocedure.EMSGetPCRStatusList;
import com.volytica.model.storedprocedure.EMSGetPCRs;
import com.volytica.model.storedprocedure.EMSGetDashboardTotals;

@Controller
@RequestMapping("/EMS")
public class EMSController {
	
	@Autowired
	PCRService pcrService;
	
	@Autowired
	ClaimsService claimsService;
	
	@GetMapping("")
	public ModelAndView getMain(ModelAndView theModel) {
		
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
	public List<EMSGetPCRs> getPCRs(String pcrId, String incidentNumber, String startDate, String endDate, String firstName, String lastName) {
		
		return pcrService.getPCRs(pcrId, incidentNumber, startDate, endDate, firstName, lastName);
	}
	
	@RequestMapping("/GetClaims")
	@ResponseBody
	public List<EMSGetClaims> getClaims(String pcrId, String incidentNumber, String billingCompanyId, String startDate, String endDate) {
		
		return claimsService.getClaims(pcrId, incidentNumber, billingCompanyId, startDate, endDate);
	}

	@GetMapping("/GetPCRStatusList/{status}")
	@ResponseBody
	public List<EMSGetPCRStatusList> getPCRStatusLists(@PathVariable("status") String status) {
		
		return pcrService.getPCRStatusList(status);
	}
}