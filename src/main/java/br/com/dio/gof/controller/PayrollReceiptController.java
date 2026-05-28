package br.com.dio.gof.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.dio.gof.model.PayrollReceipt;
import br.com.dio.gof.service.PayrollFacade;

@RestController
@RequestMapping("/payroll")
public class PayrollReceiptController {
	@Autowired
	private PayrollFacade payrollFacade;
	
	@GetMapping("/{employeeId}")
	public ResponseEntity<PayrollReceipt> getPayroll(@PathVariable Long employeeId) {
		return ResponseEntity.ok(payrollFacade.generateReceipt(employeeId));
	}

}
