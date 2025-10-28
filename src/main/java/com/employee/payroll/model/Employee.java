package com.employee.payroll.model;

import jakarta.persistence.*;

@Entity
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long Id;
	private String employeeName;
	private String employeeDesignation;
	private String employeeDepartment;
	private String employeeLocation;
	private long employeePhoneNumber;
	private long employeeBankAccountNumber;
	private String employeeBankName;
	private String employeeIFSCCode;
	private double employeeSalary;
	public long getId() {
		return Id;
	}
	public void setId(long id) {
		Id = id;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public String getEmployeeDesignation() {
		return employeeDesignation;
	}
	public void setEmployeeDesignation(String employeeDesignation) {
		this.employeeDesignation = employeeDesignation;
	}
	public String getEmployeeDepartment() {
		return employeeDepartment;
	}
	public void setEmployeeDepartment(String employeeDepartment) {
		this.employeeDepartment = employeeDepartment;
	}
	public String getEmployeeLocation() {
		return employeeLocation;
	}
	public void setEmployeeLocation(String employeeLocation) {
		this.employeeLocation = employeeLocation;
	}
	public long getEmployeePhoneNumber() {
		return employeePhoneNumber;
	}
	public void setEmployeePhoneNumber(long employeePhoneNumber) {
		this.employeePhoneNumber = employeePhoneNumber;
	}
	public long getEmployeeBankAccountNumber() {
		return employeeBankAccountNumber;
	}
	public void setEmployeeBankAccountNumber(long employeeBankAccountNumber) {
		this.employeeBankAccountNumber = employeeBankAccountNumber;
	}
	public String getEmployeeBankName() {
		return employeeBankName;
	}
	public void setEmployeeBankName(String employeeBankName) {
		this.employeeBankName = employeeBankName;
	}
	public String getEmployeeIFSCCode() {
		return employeeIFSCCode;
	}
	public void setEmployeeIFSCCode(String employeeIFSCCode) {
		this.employeeIFSCCode = employeeIFSCCode;
	}
	public double getEmployeeSalary() {
		return employeeSalary;
	}
	public void setEmployeeSalary(double employeeSalary) {
		this.employeeSalary = employeeSalary;
	}
	@Override
	public String toString() {
		return "Employee [Id=" + Id + ", employeeName=" + employeeName + ", employeeDesignation=" + employeeDesignation
				+ ", employeeDepartment=" + employeeDepartment + ", employeeLocation=" + employeeLocation
				+ ", employeePhoneNumber=" + employeePhoneNumber + ", employeeBankAccountNumber="
				+ employeeBankAccountNumber + ", employeeBankName=" + employeeBankName + ", employeeIFSCCode="
				+ employeeIFSCCode + ", employeeSalary=" + employeeSalary + "]";
	}
	public Employee(long id, String employeeName, String employeeDesignation, String employeeDepartment,
			String employeeLocation, long employeePhoneNumber, long employeeBankAccountNumber, String employeeBankName,
			String employeeIFSCCode, double employeeSalary) {
		super();
		Id = id;
		this.employeeName = employeeName;
		this.employeeDesignation = employeeDesignation;
		this.employeeDepartment = employeeDepartment;
		this.employeeLocation = employeeLocation;
		this.employeePhoneNumber = employeePhoneNumber;
		this.employeeBankAccountNumber = employeeBankAccountNumber;
		this.employeeBankName = employeeBankName;
		this.employeeIFSCCode = employeeIFSCCode;
		this.employeeSalary = employeeSalary;
	}
	public Employee() {
		super();
	}
	
	
	
	
}
