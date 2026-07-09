package com.example.exam.core.auth.token;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.example.exam.core.auth.context.LoginUser;

@Component
public class TokenUtil {

       private static Map<String, LoginUser> tempTokenStore = new HashMap<>();

       private final long TOKEN_EXPIRE = 30;
       private static final String TOKEN_PREFIX = "rbac:token:";

       // private RedisTemplate<String, Object> redisTemplate;

       public static String createToken(Long userId, LoginUser loginUser) {

              String token = UUID.randomUUID().toString();
              String key = TOKEN_PREFIX + token;
              tempTokenStore.put(key, loginUser);
              return token;
       }

       public static LoginUser getLoginUserByToken(String token) {
              LoginUser loginUser = tempTokenStore.get(token);
              return loginUser;
       }
}
