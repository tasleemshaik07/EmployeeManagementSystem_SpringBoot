package com.cdgn.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cdgn.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	public boolean existsByEmailAndPassword(String email,String password);
	public Optional<Employee> findByEmailAndPassword(String email,String password);
}