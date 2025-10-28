package com.employee.payroll.service;

import java.util.List;

import com.employee.payroll.model.Employee;
import com.employee.payroll.model.Payroll;

public interface PayrollService {

	Payroll calculatePayroll(Long employee, double taxRate);

	List<Payroll> getAllPayroll();

	Payroll getEmployeeById(Long id);

	void deletePayrollById(Long id);

}
