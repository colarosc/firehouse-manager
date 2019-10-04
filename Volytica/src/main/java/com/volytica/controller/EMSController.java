package com.volytica.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.volytica.ems.service.PCRService;
import com.volytica.model.storedprocedure.EMSGetBilledPCRs;
import com.volytica.model.storedprocedure.EMSGetIncompletePCRs;
import com.volytica.model.storedprocedure.EMSGetMissingPCRs;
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
	public List<EMSGetPCRs> getPCRs(String pcrId) {
		
		return pcrService.getPCRs(pcrId);
	}
	
	@GetMapping("/GetClaims")
	@ResponseBody
	public List<EMSGetPCRs> getClaims(String pcrId) {
		
		return pcrService.getPCRs(pcrId);
	}
	
	@GetMapping("/GetMissingPCRs")
	@ResponseBody
	public List<EMSGetMissingPCRs> getMissingPCRs() {
		
		return pcrService.getMissingPCRs();
	}
	
	@GetMapping("/GetIncompletePCRs")
	@ResponseBody
	public List<EMSGetIncompletePCRs> getIncompletePCRs() {
		
		return pcrService.getIncompletePCRs();
	}
	
	@GetMapping("/GetBilledPCRs")
	@ResponseBody
	public List<EMSGetBilledPCRs> getBilledPCRs() {
		
		return pcrService.getBilledPCRs();
	}
}