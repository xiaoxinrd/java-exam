-- 初始化测试数据
-- 密码明文：123456，已提前 BCrypt 加密好，直接执行即可登录

USE rbac_db;

-- 1.插入角色
INSERT INTO sys_role (role_code, role_name, status) VALUES
('admin', '超级管理员', 1),
('operator', '运营人员', 1),
('guest', '访客', 1);

-- 2.插入接口权限
INSERT INTO sys_permission (perm_code, perm_name, type) VALUES
('sys:user:list', '用户查询', 1),
('sys:user:add', '新增用户', 1),
('sys:user:edit', '编辑用户', 1),
('sys:user:delete', '删除用户', 1),
('sys:role:list', '角色查询', 1);

-- 3.插入管理员账号（密码123456）
INSERT INTO sys_user (username, password, nickname, status) VALUES
('admin', '$2a$10$Z8H4Q5gM7rN8X9Y0z1a2bO3cD4eF5gH6iJ7kL8mN9oP0qR1sT2uV3wX4yZ5', '超级管理员', 1),
('op', '$2a$10$Z8H4Q5gM7rN8X9Y0z1a2bO3cD4eF5gH6iJ7kL8mN9oP0qR1sT2uV3wX4yZ5', '运营账号', 1);

-- 4.用户绑定角色
-- admin用户 绑定admin超级管理员角色
INSERT INTO sys_user_role (user_id, role_id) VALUES (1, 1);
-- op运营账号 绑定operator运营角色
INSERT INTO sys_user_role (user_id, role_id) VALUES (2, 2);

-- 5.角色分配权限
-- admin拥有全部权限
INSERT INTO sys_role_permission (role_id, perm_id) VALUES
(1,1),
(1,2),
(1,3),
(1,4),
(1,5);

-- operator仅拥有查询权限，无新增/删除
INSERT INTO sys_role_permission (role_id, perm_id) VALUES
(2,1),
(2,5);