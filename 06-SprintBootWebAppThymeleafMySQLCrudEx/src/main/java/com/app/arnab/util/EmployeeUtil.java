package com.app.arnab.util;

import java.util.Arrays;
import java.util.List;

import org.springframework.ui.Model;

//import org.springframework.stereotype.Component;

import com.app.arnab.entity.Employee;

//@Component
public interface EmployeeUtil {

	public static void calculateHraAndTa(Employee e) {
		// TODO Auto-generated method stub
		double hra = e.getEmpSal() * (12.0 / 100);
		double ta = e.getEmpSal() * (4.0 / 100);

		e.setEmpHra(hra);
		e.setEmpTa(ta);
	}

	public static void createDeptList(Model model) {
		List<String> deptCodelist = Arrays.asList("DEV", "QA", "BA", "ADMIN", "IT"); // in future deptRepo.findAll()
		List<String> deptValuelist = Arrays.asList("Developer", "Quality Analyst", "Business Analyst", "Administration",
				"Information Technology");
		model.addAttribute("deptCodes", deptCodelist);
		model.addAttribute("deptVals", deptValuelist);
	}
}
