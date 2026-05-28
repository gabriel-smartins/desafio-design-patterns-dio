package br.com.dio.gof.service.strategy;

import java.math.BigDecimal;

public interface SalaryStrategy {
	String getContractType();
	BigDecimal calculate(BigDecimal baseSalary);
}
