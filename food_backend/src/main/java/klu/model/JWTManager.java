package klu.model;


import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTManager {

	private final SecretKey KEY;
	
	public JWTManager(@Value("${jwt.secret}") String secret)
	{
		KEY = Keys.hmacShaKeyFor(secret.getBytes());
	}
	
	//Generate JWT 
	public String generateToken(String email)
	{
		Map<String, String> data = new HashMap<String, String>();
		data.put("email", email);
		
		return Jwts.builder()
				.setClaims(data)
				.setIssuedAt(new Date())
				.setExpiration(new Date(new Date().getTime() + 84600000))
				.signWith(KEY)
				.compact();				
	}
	
	
	
}
