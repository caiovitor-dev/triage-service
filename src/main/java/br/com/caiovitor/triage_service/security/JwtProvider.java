package br.com.caiovitor.triage_service.security;

import br.com.caiovitor.triage_service.entity.User;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;

@Component
public class JwtProvider {

    @Value("${jwt.secret-key}")
    private String secretKey;

    @Value("${jwt.expiration}")
    private Long expiration;


    public String createToken(User user){

        return JWT.create()
                .withClaim("id",user.getId().toString())
                .withSubject(user.getEmail())
                .withIssuedAt(Instant.now())
                .withExpiresAt(Instant.now().plusMillis(expiration))
                .sign(getSigningKey());
    }

    private Algorithm getSigningKey(){
        byte[] secretBytes = Base64.getDecoder().decode(secretKey);
        return Algorithm.HMAC256(secretBytes);
    }


    private DecodedJWT extractClaim(String token){

        return JWT.require(getSigningKey())
                .build()
                .verify(token);
    }

    public String extractUsername(String token){
        return extractClaim(token).getSubject();
    }

    public Date extractExpiration(String token){
        return extractClaim(token).getExpiresAt();
    }

    public boolean isTokenExpired(String token){
        return extractExpiration(token).before(new Date());
    }

    public boolean isTokenValid(String token, String email){
        return extractUsername(token).equals(email) && !isTokenExpired(token);
    }

}
