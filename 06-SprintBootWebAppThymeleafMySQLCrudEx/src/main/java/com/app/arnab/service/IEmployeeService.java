package com.app.arnab.service;

import java.util.List;

import com.app.arnab.entity.Employee;
import com.app.arnab.exception.EmployeeNotFoundException;

public interface IEmployeeService {

	Integer saveEmployee(Employee e);
	
	void updateEmployee(Employee e);
	
	void deleteEmployee(Integer id) throws EmployeeNotFoundException;
	
	Employee getEmployeeById(Integer id) throws EmployeeNotFoundException;
	
	List<Employee> getAllEmployees();
}
