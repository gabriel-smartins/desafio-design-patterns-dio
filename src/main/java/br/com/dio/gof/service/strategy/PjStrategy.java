package br.com.dio.gof.service.strategy;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

@Component
public class PjStrategy implements SalaryStrategy {
	private final BigDecimal fixTax = new BigDecimal("0.06");

	@Override
	public String getContractType() {
		return "PJ";
	}

	@Override
	public BigDecimal calculate(BigDecimal baseSalary) {
		BigDecimal tax = baseSalary.multiply(fixTax);
		
		return baseSalary.subtract(tax);
	}

}
