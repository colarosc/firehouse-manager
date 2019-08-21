package com.volytica.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("DigitalDisplay")
public class DisplayBoard {

	@RequestMapping("")
	public String getDisplay() {
		
		return "DigitalDisplay/index";
	}
}
