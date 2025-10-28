package com.employee.payroll.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Payroll {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@OneToOne
	@JoinColumn(name="employee_id")
	private Employee employee;
	private double baseSalary;
	private double taxDeduction;
	private double netSalary;
	
	
	
	public Payroll(long id, Employee employee, double baseSalary, double taxDeduction, double netSalary) {
		super();
		this.id = id;
		this.employee = employee;
		this.baseSalary = baseSalary;
		this.taxDeduction = taxDeduction;
		this.netSalary = netSalary;
	}
	
	
	public Payroll() {
		super();
	}


	public long getId() {
		return id;
	}


	public void setId(long id) {
		this.id = id;
	}


	public Employee getEmployee() {
		return employee;
	}


	public void setEmployee(Employee employee) {
		this.employee = employee;
	}


	public double getBaseSalary() {
		return baseSalary;
	}


	public void setBaseSalary(double baseSalary) {
		this.baseSalary = baseSalary;
	}


	public double getTaxDeduction() {
		return taxDeduction;
	}


	public void setTaxDeduction(double taxDeduction) {
		this.taxDeduction = taxDeduction;
	}


	public double getNetSalary() {
		return netSalary;
	}


	public void setNetSalary(double netSalary) {
		this.netSalary = netSalary;
	}


	@Override
	public String toString() {
		return "Payroll [id=" + id + ", employee=" + employee + ", baseSalary=" + baseSalary + ", taxDeduction="
				+ taxDeduction + ", netSalary=" + netSalary + "]";
	}
	
	
	

}
