package com.volytica.controller;

import org.springframework.security.access.annotation.Secured;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/Staff")
@Secured("ROLE_STAFF_READ")
public class StaffController {

	@RequestMapping("")
	public ModelAndView staffHome(ModelAndView theModel) {
		
		return null;
	}
}
