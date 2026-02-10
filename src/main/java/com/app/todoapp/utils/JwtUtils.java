package com.app.todoapp.utils;

import org.springframework.security.core.userdetails.UserDetails;



import java.util.Date;
import org.springframework.stereotype.Component;

import java.security.Key;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtils {

	private static final Key SECRET_KEY = Keys
			.hmacShaKeyFor("Ashu321Ashu321Ashu321Ashu321Ashu321Ashu321Ashu321Ashu321".getBytes());

	public static String generateToken(String username) {

		return Jwts.builder().setSubject(username).setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + 86400000))
				.signWith(SECRET_KEY, SignatureAlgorithm.HS256).compact();
	}

	public static String getUserName(String token) {

		return Jwts.parserBuilder().setSigningKey(SECRET_KEY).build().parseClaimsJws(token).getBody().getSubject();
 
	}

	public static boolean validateToken(String token, UserDetails userDetails) {

		String username = getUserName(token);
		try {
			return username.equals(userDetails.getUsername()) && !isTokenExpired(token);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return false;
	}

	private static boolean isTokenExpired(String token) {
		return extractExpiration(token).before(new Date());

	}

	private static Date extractExpiration(String token) {

		return Jwts.parserBuilder().setSigningKey(SECRET_KEY).build().parseClaimsJws(token).getBody().getExpiration();

	}

}

