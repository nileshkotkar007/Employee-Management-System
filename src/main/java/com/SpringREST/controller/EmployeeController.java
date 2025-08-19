package com.SpringREST.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.SpringREST.model.Employee;
import com.SpringREST.service.EmployeeService;

@RestController
public class EmployeeController {
	@Autowired
	private EmployeeService es;

	@GetMapping(value = "/")
	public void m1() {
		System.out.println("We are in m1 method");
	}

	@GetMapping(value = "/findAll")
	public List<Employee> findAll() {
		return es.findAll();
	}

	@GetMapping(value = "/req1/{id}")
	public Employee findById(@PathVariable int id) {
		return es.findById(id);

	}

	@GetMapping(value = "/req2/{company}")
	public List<Employee> findByCompany(@PathVariable String company) {
		return es.findByCompany(company);

	}

	@GetMapping(value = "/req3/{id}")
	public List<Employee> findByIdLessThan(@PathVariable int id) {
		return es.findByIdLessThan(id);

	}

	@GetMapping(value = "/req4/{a}/{b}")
	public List<Employee> findByIdBetween(@PathVariable int a, @PathVariable int b) {
		return es.findByIdBetween(a, b);

	}

	@DeleteMapping(value = "/req5/{id}")
	public int DeleteById(@PathVariable int id) {
		return es.DeleteById(id);
	}

	@PostMapping(value = "/req6")
	public Employee add(@RequestBody Employee e) {
		return es.save(e);

	}
	
	//fetch with id and use in postman
	@PutMapping(value = "/req7")
	public Employee update(@RequestBody Employee e) {
		return es.save(e);

	}
	

}
