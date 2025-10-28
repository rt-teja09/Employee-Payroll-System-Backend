package com.employee.payroll.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.payroll.model.Employee;
import com.employee.payroll.model.Payroll;
import com.employee.payroll.repository.EmployeeRepository;
import com.employee.payroll.repository.PayrollRepository;


@Service
public class PayrollEmployeeImp implements PayrollService {
	
	@Autowired
	PayrollRepository payrollRepository;
	
	@Autowired
	EmployeeRepository employeeRepository;
	@Override
	public Payroll calculatePayroll(Long employee, double taxRate) {
		// TODO Auto-generated method stub
		
		Employee currentEmployee= employeeRepository.findById(employee).orElse(null);
		if(currentEmployee!= null)
		{
			double baseSalary = currentEmployee.getEmployeeSalary();
			double taxDeductions= baseSalary *taxRate/100;
			double netSalary = baseSalary - taxDeductions;
			
			Payroll payRoll = new Payroll();
			payRoll.setEmployee(currentEmployee);
			payRoll.setBaseSalary(baseSalary);
			payRoll.setTaxDeduction(taxDeductions);
			payRoll.setNetSalary(netSalary);
			
			return payrollRepository.save(payRoll);
		}
				
		return null;
	}
	@Override
	public List<Payroll> getAllPayroll() {
		
		return payrollRepository.findAll();
	}
	@Override
	public Payroll getEmployeeById(Long id) {
		Payroll payroll= payrollRepository.findById(id).orElse(null);
		if(payroll!=null)
		{
			return payroll;
		}
		return null;
	}
	@Override
	public void deletePayrollById(Long id) {
		payrollRepository.deleteById(id);
	}

}
