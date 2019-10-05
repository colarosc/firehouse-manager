package com.volytica.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.LastModified;

import com.volytica.ems.service.PCRService;
import com.volytica.model.storedprocedure.EMSGetPCRStatusList;
import com.volytica.model.storedprocedure.EMSGetPCRs;

@Controller
@RequestMapping("/EMS")
public class EMSController {
	
	@Autowired
	PCRService pcrService;
	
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
	
	@GetMapping("/GetPCRs")
	@ResponseBody
	public List<EMSGetPCRs> getPCRs(String pcrId, String emsIncidentNumber, String startDate, String endDate, String firstName, String lastName) {
		
		return pcrService.getPCRs(pcrId, emsIncidentNumber, startDate, endDate, firstName, lastName);
	}
	/*
	@GetMapping("/GetClaims")
	@ResponseBody
	public List<EMSGetPCRs> getClaims(String pcrId) {
		
		return pcrService.getPCRs(pcrId);
	}
*/
	@GetMapping("/GetPCRStatusList/{status}")
	@ResponseBody
	public List<EMSGetPCRStatusList> getPCRStatusLists(@PathVariable("status") String status) {
		
		return pcrService.getPCRStatusList(status);
	}
}