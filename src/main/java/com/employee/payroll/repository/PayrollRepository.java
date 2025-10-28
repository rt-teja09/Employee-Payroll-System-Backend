package com.employee.payroll.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.employee.payroll.model.Payroll;

public interface PayrollRepository extends JpaRepository<Payroll, Long>{

}
