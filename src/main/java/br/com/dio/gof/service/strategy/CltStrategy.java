package br.com.dio.gof.service.strategy;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

@Component
public class CltStrategy implements SalaryStrategy {
	private final BigDecimal inssTax = new BigDecimal("0.10");
	private final BigDecimal irfpTax = new BigDecimal("0.15");

	@Override
	public String getContractType() {
		return "CLT";
	}

	@Override
	public BigDecimal calculate(BigDecimal baseSalary) {
		BigDecimal inss = baseSalary.multiply(inssTax);
		BigDecimal salaryAfterInss = baseSalary.subtract(inss);
		BigDecimal irfp = salaryAfterInss.multiply(irfpTax);
		
		return baseSalary.subtract(inss).subtract(irfp);
	}

}
