package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.document.Employee;
import com.nt.repository.IEmployeeRepository;

@Service
public class EmployeeMgmtServiceImpl implements IEmployeeMgmtService {
	@Autowired
	private IEmployeeRepository empRepo;
	

	@Override
	public String saveEmployee(Employee emp) {
		//use repository
		String idVal=empRepo.save(emp).getId();
		return "Employee Document is saved with id value : "+idVal;
	}


	@Override
	public Iterable<Employee> showAllEmployees() {
		return empRepo.findAll();
	}


	@Override
	public String showEmployeeById(String id) {
		Optional<Employee> opt=empRepo.findById(id);
		if(opt.isPresent())
			return opt.get().toString();
		else
			return "Employee Not Found";
	}


	@Override
	public String updateEmployeeSalary(String id, double hikePercent) {
		Optional<Employee> opt=empRepo.findById(id);
		if(opt.isPresent()) {
			Employee emp=opt.get();
			emp.setSalary(emp.getSalary()+emp.getSalary()*hikePercent/100.0);
			empRepo.save(emp);
			return "Employee salary updated";
		}
		return "Employee is not Found";
	}


	@Override
	public String deleteEmployeesByIds(List<String> ids) {
		// Load by ids
		List<Employee> list=empRepo.findAllById(ids);
		if(list.size()!=0) {
			empRepo.deleteAllById(ids);
			return list.size()+ "no.of records are deleted";
		}
		return "Records not Found";
	}

}
