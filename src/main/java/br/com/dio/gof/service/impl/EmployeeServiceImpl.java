package br.com.dio.gof.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.dio.gof.model.Employee;
import br.com.dio.gof.model.EmployeeRepository;
import br.com.dio.gof.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	private EmployeeRepository repository;

	@Override
	public Employee create(Employee employee) {
		return repository.save(employee);
	}

	@Override
	public List<Employee> findAll() {
		return repository.findAll();
	}

	@Override
	public Employee findById(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));
	}

	@Override
	public void delete(Long id) {
		repository.deleteById(id);
	}



}
