package com.cdgn.service;

import java.awt.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cdgn.model.Employee;
import com.cdgn.repository.EmployeeRepository;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepository repo;

	public Employee saveEmployee(Employee employee) {
		return repo.save(employee);
	}

	public boolean login(String email, String password) {
		boolean status = repo.existsByEmailAndPassword(email, password);
		if(status) {
			return true;
		}
		return false;
	}

	public java.util.List<Employee> findAll() {
		// TODO Auto-generated method stubd
		return repo.findAll();
	}

	
	public void deleteById(int id) {
	
			repo.deleteById(id);
			
	}

	public Employee findEmployee(int id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}

	public Employee findByEmailAndPassword(String email, String password) {
		// TODO Auto-generated method stub
		return repo.findByEmailAndPassword(email, password).orElse(null);
	}
}