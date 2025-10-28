package com.employee.payroll.service;

import java.util.List;

import com.employee.payroll.model.Employee;

public interface EmployeeService {

	List<Employee> getAllEmployees();

	Employee getEmployeeById(Long id);

	Employee updateEmployeeById(Long id, Employee employee);

	Employee updateEmployeeSalaryById(Long id, Double employee_Salary);

	List<Employee> deleteEmployeeById(Long id);

	Employee addEmployee(Employee employee);

	

}
