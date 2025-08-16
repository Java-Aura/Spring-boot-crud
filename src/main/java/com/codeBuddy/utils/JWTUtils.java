package com.codeBuddy.utils;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTUtils {
	
	private static final String SECRET_KEY = "mysecretkeymysecretkeymysecretkey12"; // 32+ chars

	
	private final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
	private final long expire= 1000*60*60;
	
	public String generateToken(String userName) {
		return Jwts.builder().setSubject(userName)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis()+expire))
				.signWith(key).compact();
	}
	
	public String extractUserName(String token) {
		return Jwts.parserBuilder()
		.setSigningKey(key)
		.build()
		.parseClaimsJws(token)
		.getBody()
		.getSubject();
	}
	
	public boolean validateToken(String token) {
		
		try{
		Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
		return true;
		}
		catch (Exception e) {
			return false;
		}
	}

}
