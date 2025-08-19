package com.SpringREST.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.SpringREST.dao.EmployeeDao;
import com.SpringREST.model.Employee;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	private EmployeeDao ed;

	@Override
	public List<Employee> findAll() {
		return ed.findAll();
	}

	@Override
	public Employee findById(int id) {
		return ed.findById(id);
	}

	@Override
	public List<Employee> findByCompany(String company) {
		return ed.findByCompany(company);
	}

	@Override
	public List<Employee> findByIdLessThan(int id) {
		return ed.findByIdLessThan(id);
	}

	@Override
	public List<Employee> findByIdBetween(int low, int higt) {
		return ed.findByIdBetween(low, higt);
	}

	@Override
	
	public int DeleteById(int id) {
		return ed.DeleteById(id);
	}

	@Override
	public Employee save(Employee e) {
		return ed.save(e);
	}
	

	

}
