package com.itheima.Util;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

public class JwtUtil {

    private static final String SIGN_KEY = "GuoYYYYY20040607=3UJiuhmjhg0I78u";
    private static final Long EXPIRE = 1000*60*60L*24L;

/**
 * 生成JWT（JSON Web Token）的方法
 * @param claims 包含在JWT中的声明信息，以键值对形式存储
 * @return 生成的JWT字符串
 */
    public static String generateJwt(Map<String, Object> claims){
        // 使用Jwts构建器创建JWT
        return Jwts.builder()
                // 设置JWT的声明信息
                .claims(claims)
                // 使用HMAC-SHA算法对JWT进行签名，密钥由SIGN_KEY经过UTF-8编码后生成
                .signWith(Keys.hmacShaKeyFor(SIGN_KEY.getBytes(StandardCharsets.UTF_8)))
                // 设置JWT的过期时间，当前时间加上EXPIRE毫秒
                .expiration(new Date(System.currentTimeMillis() + EXPIRE))
                // 将JWT压缩为紧凑的URL安全字符串
                .compact();
    }

/**
 * 解析JWT令牌并获取其中的声明信息(Claims)
 * @param jwtToken 加密后的JWT令牌字符串
 * @return 返回解析后的Claims对象，包含令牌中的声明信息
 */
    public static Claims parseJwt(String jwtToken){
        // 使用Jwts.parser()创建解析器
        // 设置验证密钥，使用hmacShaKeyFor方法生成密钥，并指定使用UTF-8编码
        // 构建解析器
        // 解析签名后的JWT令牌
        // 获取并返回载荷部分(Claims)
        return Jwts.parser()
                .verifyWith(Keys.hmacShaKeyFor(SIGN_KEY.getBytes(StandardCharsets.UTF_8)))
                .build()
                .parseSignedClaims(jwtToken)
                .getPayload();
    }

}
