package com.sistema.academico.seguridad;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
// Se elimina SignatureAlgorithm porque ya no se necesita
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtUtilidad {

    @Value("${jwt.secreto}")
    private String secreto;

    @Value("${jwt.expiracion}")
    private Long expiracion;

    private Key obtenerClave() {
        // Esta clave ya "sabe" que es para HS256 (basado en el tamaño del 'secreto')
        return Keys.hmacShaKeyFor(secreto.getBytes());
    }

    public String generarToken(String email, String rol) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("rol", rol);
        return crearToken(claims, email);
    }

    private String crearToken(Map<String, Object> claims, String subject) {
        Date ahora = new Date();
        Date expiracionFecha = new Date(ahora.getTime() + expiracion);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(ahora)
                .setExpiration(expiracionFecha)
                // CORRECCIÓN: Esta es la forma moderna.
                // El método signWith(Key, Algorithm) está obsoleto.
                .signWith(obtenerClave())
                .compact();
    }

    public String extraerEmail(String token) {
        return extraerClaim(token, Claims::getSubject);
    }

    public Date extraerExpiracion(String token) {
        return extraerClaim(token, Claims::getExpiration);
    }

    public <T> T extraerClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extraerTodosClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extraerTodosClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(obtenerClave())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }


    private Boolean esTokenExpirado(String token) {
        return extraerExpiracion(token).before(new Date());
    }

    public Boolean validarToken(String token, UserDetails userDetails) {
        final String email = extraerEmail(token);
        return (email.equals(userDetails.getUsername()) && !esTokenExpirado(token));
    }
}
