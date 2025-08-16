package com.codeBuddy.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.codeBuddy.model.Employee;
import com.codeBuddy.repository.EmployeeRepository;

@Service
public class EmployeeService {
	private final EmployeeRepository empDao;
	
	public EmployeeService(EmployeeRepository empRepo) {
		this.empDao = empRepo;
	}

	public List<Employee> getEmpDetails() {
		
		List<Employee> findAll = empDao.findAll();
		return findAll;
	}

	public Employee save(Employee emp) {
		Employee save = empDao.save(emp);
		return save;
		
	}

	public Employee updateEmployee(Employee emp) {
		Employee update = empDao.save(emp);
		return update;
		
	}

	public Optional<Employee> getEmployeeById(Long id) {
		return empDao.findById(id);
		
	}

	public Optional<Employee> updatePartialEmployee(Long id, Employee emp) {
		
		Optional<Employee> findById = empDao.findById(id);
		if(findById.isPresent())
		{
			Employee employee = findById.get();
			if(emp.getFirstName()!=null) {
				employee.setFirstName(emp.getFirstName());
			}
			if(emp.getLastName()!=null) {
				employee.setLastName(emp.getLastName());
			}
			if(emp.getEmail()!=null) {
				employee.setEmail(emp.getEmail());
			}
			if(emp.getSalary()!=null) {
				employee.setSalary(emp.getSalary());
			}
			if(emp.getHireDate()!=null) {
				employee.setHireDate(emp.getHireDate());
			}
			Employee save = empDao.save(employee);
			return Optional.ofNullable(save);
		}
		else {
			return Optional.empty();
		}
		
	}
	


}
