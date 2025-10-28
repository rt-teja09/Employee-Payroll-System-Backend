package com.employee.payroll.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.payroll.model.Employee;
import com.employee.payroll.repository.EmployeeRepository;

@Service
public class EmployeeServiceImp implements EmployeeService{
	
	@Autowired
	EmployeeRepository employeeRepository;
	

	@Override
	public List<Employee> getAllEmployees() {
		
		return employeeRepository.findAll();
	}

	@Override
	public Employee getEmployeeById(Long id) {
		
		return employeeRepository.findById(id).orElse(null);
	}

	@Override
	public Employee updateEmployeeById(Long id, Employee employee) {
		
		Employee existing= employeeRepository.findById(id).orElse(null);
		if(existing!=null)
		{
			existing.setEmployeeName(employee.getEmployeeName());
			existing.setEmployeeDesignation(employee.getEmployeeDesignation());
			existing.setEmployeeDepartment(employee.getEmployeeDepartment());
			existing.setEmployeeLocation(employee.getEmployeeLocation());
			existing.setEmployeePhoneNumber(employee.getEmployeePhoneNumber());
			existing.setEmployeeBankAccountNumber(employee.getEmployeeBankAccountNumber());
			existing.setEmployeeBankName(employee.getEmployeeBankName());
			existing.setEmployeeIFSCCode(employee.getEmployeeIFSCCode());
			existing.setEmployeeSalary(employee.getEmployeeSalary());
			
			
			return employeeRepository.save(existing);
			
		}
		
		return null;
	}

	@Override
	public Employee updateEmployeeSalaryById(Long id, Double employee_Salary) {
		Employee employee= employeeRepository.findById(id).orElse(null);
		if(employee!=null)
		{
			employee.setEmployeeSalary(employee_Salary);
			return employee;
		}
		return null;
	}

	@Override
	public List<Employee> deleteEmployeeById(Long id) {
		employeeRepository.deleteById(id);
		return getAllEmployees();
	}

	@Override
	public Employee addEmployee(Employee employee) {
		
		System.out.println("Received Employee Data: " + employee);
		return employeeRepository.save(employee);
	}

}
