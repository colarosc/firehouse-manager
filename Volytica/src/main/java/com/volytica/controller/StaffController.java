package com.volytica.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.access.annotation.Secured;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.fhm.staff.service.StaffService;
import com.volytica.model.storedprocedure.StaffGetStaff;
import com.volytica.model.storedprocedure.StaffGetStaffDetail;

@Controller
@RequestMapping("/Staff")
//@Secured({"ROLE_STAFF_READ","ROLE_DEPARTMENT_ADMIN"})
public class StaffController {

	@Autowired
	private StaffService staffService;
	
	@Autowired
	private HttpSession session;
	
	@RequestMapping("")
	public ModelAndView staffHome(ModelAndView model) {
		
		model.setViewName("Staff/index");
		
		return model;
	}
	
	@RequestMapping(path="/GetStaff/{status}",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public List<StaffGetStaff> getStaff(@PathVariable("status") String status) {
		
		Integer stationId = (Integer) session.getAttribute("defaultStation");
		
		return staffService.getStaff(status, stationId);
	}
	
	@RequestMapping(path="/GetStaffDetail/{staffId}",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public StaffGetStaffDetail getStaffDetail(@PathVariable("staffId") int staffId) {
		
		Integer stationId = (Integer) session.getAttribute("defaultStation");
		
		return staffService.getStaffDetail(staffId, stationId);
	}
	/*
	@RequestMapping("/GetStaffStatus/{staffId}")
	@ResponseBody
	public List<String> getStaffStatus(int staffId) {
		
		return null;
	}
	
	@RequestMapping("/GetStaffStatusDetail/{staffStatusId}")
	@ResponseBody
	public List<String> getStaffStatusDetail(int staffStatusId) {
		
		return null;
	}
	
	public List<String> saveStaff() {
		
		return null;
	}
	
	public List<String> saveStaffStatus() {
		
		return null;
	}*/
}
