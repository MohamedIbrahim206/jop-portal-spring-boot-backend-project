package com.example.demo.security.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.example.demo.entity.JobPortalUser;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;


@Component
public class JwtUtil {

	private static final int MIN_SECRET_LENGTH = 32; // HS256 needs a key of at least 256 bits

	private final SecretKey secretKey;

	public JwtUtil(@Value("${jwt.secret}") String secret) {
		if (secret == null || secret.getBytes(StandardCharsets.UTF_8).length < MIN_SECRET_LENGTH) {
			throw new IllegalStateException(
					"JWT_SECRET must be set and be at least " + MIN_SECRET_LENGTH + " characters long");
		}
		this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
	}

	public SecretKey getSecretKey() {
		return secretKey;
	}

    public String generateJwtToken(Authentication authentication){
        var fetchedUser = (JobPortalUser) authentication.getPrincipal();
        return Jwts.builder().issuer("Job Portal").subject("JWT Token")
                .claim("name", fetchedUser.getName())
                .claim("email", fetchedUser.getEmail())
                .claim("mobileNumber", fetchedUser.getMobileNumber())
                .claim("roles", authentication.getAuthorities().stream().map(
                        GrantedAuthority::getAuthority).collect(Collectors.joining(",")))
                .issuedAt(new java.util.Date())
                .expiration(new java.util.Date((new java.util.Date()).getTime() + 24 * 60 * 60 * 1000))
                .signWith(secretKey).compact();
    }
}
