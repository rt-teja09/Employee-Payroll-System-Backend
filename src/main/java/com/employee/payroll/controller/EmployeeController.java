package com.employee.payroll.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.payroll.model.Employee;
import com.employee.payroll.service.EmployeeService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/employee")
@CrossOrigin("*")
public class EmployeeController {
	
	@Autowired 
	private EmployeeService employeeService;
	
	@GetMapping
	public ResponseEntity<List<Employee>> getAllEmployees() {
		List<Employee> employee=employeeService.getAllEmployees();
		if(employee.isEmpty())
		{
			return new ResponseEntity("Sorry! Employee DB is empty!", HttpStatus.BAD_REQUEST);
			
			
		}
		else
		{
			return new ResponseEntity<List<Employee>>(employee, HttpStatus.OK);
		}
			
	}
	
	@GetMapping("/{Id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable Long Id)
	{
		Employee employee= employeeService.getEmployeeById(Id);
		if(employee!=null)
		{
			return new ResponseEntity<Employee>(employee,HttpStatus.OK);
		}
		else
		{
			return new ResponseEntity("Sorry! Employee not found!", HttpStatus.NOT_FOUND);
		}
	}
	
	@PostMapping
	public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
		
		Employee newEmployee= employeeService.addEmployee(employee);
		if(newEmployee!=null)
		{
			return new ResponseEntity<>(newEmployee,HttpStatus.CREATED);
		}
			return new ResponseEntity("Employee Creation Error",HttpStatus.BAD_REQUEST);
		
	
	}
	
	@PutMapping("/{Id}")
    public ResponseEntity<Employee> updateEmployeeById(@PathVariable Long Id, @RequestBody Employee employee) {
		
		
		Employee updateEmployee= employeeService.updateEmployeeById(Id, employee);
		if(updateEmployee!=null)
		{
			return new ResponseEntity("Employee Updated Sucessfully",HttpStatus.OK);
		}
		else
		{
			return new ResponseEntity("Employee Updated Error",HttpStatus.BAD_REQUEST);
		}

    }

	@PatchMapping("/{Id}/{Employee_Salary}")
	public ResponseEntity<Employee> updateEmployeeSalaryById(@PathVariable("Id")Long Id,
			@PathVariable("Employee_Salary")Double Employee_Salary){
		
		Employee employee=employeeService.updateEmployeeSalaryById(Id, Employee_Salary);

		if(employee!=null) {
			return new ResponseEntity<Employee>(employee, HttpStatus.OK);
		}
		return new ResponseEntity("Sorry! Employee ID:" + Id+" Not Found!",
				HttpStatus.NOT_FOUND);
	}
	
	@DeleteMapping("/{Id}")
	public ResponseEntity<List<Employee>> deleteAccount(@PathVariable("Id")Long Id){
		List<Employee> employee=employeeService.deleteEmployeeById(Id);
		
		if(employee!=null) {
			return new ResponseEntity<List<Employee>>(employee, HttpStatus.OK);
		}
		return new ResponseEntity("Sorry! Account ID:" + Id+" Not Found!",
				HttpStatus.NOT_FOUND);
	}
	

}
