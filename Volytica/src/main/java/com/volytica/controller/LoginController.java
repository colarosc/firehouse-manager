package com.volytica.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.volytica.model.storedprocedure.LoginStatistics;
import com.volytica.user.service.UserService;

@Controller
public class LoginController {

	@Autowired
	UserService user;
	
	@RequestMapping(value = "/UserLogin", method = RequestMethod.GET)
    public String loginPage(@RequestParam(value = "error", required = false) String error, 
                            @RequestParam(value = "logout", required = false) String logout,
                            Model model) {
        String errorMessge = null;
        if(error != null) {
            errorMessge = "Username or Password is incorrect !!";
        }
        if(logout != null) {
            errorMessge = "You have been successfully logged out !!";
        }
        model.addAttribute("errorMessge", errorMessge);
        
        LoginStatistics stats = user.getLoginScreenStatistics();
        model.addAttribute("stats", stats);
        
        return "customLogin";
    }
	
	@RequestMapping(path="/SessionCheck",produces=MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public String checkSessionValidation() {
		return "{\"session\":\"ok\"}";
	}
}
