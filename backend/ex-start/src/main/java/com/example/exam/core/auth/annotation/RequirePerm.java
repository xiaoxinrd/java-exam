package com.example.exam.core.auth.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 
 * RequirePerm
 * 
 * @Documented的作用
 * 核心作用
 * 如果自定义注解加上 @Documented；
 * 当使用 Javadoc 文档生成工具（javadoc）生成 API 文档的时候，这个注解会被写到文档里面。
 * 如果不加 @Documented：javadoc 会忽略这个注解，文档看不到该注解。
 */
@Target({ElementType.METHOD,ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RequirePerm {
    
}
