package com.SpringREST.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.SpringREST.model.Employee;
@Repository
public interface EmployeeDao extends JpaRepository<Employee, Integer>{
	List<Employee>findAll();
	Employee findById(int id);
	List<Employee>findByCompany(String company);
	List<Employee> findByIdLessThan(int id);
	List<Employee> findByIdBetween(int low, int higt);
	
	@Query(value = "delete from Employee where id=:a")
	@Modifying
	int DeleteById(@Param("a") int id);
	
	//add and update
	Employee save(Employee e);

}
