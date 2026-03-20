package com.example.spring08.util;

import java.security.Key;
import java.util.Date;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

public class JwtToken {
    private static final long EXP_TIME = 3 * 60 * 1000;
    private static final String SECURT = "BradChao123qweasdzxcZXCASDQWE!@#";
    private static final Key key = Keys.hmacShaKeyFor(SECURT.getBytes());

    public static String creatToken(String subject) {
        String token = Jwts.builder()
                .setSubject(subject)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXP_TIME))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
                
        return token;
    }

    public static String parseToken(String token) {
        JwtParser parser = Jwts.parserBuilder().setSigningKey(key).build();
        String subject = parser.parseClaimsJws(token).getBody().getSubject();

        return subject;
    }

    public static Jws<Claims> parse(String token) {
        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
    }

    public static String getEmail(String token) {
        return parse(token).getBody().getSubject();
    }

    public static boolean isVaild(String token) {
        try {
            parse(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}
