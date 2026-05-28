package br.com.dio.gof.service;

import br.com.dio.gof.model.PayrollReceipt;

public interface PayrollFacade {
	PayrollReceipt generateReceipt(Long employeeId);
}
