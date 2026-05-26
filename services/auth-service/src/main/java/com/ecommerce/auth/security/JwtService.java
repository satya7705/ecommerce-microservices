package com.ecommerce.auth.security;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.util.*;
import java.util.function.Function;
@Service
public class JwtService {
    @Value("${jwt.secret}") private String secretKey;
    @Value("${jwt.expiration}") private long jwtExpiration;
    @Value("${jwt.refresh-expiration}") private long refreshExpiration;
    public String extractUsername(String token){ return extractClaim(token, Claims::getSubject); }
    public <T> T extractClaim(String token, Function<Claims,T> resolver){ return resolver.apply(extractAllClaims(token)); }
    public String generateToken(UserDetails u){ return buildToken(new HashMap<>(),u,jwtExpiration); }
    public String generateRefreshToken(UserDetails u){ return buildToken(new HashMap<>(),u,refreshExpiration); }
    private String buildToken(Map<String,Object> claims, UserDetails u, long exp){
        return Jwts.builder().claims(claims).subject(u.getUsername())
            .issuedAt(new Date()).expiration(new Date(System.currentTimeMillis()+exp))
            .signWith(getSignInKey()).compact();
    }
    public boolean isTokenValid(String token, UserDetails u){ return extractUsername(token).equals(u.getUsername()) && !isExpired(token); }
    private boolean isExpired(String t){ return extractClaim(t,Claims::getExpiration).before(new Date()); }
    private Claims extractAllClaims(String t){ return Jwts.parser().verifyWith(getSignInKey()).build().parseSignedClaims(t).getPayload(); }
    private SecretKey getSignInKey(){ return Keys.hmacShaKeyFor(Decoders.BASE64.decode(secretKey)); }
    public long getExpirationTime(){ return jwtExpiration; }
}
