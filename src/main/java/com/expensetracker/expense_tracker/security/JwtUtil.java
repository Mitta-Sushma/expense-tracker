package com.expensetracker.expense_tracker.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import java.util.function.Function;

@Component
public class JwtUtil {
    private static final String SECRET_KEY="mysecretkeymysecretkeymysecretkey123";

    public String generateToken(String username){
        return Jwts.builder().subject(username).issuedAt(new Date()).
                expiration(new Date(System.currentTimeMillis()+1000*60*60)).
                signWith(getSignInKey(), SignatureAlgorithm.HS256).compact();
    }

    private SecretKey getSignInKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSignInKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }
    private Date extractExpiration(String token){
        return extractAllClaims(token).getExpiration();
    }
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    public boolean isTokenValid(String token, UserDetails userDetails) {
        return extractUsername(token).equals(userDetails.getUsername()) && !isTokenExpired(token);
    }





    public <T> T extractClaim(String jwt, Function<Claims, T> resolver){
        final Claims claims=extractAllClaims(jwt);
        return resolver.apply(claims);
    }





}
