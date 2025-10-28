package com.employee.payroll.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.payroll.model.Employee;
import com.employee.payroll.model.Payroll;
import com.employee.payroll.repository.PayrollRepository;
import com.employee.payroll.service.PayrollService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/api/payroll")
@CrossOrigin("*")
public class PayrollController {
	
	@Autowired
	private PayrollService payrollService;
	
	@PostMapping("/calculate/{employee}/{taxRate}")
	public ResponseEntity<Payroll> calculatePayroll(@PathVariable Long employee, @PathVariable double taxRate) {
		//TODO: process POST request
		Payroll payroll= payrollService.calculatePayroll(employee,taxRate);
		if(payroll!=null)
		{
			return new ResponseEntity(payroll,HttpStatus.OK);
		}
		
		return new ResponseEntity("Employee Not Found",HttpStatus.NOT_FOUND);
	}
	
	@GetMapping
	public ResponseEntity<List<Payroll>> getAllPayroll() {
		List<Payroll> payroll=payrollService.getAllPayroll();
		if(payroll.isEmpty())
		{
			return new ResponseEntity("Not Found",HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<List<Payroll>>(payroll,HttpStatus.OK);
	}
	
	@GetMapping("/{Id}")
	public ResponseEntity<Payroll> getPayrollById(@PathVariable Long Id)
	{
		Payroll payroll= payrollService.getEmployeeById(Id);
		if(payroll!=null)
		{
			return new ResponseEntity<Payroll>(payroll,HttpStatus.OK);
		}
		else
		{
			return new ResponseEntity("Sorry! Employee Payroll Not Found!", HttpStatus.NOT_FOUND);
		}
	}
	
	@DeleteMapping("/{Id}")
	public void deletePayrollById(@PathVariable Long Id)
	{
		payrollService.deletePayrollById(Id);
	}

}
