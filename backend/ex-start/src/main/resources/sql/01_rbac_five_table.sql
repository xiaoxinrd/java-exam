-- 创建数据库（不存在则创建，可注释）
CREATE DATABASE IF NOT EXISTS rbac_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE rbac_db;

-- 1.系统用户表
DROP TABLE IF EXISTS sys_user;
CREATE TABLE `sys_user` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `username` varchar(50) NOT NULL COMMENT '登录账号，唯一',
  `password` varchar(100) NOT NULL COMMENT 'BCrypt加密密码',
  `nickname` varchar(50) DEFAULT NULL COMMENT '用户昵称',
  `status` tinyint NOT NULL DEFAULT 1 COMMENT '账号状态 0禁用 1正常',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY uk_username (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户表';

-- 2.角色表
DROP TABLE IF EXISTS sys_role;
CREATE TABLE `sys_role` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `role_code` varchar(50) NOT NULL COMMENT '角色编码 admin/operator/user',
  `role_name` varchar(50) NOT NULL COMMENT '角色名称',
  `status` tinyint DEFAULT 1 COMMENT '状态 0禁用 1正常',
  PRIMARY KEY (`id`),
  UNIQUE KEY uk_role_code (`role_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色表';

-- 3.用户角色中间表（多对多）
DROP TABLE IF EXISTS sys_user_role;
CREATE TABLE `sys_user_role` (
  `id` bigint AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `role_id` bigint NOT NULL COMMENT '角色ID',
  UNIQUE KEY uk_user_role (`user_id`,`role_id`),
  KEY idx_user_id (`user_id`),
  KEY idx_role_id (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户-角色关联表';

-- 4.权限表（最小操作粒度）
DROP TABLE IF EXISTS sys_permission;
CREATE TABLE `sys_permission` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `perm_code` varchar(100) NOT NULL COMMENT '权限标识 sys:user:list',
  `perm_name` varchar(50) NOT NULL COMMENT '权限名称',
  `type` tinyint NOT NULL COMMENT '1接口 2按钮 3菜单',
  PRIMARY KEY (`id`),
  UNIQUE KEY uk_perm_code (`perm_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='权限表';

-- 5.角色权限中间表（多对多）
DROP TABLE IF EXISTS sys_role_permission;
CREATE TABLE `sys_role_permission` (
  `id` bigint AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `perm_id` bigint NOT NULL COMMENT '权限ID',
  UNIQUE KEY uk_role_perm (`role_id`,`perm_id`),
  KEY idx_role_id (`role_id`),
  KEY idx_perm_id (`perm_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色-权限关联表';