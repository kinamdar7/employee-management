package com.company.project.employeemanagement.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.company.project.employeemanagement.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, String> {

	Optional<Employee> findByEmployeeID(String employeeID);

	boolean existsByEmployeeID(String employeeID);

	int deleteByEmployeeID(String employeeID);

	//this method just gives list of all employee id's exist
	@Query("SELECT e.employeeID FROM Employee e")
	List<String> findAllEmployeeIds();

	/*
	 * @Query("SELECT e FROM Employee e WHERE e.employeeID = :employeeID") Employee
	 * findEmployeeByEmployeeID(String employeeID);
	 */
	
	@Query(value = "SELECT COALESCE(LPAD(MAX(RIGHT(employeeid, 3))::text, 3, '0'), '000') FROM employee", nativeQuery = true)
	String findMaxEmployeeIdSuffix();


}