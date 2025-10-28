package com.employee.payroll.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.employee.payroll.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{

}
