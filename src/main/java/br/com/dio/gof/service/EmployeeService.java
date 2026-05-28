package br.com.dio.gof.service;

import java.util.List;

import br.com.dio.gof.model.Employee;

public interface EmployeeService {
	Employee create(Employee employee);
	List<Employee> findAll();
	Employee findById(Long id);
	void delete(Long id);
}
