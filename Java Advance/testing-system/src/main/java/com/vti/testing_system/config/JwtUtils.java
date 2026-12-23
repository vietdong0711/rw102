package com.vti.testing_system.config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import java.security.Key;
import java.util.Date;

@Configuration
public class JwtUtils {

    @Value("${secret}")
    private String secret;// khóa

    @Value("${exp}")
    private Long exp;// thời gian hết hạn của token

    // tạo token mới
    public String generateToken(String username) {
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + exp))
                .signWith(Keys.hmacShaKeyFor(secret.getBytes()), SignatureAlgorithm.HS256)
                .compact();
    }

    // lấy username từ token
    public String getUsernameByToken(String token) {
        return Jwts.parser()
                .setSigningKey(Keys.hmacShaKeyFor(secret.getBytes()))
                .build()
                .parseClaimsJws(token)
                .getBody().getSubject();
    }

    // kiểm tra xem token còn hạn
    public boolean checkExp(String token) {
        Date expDate = Jwts.parser()
                .setSigningKey(Keys.hmacShaKeyFor(secret.getBytes()))
                .build()
                .parseClaimsJws(token)
                .getBody().getExpiration();

        return expDate.before(new Date());
                                                //          expDate                     new date
//                    trên gói bim2  ghi ngày hết hạn là 31/12/2026    chưa hết hạn     23/12/2026       >
//                    trên gói bim2  ghi ngày hết hạn là 31/11/2026    hết hạn          23/12/2026       <
    }
}
