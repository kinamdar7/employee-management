package com.company.project.employeemanagement.service;

import com.company.project.employeemanagement.entity.*;
import java.util.List;

public interface EmployeeService {
	Employee createEmployee(Employee empl);

	List<Employee> getAllEmployees();

	Employee getEmployeeById(String employeeID);

	/*
	 * Employee getEmployeeByName(String name);
	 * 
	 * Employee getEmployeeEmail(String email);
	 * 
	 * Employee getEmployeeDepartment(String department);
	 * 
	 * Employee getEmployeeCreatedDate(String createdDate);
	 */

	public Employee updateEmployee(String id, Employee employee);
	
	public int deleteEmployee(String employeeID);
	
	public List<String> getAllEmployeeIds();
	
	public String getMaxEmployeeId();
	
	public List<Employee> createEmployees(List<Employee> employees);

}