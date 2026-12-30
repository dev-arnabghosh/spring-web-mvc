/**
 * 
 */
package com.app.arnab.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.app.arnab.entity.Employee;
import com.app.arnab.exception.EmployeeNotFoundException;
import com.app.arnab.service.IEmployeeService;
import com.app.arnab.util.EmployeeUtil;

/**
 * 
 */
@Controller
@RequestMapping("/employee")
public class EmployeeController {

	@Autowired
	private IEmployeeService service;

	/***
	 * 1. SHOW REGISTER PAGE This method is used to display Register Page when
	 * end-user enters /register with GET Type
	 */
	@GetMapping("/register")
	public String showRegisterPage(Model model) {
		EmployeeUtil.createDeptList(model); // common code for both register and edit
		return "EmployeeRegister";
	}

	/**
	 * 2. ON CLICK FORM SUBMIT, READ DATA (@MODELATTRIBUTE) This method is used to
	 * read Form data as Model Attribute It will make call to service method by
	 * passing same form object Service method returns PK(ID). Controller returns
	 * String message back to UI using Model
	 * 
	 * @param employee
	 * @param model
	 * @return
	 */
	@PostMapping("/save")
	public String saveFormData(@ModelAttribute Employee e, Model model) {
		Integer id = service.saveEmployee(e);
		String message = new StringBuffer().append("Employee '").append(id).append("' CREATED").toString();
		model.addAttribute("message", message);
		EmployeeUtil.createDeptList(model); // common code for both register and edit
		return "EmployeeRegister";
	}

	/***
	 * 3. Display all rows as a table This method is executed for request URL /all +
	 * GET. It will fetch data from Service as List<T> Send this data to UI(View)
	 * using Model(I) In UI use th:each="tempVariable:${collectionName}" to read
	 * data and print as HTML Table.
	 * 
	 * @param model
	 * @param message
	 * @return
	 */
	@GetMapping("/all")
	public String showData(Model model, @RequestParam(value = "message", required = false) String message) {
		List<Employee> list = service.getAllEmployees();
		model.addAttribute("list", list);
		model.addAttribute("message", message);
		return "EmployeeData";
	}

	/**
	 * 4. Delete based on id On Click Delete Hyperlink, a Request is made by browser
	 * looks like /employee/delete?id=someVal. Read data using
	 * Annotation @RequestParam and call service to delete from db.
	 * 
	 * @param empId
	 * @param attributes
	 * @return
	 */
	@GetMapping("/delete")
	public String deleteData(@RequestParam("id") Integer empId, RedirectAttributes attributes) {
		String msg = null;
		try {
			service.deleteEmployee(empId);
			msg = "EMPLOYEE " + empId + " DELETED!";
		} catch (EmployeeNotFoundException e) {
			// TODO: handle exception
			e.printStackTrace();
			msg = e.getMessage();
		}
		attributes.addAttribute("message", msg);
		return "redirect:all";
	}

	/**
	 * 5. On Click Edit Link(Hyperlink) Show data in Edit form. When end user clicks
	 * on EDIT Link, internal request looks like /edit?empId=10 Read DB Row using
	 * service call, that may return employee object else throw exception (if not
	 * found). If object is present use Model to send that object to Form(UI). Else
	 * redirect to /all with ErrorMessage(Redirect Attributes).
	 * 
	 * @param id
	 * @param model
	 * @param attributes
	 * @return
	 */
	@GetMapping("/edit")
	public String showEdit(@RequestParam(value = "id") Integer id, Model model, RedirectAttributes attributes) {
		String page = null;
		try {
			Employee employee = service.getEmployeeById(id);
			page = "EmployeeEdit";
			model.addAttribute("employee", employee);
			System.out.println(employee);
			EmployeeUtil.createDeptList(model); // common code for both register and edit
		} catch (EmployeeNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			attributes.addAttribute("message", e.getMessage());
			page = "redirect:all";
		}
		return page;
	}

	// 6. Update Form Data and submit
	@PostMapping("/update")
	public String updateData(@ModelAttribute Employee employee, RedirectAttributes attributes) {
		service.updateEmployee(employee);
		attributes.addAttribute("message", "Employee '" + employee.getEmpId() + "' Updated!");
		return "redirect:all";
	}

}
