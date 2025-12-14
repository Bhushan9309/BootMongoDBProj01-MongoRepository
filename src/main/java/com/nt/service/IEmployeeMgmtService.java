package com.nt.service;

import java.util.List;

import com.nt.document.Employee;

public interface IEmployeeMgmtService {
	public String saveEmployee(Employee emp);
	public Iterable<Employee> showAllEmployees();
	public String showEmployeeById(String id);
	public String updateEmployeeSalary(String id,double hikePercent);
	public String deleteEmployeesByIds(List<String> ids);

}
