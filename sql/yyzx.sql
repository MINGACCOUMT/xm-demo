-- ============================================================
-- 东软颐养中心 (yyzx) 数据库脚本
-- MySQL 8.x   编码 utf8mb4
-- 包含：18 张业务表 DDL + 种子数据（角色/菜单/管理员/示例业务数据）
-- ============================================================

DROP DATABASE IF EXISTS `yyzx`;
CREATE DATABASE `yyzx` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `yyzx`;

-- ------------------------------------------------------------
-- 公共字段约定（除 menu 外，各表均含）：
--   id INT PK AUTO_INCREMENT
--   create_time / create_by / update_time / update_by
--   is_deleted INT DEFAULT 0  （0:显示 1:隐藏/删除，逻辑删除）
-- ------------------------------------------------------------

-- ---------------------------- 1. 用户表 ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
  `id`           INT          NOT NULL AUTO_INCREMENT COMMENT '主键',
  `create_time`  DATETIME     DEFAULT NULL COMMENT '创建时间',
  `create_by`    INT          DEFAULT NULL COMMENT '创建者',
  `update_time`  DATETIME     DEFAULT NULL COMMENT '更新时间',
  `update_by`    INT          DEFAULT NULL COMMENT '更新者',
  `is_deleted`   INT          NOT NULL DEFAULT 0  COMMENT '逻辑删除(0:显示 1:隐藏)',
  `nickname`     VARCHAR(20)  NOT NULL COMMENT '真实姓名',
  `username`     VARCHAR(20)  NOT NULL COMMENT '系统账号',
  `password`     VARCHAR(64)  NOT NULL COMMENT '密码',
  `sex`          INT          DEFAULT 0  COMMENT '性别(0:女 1:男)',
  `email`        VARCHAR(254) DEFAULT NULL COMMENT '邮箱',
  `phone_number` VARCHAR(20)  DEFAULT NULL COMMENT '电话号码',
  `role_id`      INT          DEFAULT NULL COMMENT '角色编号(1:管理员 2:健康管家)',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ---------------------------- 2. 角色表 ----------------------------
