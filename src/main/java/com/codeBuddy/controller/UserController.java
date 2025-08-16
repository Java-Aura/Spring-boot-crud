package com.codeBuddy.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codeBuddy.model.User;
import com.codeBuddy.service.CustomUserDetailsService;
import com.codeBuddy.service.EmployeeService;

@RestController
@RequestMapping("/auth")
public class UserController {
	
	private final EmployeeService employeeService;
	
	
	
	public UserController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}



	@PostMapping("/create")
	public String createUser(@RequestBody User user)
	{
		
		employeeService.createUser(user);
		return "Created";
	}

}
