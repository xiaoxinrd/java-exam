package com.example.exam.core.auth.context;

import java.util.HashSet;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginUser {
    private Long userId;
    private String username;
    private String nickname;

    // 用户拥有的角色编码集合
    private Set<String> roleCodes = new HashSet<>();

    // 角色拥有的权限标识合集
    private Set<String> permCodes = new HashSet<>();
}
