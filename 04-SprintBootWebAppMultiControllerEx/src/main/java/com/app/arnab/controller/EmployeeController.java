package com.app.arnab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
@RequestMapping("/emp")
public class EmployeeController {
	
	public String getName() {
		return "Data";
	}

	@RequestMapping(
		value = {"/login", "home"},
		method = {
				RequestMethod.GET,
				RequestMethod.POST
		}
	)
	public String showEmp() {
		return "EmpHome";
	}
}
