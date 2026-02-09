-- 插入系统数据
INSERT INTO `sys_system` (`id`, `name`, `code`, `sort`) VALUES
(101, '采购管理系统', 'purchase', 1),
(102, '库存管理系统', 'inventory', 2),
(103, '财务管理系统', 'finance', 3);

-- 插入菜单数据 (为采购管理系统 system_id=101 配置菜单)
INSERT INTO `sys_menu` (`id`, `system_id`, `parent_id`, `title`, `type`, `route_path`, `icon_key`, `sort`) VALUES
-- 一级目录
(1, 101, 0, '供应商管理', 0, NULL, 'folder', 1),
(2, 101, 0, '采购执行', 0, NULL, 'folder', 2),
(3, 101, 0, '基础数据', 0, NULL, 'folder-open', 3),
-- “供应商管理” 的子菜单
(10, 101, 1, '供应商列表', 1, '/supplier/list', 'document', 1),
(11, 101, 1, '供应商准入', 1, '/supplier/access', 'document', 2),
-- “采购执行” 的子菜单
(20, 101, 2, '采购订单', 1, '/purchase/order', 'document', 1),
(21, 101, 2, '采购合同', 1, '/purchase/contract', 'document', 2),
-- “基础数据” 下还有一级目录
(30, 101, 3, '物料管理', 0, NULL, 'folder', 1),
-- “物料管理” 的子菜单 (三级菜单)
(301, 101, 30, '物料分类', 1, '/basic/material-category', 'document', 1),
(302, 101, 30, '物料列表', 1, '/basic/material-list', 'document', 2);

-- 插入菜单数据 (为库存管理系统 system_id=102 配置菜单)
INSERT INTO `sys_menu` (`id`, `system_id`, `parent_id`, `title`, `type`, `route_path`, `icon_key`, `sort`) VALUES
(500, 102, 0, '库存查询', 1, '/inventory/query', 'document', 1),
(501, 102, 0, '出库管理', 0, NULL, 'folder', 2),
(50101, 102, 501, '出库单', 1, '/inventory/outbound-order', 'document', 1);