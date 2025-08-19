package com.SpringREST.service;

import java.util.List;

import com.SpringREST.model.Employee;
public interface EmployeeService {
	List<Employee>findAll();
	Employee findById(int id);
	List<Employee>findByCompany(String company);
	List<Employee> findByIdLessThan(int id);
	List<Employee> findByIdBetween(int low, int higt);
	int DeleteById(int id);
	Employee save(Employee e);
	
}
