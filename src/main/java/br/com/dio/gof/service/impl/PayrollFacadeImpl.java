package br.com.dio.gof.service.impl;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import br.com.dio.gof.model.EmployeeRepository;
import br.com.dio.gof.model.PayrollReceipt;
import br.com.dio.gof.service.PayrollFacade;
import br.com.dio.gof.service.strategy.SalaryStrategy;

@Service
public class PayrollFacadeImpl implements PayrollFacade {
	private final EmployeeRepository repository;
	private final Map<String, SalaryStrategy> strategies;
	
	public PayrollFacadeImpl(EmployeeRepository repository, List<SalaryStrategy> strategyList) {
		this.repository = repository;
		this.strategies = strategyList.stream()
				.collect(Collectors.toMap(
						SalaryStrategy::getContractType,
						strategy -> strategy
						));
	}

	@Override
	public PayrollReceipt generateReceipt(Long employeeId) {
		var employee = repository.findById(employeeId)
	            .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));
		
		var strategy = strategies.get(employee.getContractType().toString());
		
		if(strategy == null) {
			throw new IllegalArgumentException("Estratégia de contrato não suportada");
		}
		
		var netSalary = strategy.calculate(employee.getBaseSalary());
		
		return new PayrollReceipt(employee.getName(), employee.getContractType().toString(), netSalary);
	}

}
