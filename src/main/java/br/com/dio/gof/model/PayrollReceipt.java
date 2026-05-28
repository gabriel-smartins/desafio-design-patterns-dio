package br.com.dio.gof.model;

import java.math.BigDecimal;

public class PayrollReceipt {
	private String employeeName;
	private String employeeContractType;
	private BigDecimal netSalary;
	
	public PayrollReceipt(String employeeName, String employeeContractType, BigDecimal netSalary) {
		this.employeeName = employeeName;
		this.employeeContractType = employeeContractType;
		this.netSalary = netSalary;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public String getEmployeeContractType() {
		return employeeContractType;
	}

	public void setEmployeeContractType(String employeeContractType) {
		this.employeeContractType = employeeContractType;
	}

	public BigDecimal getNetSalary() {
		return netSalary;
	}

	public void setNetSalary(BigDecimal netSalary) {
		this.netSalary = netSalary;
	}
	
	
	
}
