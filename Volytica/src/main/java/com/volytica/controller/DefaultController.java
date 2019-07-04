package com.volytica.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.volytica.ems.dao.ClaimsDAO;
import com.volytica.findraising.model.ClaimsTable;

@Controller
public class DefaultController {
	
	@Autowired
	private ClaimsDAO claimsDAO;
	
	@RequestMapping("/")
	public String defaultView(Model theModel) {
		
		List<ClaimsTable> theClaims = claimsDAO.getClaims();
		
		theModel.addAttribute("inclist",theClaims);
		
		return "test";
	}

}
