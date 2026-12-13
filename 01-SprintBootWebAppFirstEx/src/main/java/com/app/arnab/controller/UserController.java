package com.app.arnab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller // creating object + HTTP Protocol
public class UserController {

	//@RequestMapping(value="/home", method = RequestMethod.GET)
	@GetMapping("/home")
	public String showHomePage() {
		return "UserHome";
	}
	
}


