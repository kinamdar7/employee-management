package com.company.project.employeemanagement.service.impl;

import com.company.project.employeemanagement.entity.Employee;
import com.company.project.employeemanagement.repository.EmployeeRepository;
import com.company.project.employeemanagement.service.EmployeeService;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public Employee createEmployee(Employee empl) {
		String employeeID = empl.getEmployeeID();
		if (employeeRepository.existsByEmployeeID(employeeID)) {
			throw new RuntimeException("EmployeeID already exists");
		}

		return employeeRepository.save(empl);
	}

	@Override
	public List<Employee> getAllEmployees() {
		return employeeRepository.findAll();
	}

	@Override
	public Employee getEmployeeById(String employeeID) {
		return employeeRepository.findByEmployeeID(employeeID)
				.orElseThrow(() -> new RuntimeException("Employee not found"));
	}

	@Override
	public Employee updateEmployee(String employeeID, Employee employee) {
		Employee existing = getEmployeeById(employeeID);
		
		if(employee.getName() != null)
			existing.setName(employee.getName());
		
		if(employee.getEmail() != null)
			existing.setEmail(employee.getEmail());
		
		if(employee.getDepartment() != null)
			existing.setDepartment(employee.getDepartment());
		
		if(employee.getSalary() != null)
			existing.setSalary(employee.getSalary());
				
		return employeeRepository.save(existing);
	}

	@Override
	@Transactional
	public int deleteEmployee(String employeeID) {
		int result = 0;
		result = employeeRepository.deleteByEmployeeID(employeeID);
		return result;
	}

	@Override
	public List<String> getAllEmployeeIds() {
		return employeeRepository.findAllEmployeeIds();
	}

	@Override
	public String getMaxEmployeeId() {
		return employeeRepository.findMaxEmployeeIdSuffix();
	}
	
	@Override
	public List<Employee> createEmployees(List<Employee> employees) {
	    return employeeRepository.saveAll(employees);
	}

}
