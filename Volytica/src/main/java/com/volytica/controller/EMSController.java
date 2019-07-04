package com.volytica.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.volytica.ems.dao.ClaimsDAO;

@Controller
@RequestMapping("/EMS")
public class EMSController {
	
	@RequestMapping("")
	@ResponseBody
	public String home() {
		return "EMS home...";
	}
}
