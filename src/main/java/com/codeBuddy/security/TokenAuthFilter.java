package com.codeBuddy.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.codeBuddy.utils.JWTUtils;

import io.jsonwebtoken.lang.Collections;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class TokenAuthFilter extends OncePerRequestFilter{
	
	private final JWTUtils utils;
	
	public TokenAuthFilter(JWTUtils jutils)
	{
		this.utils = jutils;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		
		String header = request.getHeader("Authorization");
		if(header ==null || header.startsWith("Bearer")) {
			filterChain.doFilter(request, response);
			return;
		}
		String token = header.substring(7);
		String userName = utils.extractUserName(token);
		if(userName !=null && SecurityContextHolder.getContext().getAuthentication()== null) {
			UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(new User(userName, "", java.util.Collections.emptyList()),null, java.util.Collections.emptyList());
			auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
			SecurityContextHolder.getContext().setAuthentication(auth);
		}
		filterChain.doFilter(request, response);
		
	}

}
