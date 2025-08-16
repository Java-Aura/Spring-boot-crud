package com.codeBuddy.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.codeBuddy.model.Employee;
import com.codeBuddy.service.EmployeeService;

@RestController
public class EmployeeController {
	

	private final EmployeeService empService;
	
	public EmployeeController(EmployeeService empService)
	{
		this.empService=empService;
	}
	
	
	
@GetMapping("/hello")
public String display() {
	return "hello";
}


@GetMapping("/get-employee-details")
public ResponseEntity<List<Employee>> getEmployeeDetails(){
	
	List<Employee> empDetails = empService.getEmpDetails();
	
	return new ResponseEntity<List<Employee>>(empDetails, HttpStatus.OK);
}

@PostMapping("/add-employee")
public ResponseEntity<Employee> addEmployee(@RequestBody Employee emp){
	
	Employee save = empService.save(emp);
	return new ResponseEntity<Employee>(save, HttpStatus.CREATED);
	
}

@PutMapping("/update-employee")
public ResponseEntity<Employee> updateEmployee(@RequestBody Employee emp)
{
	
	Employee updateEmployee = empService.updateEmployee(emp);
	return new ResponseEntity<Employee>(updateEmployee, HttpStatus.OK);
	
}

@PatchMapping("/update-partial_employee/{id}")
public ResponseEntity<Employee> updatePartialEmployee(@PathVariable Long id,@RequestBody Employee emp)
{
	
Optional<Employee> updatePartialEmployee = empService.updatePartialEmployee(id,emp);
if(updatePartialEmployee.isPresent()) {
	return new ResponseEntity<Employee>(updatePartialEmployee.get(),HttpStatus.OK);
}
else
{
	return new ResponseEntity<Employee>(emp,HttpStatus.NO_CONTENT).notFound().build();
}

	
}

	
	
	
}
