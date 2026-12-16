package com.app.arnab.controller;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.app.arnab.bean.User;

@Controller
public class UserController {
	@RequestMapping(value="/info", method = RequestMethod.GET)
	public String showUserPage(
			// Model model
			//ModelMap model
			Map<String, Object> model
			) {
		System.out.println(model.getClass().getName());
		model.put("uname", "AJAY1");
		model.put("cname", "SBMS1");		
		return "UserHome";
	}
	
	@RequestMapping(value="/obj", method=RequestMethod.GET)
	public String showUserOb(Model model) {
		
		// Sending one user object
		User user = new User(10, "Arnab Ghosh", "Developer");// repo.findBy(10);
		model.addAttribute("obj", user);
		
		// Sending Collection of user
		List users = List.of(
				new User(10, "AA", "XYZ"),
				new User(11, "BB", "MNO"),
				new User(12, "CC", "XYZ"),
				new User(13, "DD", "MNO")
		); //repo.findAll();
		model.addAttribute("listObj", users);
		
		return "UserData";
	}
}
