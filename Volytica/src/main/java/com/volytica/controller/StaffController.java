package com.volytica.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.fhm.staff.service.StaffService;
import com.volytica.model.storedprocedure.StaffGetStaff;
import com.volytica.model.storedprocedure.StaffGetStaffDetail;
import com.volytica.model.storedprocedure.StaffGetStatus;
import com.volytica.model.storedprocedure.StaffGetStatusDetail;
import com.volytica.model.storedprocedure.StaffSaveStaff;
import com.volytica.model.storedprocedure.StaffSaveStaffStatus;
import com.volytica.security.SecurityConfig;

@Controller
@RequestMapping("/Staff")
@Secured({"ROLE_STAFF_READ","ROLE_DEPARTMENT_ADMIN"})
public class StaffController {
	
	static Logger log = Logger.getLogger(SecurityConfig.class);

	@Autowired
	private StaffService staffService;
	
	@Autowired
	private HttpSession session;
	
	@RequestMapping("")
	public ModelAndView staffHome(ModelAndView model) {
		
		model.setViewName("Staff/staff");
		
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
	
	@RequestMapping(path="/GetStaffStatus/{staffId}",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public List<StaffGetStatus> getStaffStatus(@PathVariable("staffId") int staffId) {
		
		Integer stationId = (Integer) session.getAttribute("defaultStation");
		
		return staffService.getStaffStatus(staffId, stationId);
	}
	
	@RequestMapping(path="/GetStaffStatusDetail/{staffStatusId}",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public StaffGetStatusDetail getStaffStatusDetail(@PathVariable("staffStatusId") int staffStatusId) {
		
		Integer stationId = (Integer) session.getAttribute("defaultStation");
		
		return staffService.getStaffStatusDetail(staffStatusId, stationId);
	}
	
	@PostMapping(path="/SaveStaff",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public StaffSaveStaff saveStaff(StaffSaveStaff staffSaveStaff) {
		
		log.info(staffSaveStaff.toString());
		
		staffSaveStaff.setStationId((Integer) session.getAttribute("defaultStation"));
		staffSaveStaff.setUsername(SecurityContextHolder.getContext().getAuthentication().getName());
		
		return staffService.saveStaff(staffSaveStaff);
	}
	
	@PostMapping(path="/SaveStaffStatus",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public StaffSaveStaffStatus safeStaffStatus(StaffSaveStaffStatus staffSaveStaffStatus) {
		
		staffSaveStaffStatus.setStationId((Integer) session.getAttribute("defaultStation"));
		staffSaveStaffStatus.setUsername(SecurityContextHolder.getContext().getAuthentication().getName());
		
		return staffService.saveStaffStatus(staffSaveStaffStatus);
	}
}
