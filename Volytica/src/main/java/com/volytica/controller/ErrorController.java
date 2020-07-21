package com.volytica.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class ErrorController {

	@GetMapping("Error")
	public ModelAndView errorPage(HttpServletRequest request, ModelAndView model) {
		
		String errorMessage = "";
		Integer errorCode = (Integer) request.getAttribute("javax.servlet.error.status_code");
		
		switch (errorCode) {
			case 400: {
				errorMessage = "Bad Request";
				break;
			}
			case 403: {
				errorMessage = "Access not authorized.";
				break;
			}
			case 404: {
				errorMessage = "Resource not found.";
				break;
			}
			case 405: {
				errorMessage = "Method not allowed.";
				break;
			}
			case 500: {
				errorMessage = "Oops! Something went wrong.";
				break;
			}
			default: {
				errorMessage = "Unknown issue occurred.";
			}
		}
		
		model.setViewName("error");
		model.addObject("errorCode",errorCode.toString());
		model.addObject("errorMessage", errorMessage);
		model.addObject("errorDetail",request.toString());
		
		return model;
	}
}
