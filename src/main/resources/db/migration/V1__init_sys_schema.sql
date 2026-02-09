-- ----------------------------
-- 表结构: 系统配置表 (sys_system)
-- ----------------------------
CREATE TABLE `sys_system` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '系统唯一ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '系统名称',
  `code` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '系统编码',
  `sort` int DEFAULT '0' COMMENT '底部按钮的显示顺序',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB COMMENT='系统配置表';

-- ----------------------------
-- 表结构: 菜单配置表 (sys_menu)
-- ----------------------------
CREATE TABLE `sys_menu` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
  `system_id` bigint NOT NULL COMMENT '归属的系统ID',
  `parent_id` bigint DEFAULT '0' COMMENT '父菜单ID (0代表根节点)',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '菜单显示名称',
  `type` tinyint NOT NULL COMMENT '0=目录, 1=菜单',
  `route_path` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '前端路由路径',
  `icon_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '图标标识符',
  `sort` int DEFAULT '0' COMMENT '同级菜单排序权重',
  `is_hidden` tinyint(1) DEFAULT '0' COMMENT '是否隐藏 (0=显示, 1=隐藏)',
  PRIMARY KEY (`id`),
  KEY `idx_system_id` (`system_id`) USING BTREE COMMENT '系统ID索引，方便查询'
) ENGINE=InnoDB COMMENT='菜单配置表';

-- ==========================================
-- 待办事项表 (t_todo)
-- 创建时间: 2026-02-04
-- ==========================================
CREATE TABLE `t_todo`(
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `title` VARCHAR(100) NOT NULL COMMENT '待办标题',
    `is_completed` BOOLEAN DEFAULT 0 COMMENT '是否完成(0-未完成, 1-已完成)',
    `priority` INT DEFAULT 1 COMMENT '优先级',
    `status` INT DEFAULT 0 COMMENT '状态：0-正常，1-已删除',
    `deadline` DATETIME DEFAULT NULL COMMENT '截止时间',
    `reminder_time` DATETIME DEFAULT NULL COMMENT '提醒时间',
    `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
    `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
    `create_by` BIGINT DEFAULT NULL COMMENT '创建人ID',
    `update_by` BIGINT DEFAULT NULL COMMENT '修改人ID',

    PRIMARY KEY (`id`),
    INDEX `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='待办事项表';