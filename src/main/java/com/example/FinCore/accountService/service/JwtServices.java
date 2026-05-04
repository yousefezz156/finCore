package com.example.FinCore.accountService.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.cglib.core.internal.Function;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;

@Service
public class JwtServices {
    String privateKey = "";

    //this constructor is used to generate a secure key automatically that aligns with JWT
    public JwtServices(){
        try {
            KeyGenerator generate = KeyGenerator.getInstance("HmacSHA256");
            SecretKey sk = generate.generateKey();
            privateKey = Base64.getEncoder().encodeToString(sk.getEncoded());
        }catch (NoSuchAlgorithmException e){
            return;

        }
    }

    public String generateToken(String username) {

        HashMap<String, Object> claims = new HashMap<>();
        return Jwts
                .builder()
                .claims()
                .add(claims)// this adds/include our claim map into the JWT body
                .subject(username)// it's an identifier for the token owner
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 60 * 60 * 30))
                .and() // mean and add this which will be the signWith(getKey())
                .signWith(getKey())//It takes a secret key and signs the entire token using an algorithm (like HS256).
                .compact(); //It stitches the Header, Payload, and Signature together into a single Base64-encoded string.
    }

    private SecretKey getKey() {
        byte[] secKey = Decoders.BASE64.decode(privateKey);
        return Keys.hmacShaKeyFor(secKey);
    }

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public <T>T extractClaim(String token, Function<Claims, T> claimResolver){
        final Claims claims= extractAllClaims(token);
        return claimResolver.apply(claims);
    }

    public Claims extractAllClaims(String token){
        return Jwts.parser().verifyWith(getKey()).build().parseSignedClaims(token).getPayload();
    }

    public boolean validateToken(String token, UserDetails userDetails) {
        final String username= extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));

    }

    public boolean isTokenExpired(String token){
        return extractExpiration(token).before(new Date());
    }

    public Date extractExpiration(String token){
        return extractClaim(token, Claims::getExpiration);
    }
}
