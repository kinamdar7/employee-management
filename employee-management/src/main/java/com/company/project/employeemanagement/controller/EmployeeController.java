package com.company.project.employeemanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.company.project.employeemanagement.entity.Employee;
import com.company.project.employeemanagement.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;

	@PostMapping
	public Employee createEmployee(@RequestBody Employee employee) {
		String name = employee.getName().substring(0, 3).toUpperCase();

		String lastID = employeeService.getMaxEmployeeId();
		System.out.println(lastID);

		int num = Integer.parseInt(lastID) + 1;
		String nextId = String.format("%03d", num); // pad with zeros
		System.out.println(nextId);

		String employeeId = "EMP" + name + nextId;
		System.out.println(employeeId);

		employee.setEmployeeID(employeeId);

		return employeeService.createEmployee(employee);
	}

	@GetMapping
	public List<Employee> getEmployees() {
		return employeeService.getAllEmployees();
	}

	@GetMapping("/get/{employeeID}")
	public Employee getEmployee(@PathVariable String employeeID) {
		return employeeService.getEmployeeById(employeeID);
	}

	@DeleteMapping("/delete/{employeeID}")
	public String deleteEmployee(@PathVariable String employeeID) {
		int result = 0;
		result = employeeService.deleteEmployee(employeeID);
		if (result == 1)
			return "Success! Employee with Employee ID: " + employeeID + "Deleted Succesfuly";
		else
			return "Error! Employee with Employee ID: " + employeeID + "Cannot be Deleted!";
	}

	@PostMapping("/bulk")
	public List<Employee> createEmployees(@RequestBody List<Employee> employees) {
		// Get last ID from DB
		String lastID = employeeService.getMaxEmployeeId();
		int num = Integer.parseInt(lastID); // starting number

		for (Employee employee : employees) {
			String namePrefix = employee.getName().substring(0, 3).toUpperCase();
			num++; // increment for each employee
			String nextId = String.format("%03d", num);
			String employeeId = "EMP" + namePrefix + nextId;
			employee.setEmployeeID(employeeId);
		}

		return employeeService.createEmployees(employees); // saveAll in service
	}
	
	@PostMapping("/update/{employeeID}")
	public Employee updateEmployee(@PathVariable String employeeID, @RequestBody Employee empl) {

		return employeeService.updateEmployee(employeeID, empl);
	}

}
