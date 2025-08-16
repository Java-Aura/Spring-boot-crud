package com.codeBuddy.controller;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codeBuddy.dto.AuthRequest;
import com.codeBuddy.dto.Authresponse;
import com.codeBuddy.utils.JWTUtils;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	private final AuthenticationManager authenticationManager;
	private final JWTUtils utils;
	
	
	public AuthController(AuthenticationManager auth, JWTUtils utils) {
		this.authenticationManager = auth;
		this.utils = utils;
	}
	
	@PostMapping("/login")
	public Authresponse login(@RequestBody AuthRequest request) {
		Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUserName(), request.getPassword()));
		if(authentication.isAuthenticated()) {
			String token = utils.generateToken(request.getUserName());
			return new Authresponse(token);
		}
		else {
			throw new RuntimeException("invalid token");
		}
	}

}