DROP TABLE IF EXISTS `role`;
CREATE TABLE `role` (
  `id`           INT          NOT NULL AUTO_INCREMENT,
  `create_time`  DATETIME     DEFAULT NULL,
  `create_by`    INT          DEFAULT NULL,
  `update_time`  DATETIME     DEFAULT NULL,
  `update_by`    INT          DEFAULT NULL,
  `is_deleted`   INT          NOT NULL DEFAULT 0,
  `role_name`    VARCHAR(50)  NOT NULL COMMENT '角色名称',
  `role_desc`    VARCHAR(100) DEFAULT NULL COMMENT '角色描述',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色表';

-- ---------------------------- 3. 菜单表（驱动侧边栏） ----------------------------
DROP TABLE IF EXISTS `menu`;
CREATE TABLE `menu` (
  `id`           INT          NOT NULL AUTO_INCREMENT,
  `parent_id`    INT          NOT NULL DEFAULT 0 COMMENT '父菜单id(0为顶级)',
  `title`        VARCHAR(50)  NOT NULL COMMENT '菜单名称',
  `path`         VARCHAR(100) DEFAULT NULL COMMENT '访问路径(叶子菜单)',
  `icon`         VARCHAR(50)  DEFAULT NULL COMMENT '图标',
  `sort_order`   INT          DEFAULT 0  COMMENT '排序',
  `is_deleted`   INT          NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜单表';

-- ---------------------------- 4. 角色菜单对应表 ----------------------------
DROP TABLE IF EXISTS `rolemenu`;
CREATE TABLE `rolemenu` (
  `id`           INT NOT NULL AUTO_INCREMENT,
  `role_id`      INT NOT NULL COMMENT '角色id',
  `menu_id`      INT NOT NULL COMMENT '菜单id',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_role_menu` (`role_id`, `menu_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色菜单对应表';

-- ---------------------------- 5. 房间表 ----------------------------
DROP TABLE IF EXISTS `room`;
CREATE TABLE `room` (
  `id`           INT          NOT NULL AUTO_INCREMENT,
  `create_time`  DATETIME     DEFAULT NULL,
  `create_by`    INT          DEFAULT NULL,
  `update_time`  DATETIME     DEFAULT NULL,
  `update_by`    INT          DEFAULT NULL,
  `is_deleted`   INT          NOT NULL DEFAULT 0,
  `room_no`      VARCHAR(20)  NOT NULL COMMENT '房间号',
  `building_no`  VARCHAR(20)  DEFAULT NULL COMMENT '所属楼房',
  `floor_no`     VARCHAR(20)  DEFAULT NULL COMMENT '楼层',
  `room_type`    VARCHAR(20)  DEFAULT NULL COMMENT '房间类型',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='房间表';

-- ---------------------------- 6. 床位表 ----------------------------
DROP TABLE IF EXISTS `bed`;
CREATE TABLE `bed` (
  `id`           INT          NOT NULL AUTO_INCREMENT,
  `create_time`  DATETIME     DEFAULT NULL,
  `create_by`    INT          DEFAULT NULL,
  `update_time`  DATETIME     DEFAULT NULL,
  `update_by`    INT          DEFAULT NULL,
  `is_deleted`   INT          NOT NULL DEFAULT 0,
  `bed_no`       VARCHAR(20)  NOT NULL COMMENT '床位号',
  `room_id`      INT          DEFAULT NULL COMMENT '所属房间id',
  `bed_status`   INT          DEFAULT 0  COMMENT '床位状态(0:空闲 1:占用)',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='床位表';

-- ---------------------------- 7. 床位详情表 ----------------------------
DROP TABLE IF EXISTS `beddetails`;
CREATE TABLE `beddetails` (
  `id`           INT          NOT NULL AUTO_INCREMENT,
  `create_time`  DATETIME     DEFAULT NULL,
  `create_by`    INT          DEFAULT NULL,
  `update_time`  DATETIME     DEFAULT NULL,
  `update_by`    INT          DEFAULT NULL,
  `is_deleted`   INT          NOT NULL DEFAULT 0,
  `bed_id`       INT          DEFAULT NULL COMMENT '床位id',
  `customer_id`  INT          DEFAULT NULL COMMENT '客户id',
  `start_time`   DATETIME     DEFAULT NULL COMMENT '使用开始时间',
  `end_time`     DATETIME     DEFAULT NULL COMMENT '使用结束时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='床位详细信息表';

-- ---------------------------- 8. 客户表 ----------------------------
DROP TABLE IF EXISTS `customer`;
CREATE TABLE `customer` (
  `id`                INT          NOT NULL AUTO_INCREMENT,
  `create_time`       DATETIME     DEFAULT NULL,
  `create_by`         INT          DEFAULT NULL,
  `update_time`       DATETIME     DEFAULT NULL,
  `update_by`         INT          DEFAULT NULL,
  `is_deleted`        INT          NOT NULL DEFAULT 0,
  `customer_name`     VARCHAR(50)  NOT NULL COMMENT '客户姓名',
  `customer_sex`      INT          DEFAULT 0  COMMENT '性别(0:男 1:女)',
  `customer_age`      INT          DEFAULT NULL COMMENT '年龄',
  `birthday`          VARCHAR(20)  DEFAULT NULL COMMENT '出生日期',
  `idcard`            VARCHAR(20)  DEFAULT NULL COMMENT '身份证号',
  `blood_type`        VARCHAR(10)  DEFAULT NULL COMMENT '血型',
  `height`            VARCHAR(10)  DEFAULT NULL COMMENT '身高',
  `bed_id`            INT          DEFAULT NULL COMMENT '床号',
  `level_id`          INT          DEFAULT NULL COMMENT '护理等级',
  `room_no`           VARCHAR(20)  DEFAULT NULL COMMENT '房间号',
  `building_no`       VARCHAR(20)  DEFAULT NULL COMMENT '所属楼房',
  `checkin_date`      VARCHAR(20)  DEFAULT NULL COMMENT '入住时间',
  `expiration_date`   VARCHAR(20)  DEFAULT NULL COMMENT '合同到期时间',
  `contact_tel`       VARCHAR(20)  DEFAULT NULL COMMENT '联系电话',
  `family_member`     VARCHAR(50)  DEFAULT NULL COMMENT '家属',
  `attention`         VARCHAR(255) DEFAULT NULL COMMENT '注意事项',
  `psychosomatic_state` VARCHAR(255) DEFAULT NULL COMMENT '身心状况',
  `filepath`          VARCHAR(255) DEFAULT NULL COMMENT '头像路径',
  `man_type`          INT          DEFAULT NULL COMMENT '老人类型(1:自理 2:护理 3:无管家)',
  `user_id`           INT          DEFAULT NULL COMMENT '关联健康管家id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='客户表';

-- ---------------------------- 9. 护理内容（项目）表 ----------------------------
DROP TABLE IF EXISTS `nursecontent`;
CREATE TABLE `nursecontent` (
  `id`            INT          NOT NULL AUTO_INCREMENT,
  `create_time`   DATETIME     DEFAULT NULL,
  `create_by`     INT          DEFAULT NULL,
  `update_time`   DATETIME     DEFAULT NULL,
  `update_by`     INT          DEFAULT NULL,
  `is_deleted`    INT          NOT NULL DEFAULT 0,
  `nurse_content` VARCHAR(50)  NOT NULL COMMENT '护理项目名称',
  `nurse_price`   DECIMAL(10,2) DEFAULT NULL COMMENT '护理价格',
  `nurse_remark`  VARCHAR(255) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='护理内容表';

-- ---------------------------- 10. 护理等级表 ----------------------------
DROP TABLE IF EXISTS `nurselevel`;
CREATE TABLE `nurselevel` (
  `id`            INT          NOT NULL AUTO_INCREMENT,
  `create_time`   DATETIME     DEFAULT NULL,
  `create_by`     INT          DEFAULT NULL,
  `update_time`   DATETIME     DEFAULT NULL,
  `update_by`     INT          DEFAULT NULL,
  `is_deleted`    INT          NOT NULL DEFAULT 0,
  `level_name`    VARCHAR(50)  NOT NULL COMMENT '护理等级名称',
  `level_desc`    VARCHAR(255) DEFAULT NULL COMMENT '等级说明',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='护理等级表';

-- ---------------------------- 11. 护理等级项目对应表 ----------------------------
DROP TABLE IF EXISTS `nurselevelitem`;
CREATE TABLE `nurselevelitem` (
  `id`            INT NOT NULL AUTO_INCREMENT,
  `level_id`      INT NOT NULL COMMENT '护理等级id',
  `nurse_content_id` INT NOT NULL COMMENT '护理项目id',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_level_item` (`level_id`, `nurse_content_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='护理等级项目对应表';

-- ---------------------------- 12. 护理记录表 ----------------------------
DROP TABLE IF EXISTS `nurserecord`;
CREATE TABLE `nurserecord` (
  `id`            INT          NOT NULL AUTO_INCREMENT,
  `create_time`   DATETIME     DEFAULT NULL,
  `create_by`     INT          DEFAULT NULL,
  `update_time`   DATETIME     DEFAULT NULL,
  `update_by`     INT          DEFAULT NULL,
  `is_deleted`    INT          NOT NULL DEFAULT 0,
  `customer_id`   INT          DEFAULT NULL COMMENT '客户id',
  `nurse_content_id` INT       DEFAULT NULL COMMENT '护理项目id',
  `user_id`       INT          DEFAULT NULL COMMENT '执行人(健康管家)id',
  `nurse_time`    DATETIME     DEFAULT NULL COMMENT '护理时间',
  `nurse_remark`  VARCHAR(255) DEFAULT NULL COMMENT '护理记录备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='护理记录表';

-- ---------------------------- 13. 顾客护理条目表（购买的服务） ----------------------------
DROP TABLE IF EXISTS `customernurseitem`;
CREATE TABLE `customernurseitem` (
  `id`               INT          NOT NULL AUTO_INCREMENT,
  `create_time`      DATETIME     DEFAULT NULL,
  `create_by`        INT          DEFAULT NULL,
  `update_time`      DATETIME     DEFAULT NULL,
  `update_by`        INT          DEFAULT NULL,
  `is_deleted`       INT          NOT NULL DEFAULT 0,
  `customer_id`      INT          NOT NULL COMMENT '客户id',
  `nurse_content_id` INT          DEFAULT NULL COMMENT '护理项目id',
  `level_id`         INT          DEFAULT NULL COMMENT '护理等级id',
  `buy_time`         DATETIME     DEFAULT NULL COMMENT '购买时间',
  `expire_time`      DATETIME     DEFAULT NULL COMMENT '到期时间',
  `price`            DECIMAL(10,2) DEFAULT NULL COMMENT '购买价格',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='顾客护理条目表';

-- ---------------------------- 14. 外出登记表 ----------------------------
DROP TABLE IF EXISTS `outward`;
CREATE TABLE `outward` (
  `id`            INT          NOT NULL AUTO_INCREMENT,
  `create_time`   DATETIME     DEFAULT NULL,
  `create_by`     INT          DEFAULT NULL,
  `update_time`   DATETIME     DEFAULT NULL,
  `update_by`     INT          DEFAULT NULL,
  `is_deleted`    INT          NOT NULL DEFAULT 0,
  `customer_id`   INT          NOT NULL COMMENT '客户id',
  `outward_time`  DATETIME     DEFAULT NULL COMMENT '外出时间',
  `expect_return` DATETIME     DEFAULT NULL COMMENT '预计返回时间',
  `real_return`   DATETIME     DEFAULT NULL COMMENT '实际返回时间',
  `reason`        VARCHAR(255) DEFAULT NULL COMMENT '外出事由',
  `audit_status`  INT          DEFAULT 0  COMMENT '审批状态(0:待审 1:通过 2:驳回 3:撤回)',
  `audit_remark`  VARCHAR(255) DEFAULT NULL COMMENT '审批备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='外出登记表';

-- ---------------------------- 15. 退住登记表 ----------------------------
DROP TABLE IF EXISTS `backdown`;
CREATE TABLE `backdown` (
  `id`            INT          NOT NULL AUTO_INCREMENT,
  `create_time`   DATETIME     DEFAULT NULL,
  `create_by`     INT          DEFAULT NULL,
  `update_time`   DATETIME     DEFAULT NULL,
  `update_by`     INT          DEFAULT NULL,
  `is_deleted`    INT          NOT NULL DEFAULT 0,
  `customer_id`   INT          NOT NULL COMMENT '客户id',
  `backdown_time` DATETIME     DEFAULT NULL COMMENT '退住时间',
  `reason`        VARCHAR(255) DEFAULT NULL COMMENT '退住原因',
  `audit_status`  INT          DEFAULT 0  COMMENT '审批状态(0:待审 1:通过 2:驳回 3:撤回)',
  `audit_remark`  VARCHAR(255) DEFAULT NULL COMMENT '审批备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='退住登记表';

-- ---------------------------- 16. 食品表 ----------------------------
DROP TABLE IF EXISTS `food`;
CREATE TABLE `food` (
  `id`            INT          NOT NULL AUTO_INCREMENT,
  `create_time`   DATETIME     DEFAULT NULL,
  `create_by`     INT          DEFAULT NULL,
  `update_time`   DATETIME     DEFAULT NULL,
  `update_by`     INT          DEFAULT NULL,
  `is_deleted`    INT          NOT NULL DEFAULT 0,
  `food_name`     VARCHAR(50)  NOT NULL COMMENT '食品名称',
  `food_type`     VARCHAR(20)  DEFAULT NULL COMMENT '食品类型(早餐/午餐/晚餐)',
  `food_price`    DECIMAL(10,2) DEFAULT NULL COMMENT '价格',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='食品表';

-- ---------------------------- 17. 客户喜好表 ----------------------------
DROP TABLE IF EXISTS `customerpreference`;
CREATE TABLE `customerpreference` (
  `id`            INT          NOT NULL AUTO_INCREMENT,
  `create_time`   DATETIME     DEFAULT NULL,
  `create_by`     INT          DEFAULT NULL,
  `update_time`   DATETIME     DEFAULT NULL,
  `update_by`     INT          DEFAULT NULL,
  `is_deleted`    INT          NOT NULL DEFAULT 0,
  `customer_id`   INT          NOT NULL COMMENT '客户id',
  `food_id`       INT          DEFAULT NULL COMMENT '食品id',
  `preference_type` VARCHAR(20) DEFAULT NULL COMMENT '喜好类型(喜欢/忌口)',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='客户喜好表';

-- ---------------------------- 18. 膳食日历表 ----------------------------
DROP TABLE IF EXISTS `meal`;
CREATE TABLE `meal` (
  `id`            INT          NOT NULL AUTO_INCREMENT,
  `create_time`   DATETIME     DEFAULT NULL,
  `create_by`     INT          DEFAULT NULL,
  `update_time`   DATETIME     DEFAULT NULL,
  `update_by`     INT          DEFAULT NULL,
  `is_deleted`    INT          NOT NULL DEFAULT 0,
  `customer_id`   INT          NOT NULL COMMENT '客户id',
  `food_id`       INT          DEFAULT NULL COMMENT '食品id',
  `meal_date`     VARCHAR(20)  DEFAULT NULL COMMENT '用餐日期',
  `meal_type`     VARCHAR(20)  DEFAULT NULL COMMENT '餐次(早餐/午餐/晚餐)',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='膳食日历表';


-- ============================================================
-- 种子数据
-- ============================================================

-- 角色
INSERT INTO `role`(`id`, `role_name`, `role_desc`) VALUES
(1, '管理员',   '系统管理员，拥有全部权限'),
(2, '健康管家', '护工，负责客户日常护理与服务关注');

-- 菜单（顶级 parent_id=0，叶子带 path）
INSERT INTO `menu`(`id`, `parent_id`, `title`, `path`, `icon`, `sort_order`) VALUES
(1,  0, '床位管理',   NULL,                'fa fa-bed',     1),
(11, 1, '床位示意图', '/bed/bedMap',       'fa fa-th-large',1),
(12, 1, '床位管理',   '/bed/bedManage',    'fa fa-list',    2),
(13, 1, '床位调换',   '/bed/exchange',     'fa fa-exchange',3),
(2,  0, '护理管理',   NULL,                'fa fa-heart',   2),
(21, 2, '护理项目',   '/nurse/nurseItem',  'fa fa-tags',    1),
(22, 2, '护理级别',   '/nurse/nurseLevel', 'fa fa-tasks',   2),
(23, 2, '护理记录',   '/nurse/nurseRecord','fa fa-book',    3),
(3,  0, '健康管家',   NULL,                'fa fa-user-md', 3),
(31, 3, '日常护理',   '/health/dailyNurse',     'fa fa-pencil',   1),
(32, 3, '服务关注',   '/health/serviceCare',    'fa fa-star',     2),
(33, 3, '服务对象设置','/health/serviceCustomerSetting','fa fa-cogs',3),
(4,  0, '客户管理',   NULL,                'fa fa-users',   4),
(41, 4, '入住登记',   '/customer/checkin',  'fa fa-sign-in',  1),
(42, 4, '退住登记',   '/customer/checkout', 'fa fa-sign-out', 2),
(43, 4, '外出登记',   '/customer/outRecords','fa fa-car',     3),
(44, 4, '膳食日历',   '/customer/meal',     'fa fa-cutlery',  4),
(45, 4, '饮食喜好',   '/customer/preference','fa fa-heart',   5),
(5,  0, '用户管理',   NULL,                'fa fa-cog',     5),
(51, 5, '用户列表',   '/user/list',         'fa fa-list-alt', 1),
(52, 5, '菜单管理',   '/menu/list',         'fa fa-sitemap',  2);

-- 角色-菜单：管理员拥有全部菜单
INSERT INTO `rolemenu`(`role_id`, `menu_id`) VALUES
(1,1),(1,11),(1,12),(1,13),
(1,2),(1,21),(1,22),(1,23),
(1,3),(1,31),(1,32),(1,33),
(1,4),(1,41),(1,42),(1,43),(1,44),(1,45),
(1,5),(1,51),(1,52);
-- 健康管家：仅健康管家 + 客户管理
INSERT INTO `rolemenu`(`role_id`, `menu_id`) VALUES
(2,3),(2,31),(2,32),(2,33),
(2,4),(2,41),(2,43),(2,44),(2,45);

-- 用户（密码采用 MD5 加盐存储，盐前缀 yyzx_，见 MD5Util；明文：admin / nurse）
INSERT INTO `user`(`id`,`nickname`,`username`,`password`,`sex`,`phone_number`,`role_id`) VALUES
(1,'系统管理员','admin','e0a6c7e5460d4d9ca298fc08f75a5295',1,'13800000000',1),
(2,'李护工','nurse','e53b3c63bc4c2f6955d7285b76734346',0,'13800000001',2);

-- 房间 / 床位
INSERT INTO `room`(`id`,`room_no`,`building_no`,`floor_no`,`room_type`) VALUES
(1,'101','1号楼','1层','双人间'),
(2,'102','1号楼','1层','单人间'),
(3,'201','1号楼','2层','双人间');
INSERT INTO `bed`(`id`,`bed_no`,`room_id`,`bed_status`) VALUES
(1,'101-1',1,1),
(2,'101-2',1,0),
(3,'102-1',2,1),
(4,'201-1',3,0),
(5,'201-2',3,0);

-- 护理项目 / 等级
INSERT INTO `nursecontent`(`id`,`nurse_content`,`nurse_price`,`nurse_remark`) VALUES
(1,'测量血压',10.00,'每日一次'),
(2,'协助进食',20.00,'三餐'),
(3,'康复训练',30.00,'每周三次'),
(4,'翻身拍背',15.00,'每两小时');
INSERT INTO `nurselevel`(`id`,`level_name`,`level_desc`) VALUES
(1,'特级护理','完全不能自理'),
(2,'一级护理','大部分不能自理'),
(3,'二级护理','部分不能自理');
INSERT INTO `nurselevelitem`(`level_id`,`nurse_content_id`) VALUES
(1,1),(1,2),(1,3),(1,4),
(2,1),(2,2),(2,4),
(3,1),(3,2);

-- 客户示例
INSERT INTO `customer`(`id`,`customer_name`,`customer_sex`,`customer_age`,`bed_id`,`level_id`,`room_no`,`building_no`,`checkin_date`,`man_type`,`user_id`) VALUES
(1,'张大爷',1,78,1,1,'101','1号楼','2024-03-01',2,2),
(2,'王奶奶',0,82,3,2,'102','1号楼','2024-04-15',2,2);

-- 床位使用详情（与占用床位一致：客户1占床1、客户2占床3，未结束）
INSERT INTO `beddetails`(`bed_id`,`customer_id`,`start_time`) VALUES
(1,1,'2024-03-01 09:00:00'),
(3,2,'2024-04-15 10:30:00');

-- 食品 / 膳食示例
INSERT INTO `food`(`id`,`food_name`,`food_type`,`food_price`) VALUES
(1,'小米粥','早餐',5.00),
(2,'鸡蛋','早餐',3.00),
(3,'红烧肉','午餐',18.00),
(4,'青菜豆腐','午餐',10.00);
