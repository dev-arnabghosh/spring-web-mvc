package com.app.arnab.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.arnab.entity.Employee;
import com.app.arnab.exception.EmployeeNotFoundException;
import com.app.arnab.repo.EmployeeRepository;
import com.app.arnab.service.IEmployeeService;
import com.app.arnab.util.EmployeeUtil;

@Service
public class EmployeeServiceImpl implements IEmployeeService {

	@Autowired
	private EmployeeRepository repo;

	/*
	 * private void calculateHraAndTa(Employee e) { // TODO Auto-generated method
	 * stub double hra = e.getEmpSal() * (12.0 / 100); double ta = e.getEmpSal() *
	 * (4.0 / 100);
	 * 
	 * e.setEmpHra(hra); e.setEmpTa(ta); }
	 */

	// @Autowired
	// private EmployeeUtil util;

	@Override
	public Integer saveEmployee(Employee e) {
		// util.calculateHraAndTa(e);
		EmployeeUtil.calculateHraAndTa(e);
		e = repo.save(e);
		return e.getEmpId();
	}

	@Override
	public void updateEmployee(Employee e) {
		// TODO Auto-generated method stub
		// util.calculateHraAndTa(e);
		EmployeeUtil.calculateHraAndTa(e);
		repo.save(e);
	}

	@Override
	public void deleteEmployee(Integer id) throws EmployeeNotFoundException {
		// TODO Auto-generated method stub
		// repo.deleteById(id);
		/*
		 * Optional<Employee> opt = repo.findById(id); if (opt.isPresent()) {
		 * repo.delete(opt.get()); } else { throw new
		 * EmployeeNotFoundException("EMPLOYEE ID: " + id + " is NOT FOUND!"); }
		 */

		repo.delete(this.getEmployeeById(id));
	}

	@Override
	public Employee getEmployeeById(Integer id) throws EmployeeNotFoundException {
		// TODO Auto-generated method stub
		/*
		 * Optional<Employee> opt = repo.findById(id); return opt.get();
		 */
		return repo.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("EMPLOYEE ID: " + id + " is NOT FOUND!"));

	}

	@Override
	public List<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
		List<Employee> list = repo.findAll();
		return list;
	}

}
