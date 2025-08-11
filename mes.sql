/*
 Navicat Premium Data Transfer

 Source Server         : 192.168.202.233
 Source Server Type    : MySQL
 Source Server Version : 50738
 Source Host           : 192.168.202.233:3306
 Source Schema         : mes

 Target Server Type    : MySQL
 Target Server Version : 50738
 File Encoding         : 65001

 Date: 11/08/2025 15:49:48
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for custom_label
-- ----------------------------
DROP TABLE IF EXISTS `custom_label`;
CREATE TABLE `custom_label`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `label_id` varchar(16) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `custom_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `label_type` varchar(4) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '标签类别【WX-外箱；NX-内箱】',
  `supplier_name` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '供应商名称',
  `batch_prefix` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '批次号前缀',
  `batch_suffix` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '批次号后缀',
  `supplier_lot` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `create_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `create_time` datetime NOT NULL,
  `update_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `update_time` datetime NOT NULL,
  `deleted` datetime NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `custom_label_label_id_uindex`(`label_id`) USING BTREE,
  UNIQUE INDEX `custom_label_custom_type`(`custom_id`, `label_type`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '客户标签' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for custom_label_code_rule
-- ----------------------------
DROP TABLE IF EXISTS `custom_label_code_rule`;
CREATE TABLE `custom_label_code_rule`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `custom_code` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '客户编码',
  `interval_symbol` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '间隔符',
  `custom_code_position` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '客户料号位置',
  `custom_code_is_need_substr` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '客户料号是否需截取',
  `custom_code_substr_position` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户料号截取位置（起始字符，截取位数）',
  `count_position` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '数量位置',
  `count_is_need_substr` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '数量是否需要截取',
  `count_substr_position` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '数量截取位置（起始字符，截取位数）',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 24 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '客户标签编码规则' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for custom_material
-- ----------------------------
DROP TABLE IF EXISTS `custom_material`;
CREATE TABLE `custom_material`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `serial_number` varchar(16) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `custom_id` varchar(8) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '客户ID',
  `factory_material_number` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '厂内料号',
  `custom_material_number` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '客户料号',
  `specification` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '规格',
  `create_time` datetime NOT NULL,
  `create_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `update_time` datetime NOT NULL,
  `update_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `custom_material_material`(`custom_id`, `factory_material_number`) USING BTREE,
  UNIQUE INDEX `custom_material_serial_number_uindex`(`serial_number`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '客户物料对照表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for fm_import_export_task
-- ----------------------------
DROP TABLE IF EXISTS `fm_import_export_task`;
CREATE TABLE `fm_import_export_task`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `fm_task_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '任务ID',
  `identifier` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '任务标识',
  `total` int(11) NOT NULL DEFAULT 0,
  `fail_count` int(11) NOT NULL DEFAULT 0,
  `success_count` int(11) NOT NULL DEFAULT 0,
  `original_file_name` varchar(256) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '原文件名',
  `save_file_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `fail_file_name` varchar(40) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '失败文件名',
  `error_msg` varchar(256) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '异常信息',
  `status` varchar(4) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '任务状态',
  `execution_time` datetime NULL DEFAULT NULL COMMENT '执行时间',
  `complete_time` datetime NULL DEFAULT NULL COMMENT '完成时间',
  `is_success` int(11) NULL DEFAULT NULL COMMENT '是否成功【1-是；0-否】',
  `param` varchar(1024) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '参数',
  `create_time` datetime NOT NULL,
  `create_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `update_time` datetime NOT NULL,
  `update_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `task_type` int(11) NOT NULL COMMENT '任务类型【1-导入；2-导出】',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `fm_import_export_task_fm_task_id_uindex`(`fm_task_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 22239 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '导入导出任务表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for shard_sequence
-- ----------------------------
DROP TABLE IF EXISTS `shard_sequence`;
CREATE TABLE `shard_sequence`  (
  `name` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '序列号名称',
  `value` bigint(20) NOT NULL DEFAULT 0,
  `update_time` datetime NOT NULL,
  UNIQUE INDEX `shard_sequence_name_uindex`(`name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_alarm
-- ----------------------------
DROP TABLE IF EXISTS `t_alarm`;
CREATE TABLE `t_alarm`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `code` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '异常编码',
  `origin` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '来源标识',
  `andon_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '安灯单号id',
  `description` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '异常描述',
  `device_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备编号',
  `alarm_time` datetime NULL DEFAULT NULL COMMENT '告警时间',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 17563 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '设备告警表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_alarm_comparison
-- ----------------------------
DROP TABLE IF EXISTS `t_alarm_comparison`;
CREATE TABLE `t_alarm_comparison`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `code` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '故障代码',
  `description` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '解释',
  `device_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备编号',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 83 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '故障对照表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_andon
-- ----------------------------
DROP TABLE IF EXISTS `t_andon`;
CREATE TABLE `t_andon`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `andon_no` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '安灯单号',
  `status` varchar(2) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '状态',
  `device_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备编号',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `sign_in_personal_no` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '签到人编号',
  `remove_personal_no` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '解除人编号',
  `sign_in_duration` bigint(20) NULL DEFAULT NULL COMMENT '签到时长',
  `deal_duration` bigint(20) NULL DEFAULT NULL COMMENT '处理时长',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `alarm_time` datetime NULL DEFAULT NULL COMMENT '告警时间',
  `sign_in_time` datetime NULL DEFAULT NULL COMMENT '签到时间',
  `remove_time` datetime NULL DEFAULT NULL COMMENT '解除时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 33 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '检修人员表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_appearance_check
-- ----------------------------
DROP TABLE IF EXISTS `t_appearance_check`;
CREATE TABLE `t_appearance_check`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `order_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单ID',
  `material_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `equipment_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `production_line_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `gauge_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具编号',
  `gauge_name` varchar(60) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '治具名称',
  `shift` varchar(8) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '班次：白，夜',
  `film_turnover_label` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '贴膜周转标签',
  `turnover_label` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '周转标签',
  `turnover_num` int(6) UNSIGNED NULL DEFAULT NULL COMMENT '周转数量',
  `use_num` int(6) UNSIGNED NULL DEFAULT NULL COMMENT '使用数量',
  `cu` int(2) UNSIGNED NULL DEFAULT NULL COMMENT 'cu',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `film_turnover_label2` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '贴膜周转标签2',
  `film_turnover_label3` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '贴膜周转标签3',
  `film_turnover_label4` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '贴膜周转标签4',
  `batch_number` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '批次号',
  `date` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '日期',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11231 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '外形校验记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_blister_box_report
-- ----------------------------
DROP TABLE IF EXISTS `t_blister_box_report`;
CREATE TABLE `t_blister_box_report`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `report_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '单据编号',
  `raw_material_batch` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '原材料批次',
  `production_line_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `production_line_name` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `equipment_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `resistance_upper_limit` double(11, 3) NULL DEFAULT NULL COMMENT '电阻值上限',
  `resistance_lower_limit` double(11, 3) NULL DEFAULT NULL COMMENT '电阻值下限',
  `resistance` double(11, 3) NULL DEFAULT NULL COMMENT '电阻值',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `operation_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '吸塑盒报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_box_number_management
-- ----------------------------
DROP TABLE IF EXISTS `t_box_number_management`;
CREATE TABLE `t_box_number_management`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `box_number` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '箱号编码',
  `status` int(1) NOT NULL COMMENT '状态',
  `unbind_status` int(1) NOT NULL DEFAULT 0 COMMENT '解绑状态（0：绑定，1：解除绑定）',
  `work_procedure_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '解绑工序code',
  `work_procedure_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '解绑工序名称',
  `days_allowed` int(11) NULL DEFAULT NULL COMMENT '允许天数',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `date_allowed` varchar(4096) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '已经报工的产品日期',
  `is_lock` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '是否锁定(1:锁定，0：未锁定)',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_box_number_management1_UN`(`box_number`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 117659 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '箱号管理表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_c0001_label
-- ----------------------------
DROP TABLE IF EXISTS `t_c0001_label`;
CREATE TABLE `t_c0001_label`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `label_type` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '标签类别(1：内箱：金属，2：内箱：金属+PI，3：外箱)',
  `part_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'PartNo',
  `origin` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'from',
  `destination` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'to',
  `factory_material_number` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '厂内料号',
  `custom_material_number` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '客户料号',
  `label_date` date NOT NULL COMMENT '标签日期',
  `quantity` int(11) NOT NULL COMMENT '数量',
  `serial_number` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '流水号',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'C0001标签记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_c0002_label
-- ----------------------------
DROP TABLE IF EXISTS `t_c0002_label`;
CREATE TABLE `t_c0002_label`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `label_type` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标签类别(1：内箱,2：外箱)',
  `leed_free_from` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'Leed Free From',
  `destination` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'To',
  `pkg_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'PKG.ID',
  `der_or` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'PURCHASE.PR.DER.OR',
  `factory_material_number` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '厂内料号',
  `custom_material_number` varchar(60) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '客户料号',
  `label_date` datetime NOT NULL COMMENT '标签日期',
  `delivery_quantity` int(11) NULL DEFAULT NULL COMMENT '发货数量',
  `package_quantity` int(11) NULL DEFAULT NULL COMMENT '整箱数量',
  `inner_box_quantity` int(11) NULL DEFAULT NULL COMMENT '内箱数量',
  `min_packaging_quantity` int(11) NULL DEFAULT NULL COMMENT '最小包装数量',
  `current_package` int(11) NULL DEFAULT NULL COMMENT '当前箱',
  `total_box_number` int(11) NULL DEFAULT NULL COMMENT '总箱数',
  `is_bond` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否报税(1：是，2：否)',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'C0002标签记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_c0015_label
-- ----------------------------
DROP TABLE IF EXISTS `t_c0015_label`;
CREATE TABLE `t_c0015_label`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `label_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标签类别【WX-外箱；NX-内箱】',
  `mpn` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'MPN',
  `factory_material_number` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '厂内料号',
  `custom_material_number` varchar(60) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '客户料号',
  `supplier_code` varchar(60) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '供应商代码',
  `batch_number` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '批次号',
  `label_date` datetime NOT NULL COMMENT '生产日期',
  `packaging_quantity` int(10) NOT NULL COMMENT '包装数量',
  `serial_number` varchar(150) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '流水号',
  `po_no` varchar(60) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'PO',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '打印人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '打印时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_ccd_picture
-- ----------------------------
DROP TABLE IF EXISTS `t_ccd_picture`;
CREATE TABLE `t_ccd_picture`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `path` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片路径',
  `name` varchar(150) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片名称',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `operation_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '序列号',
  `result` tinyint(4) NULL DEFAULT NULL COMMENT '判断结果',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `INDEX_PATH`(`path`) USING BTREE,
  INDEX `INDEX_NAME`(`name`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 29106807 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'ccd图片判定' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_ccd_point
-- ----------------------------
DROP TABLE IF EXISTS `t_ccd_point`;
CREATE TABLE `t_ccd_point`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `point_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '点位',
  `replace_before_url` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '替换前图片路径',
  `replace_after_url` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '替换后图片路径',
  `result` int(11) NULL DEFAULT NULL COMMENT '图片判断结果【1-OK;0-NG】',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10023 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'CCD点位图片替换信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_ccd_report
-- ----------------------------
DROP TABLE IF EXISTS `t_ccd_report`;
CREATE TABLE `t_ccd_report`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `equipment_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备ID',
  `gauge_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '治具编码',
  `point_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '点位',
  `tag` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '摆放位置',
  `result` int(11) NULL DEFAULT NULL COMMENT '图片判断结果【1-OK;0-NG】',
  `file_address` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片路径',
  `total_point` int(11) NULL DEFAULT NULL COMMENT '总点位数',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `INDEX_CODE_POINT`(`material_production_code`, `point_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 217538 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '3514CCD点位信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_certificate
-- ----------------------------
DROP TABLE IF EXISTS `t_certificate`;
CREATE TABLE `t_certificate`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '物料编码',
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '物料名称',
  `bill_state` tinyint(1) NULL DEFAULT NULL COMMENT '单据状态：1. 已审核   2. 未审核',
  `work_process_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '工程部审核人',
  `work_process_time` datetime NULL DEFAULT NULL COMMENT '工程部审核时间',
  `work_bill_state` tinyint(1) NULL DEFAULT NULL COMMENT '工程部审核单据状态：1. 已审核   2. 未审核',
  `qa_process_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '品保部审核人',
  `qa_process_time` datetime NULL DEFAULT NULL COMMENT '品保部审核时间',
  `qa_bill_state` tinyint(1) NULL DEFAULT NULL COMMENT '品保部审核单据状态：1. 已审核   2. 未审核',
  `file_num` int(11) NULL DEFAULT NULL COMMENT '文件数',
  `process_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `code`(`code`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '物料表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_certificate_approval_user
-- ----------------------------
DROP TABLE IF EXISTS `t_certificate_approval_user`;
CREATE TABLE `t_certificate_approval_user`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户编号',
  `nickname` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `phone` varchar(11) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '手机号',
  `department` tinyint(2) NULL DEFAULT NULL COMMENT '1:工程部 2：品保部',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `phone`(`phone`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '证书审批人表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_certificate_upload_file
-- ----------------------------
DROP TABLE IF EXISTS `t_certificate_upload_file`;
CREATE TABLE `t_certificate_upload_file`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `certificate_id` int(11) NOT NULL COMMENT '证书id',
  `file_name` varchar(48) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '文件名称',
  `original_file_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '原文件名称',
  `file_address` varchar(84) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '文件链接',
  `status` tinyint(4) NOT NULL COMMENT '文件状态【1-临时文件；2-永久文件】',
  `create_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '创建人',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NOT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_upload_file_file_name_uindex`(`file_name`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '证书上传文件表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_code_check
-- ----------------------------
DROP TABLE IF EXISTS `t_code_check`;
CREATE TABLE `t_code_check`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `check_content` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '喷码开头校验内容',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 155 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '喷码校验表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_code_repaint
-- ----------------------------
DROP TABLE IF EXISTS `t_code_repaint`;
CREATE TABLE `t_code_repaint`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单ID',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料编码 / 料号',
  `old_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '旧序列号',
  `new_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '新序列号',
  `is_repaint` tinyint(4) NOT NULL DEFAULT 0 COMMENT '可重绘标识【1-可重绘;0-不可】',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `keep_work_procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '保留至工序编码',
  `keep_work_procedure_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '保留至工序名称',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `t_code_repaint_deleted_IDX`(`deleted`, `keep_work_procedure_code`, `create_time`) USING BTREE,
  INDEX `t_code_repaint_keep_work_procedure_code_IDX`(`keep_work_procedure_code`, `create_user`) USING BTREE,
  INDEX `t_code_repaint_new_production_code_IDX`(`new_production_code`, `old_production_code`) USING BTREE,
  INDEX `t_code_repaint_old_production_code_IDX`(`old_production_code`, `new_production_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 583881 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '序列号重绘表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_cu_label
-- ----------------------------
DROP TABLE IF EXISTS `t_cu_label`;
CREATE TABLE `t_cu_label`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `cu1` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'cu1标签',
  `cu2` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'cu2标签',
  `cu3` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'cu3标签',
  `cu4` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'cu4标签',
  `cu5` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'cu5标签',
  `cu6` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'cu6标签',
  `cu7` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'cu7标签',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'cu标签' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_cu_records
-- ----------------------------
DROP TABLE IF EXISTS `t_cu_records`;
CREATE TABLE `t_cu_records`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单ID',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料编码',
  `device_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备编码',
  `gauge_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '治具编码',
  `production_line` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线',
  `material_label` varchar(150) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '原料标签',
  `raw_material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '原料料号',
  `raw_material_batch` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '原料批次',
  `raw_material_number` double(11, 2) NULL DEFAULT NULL COMMENT '原料数量',
  `turnover_label` varchar(150) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '周转标签',
  `turnover_quantity` double(11, 2) NULL DEFAULT NULL COMMENT '周转数量',
  `used_number` double(11, 2) NULL DEFAULT NULL COMMENT '使用数量',
  `cross_order` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否允许跨订单 0-否，1-是',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `shift` varchar(5) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '班次',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `INDEX_ORDER_ID`(`order_id`, `raw_material_batch`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7621 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '冲Cu记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_custom
-- ----------------------------
DROP TABLE IF EXISTS `t_custom`;
CREATE TABLE `t_custom`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `custom_id` varchar(8) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '客户ID',
  `create_time` datetime NOT NULL,
  `create_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `update_time` datetime NOT NULL,
  `update_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '单据编号',
  `status` int(11) NULL DEFAULT NULL COMMENT '单据状态',
  `check_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '审核人',
  `check_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 20 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '客户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_custom_material
-- ----------------------------
DROP TABLE IF EXISTS `t_custom_material`;
CREATE TABLE `t_custom_material`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `serial_number` varchar(16) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `custom_id` varchar(8) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '客户ID',
  `factory_material_number` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '厂内料号',
  `custom_material_number` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '客户料号',
  `specification` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '规格',
  `create_time` datetime NOT NULL,
  `create_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `update_time` datetime NOT NULL,
  `update_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `print_number` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '最新一次打印的包装箱号编码',
  `is_project` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否专案',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `custom_material_material`(`custom_id`, `factory_material_number`) USING BTREE,
  UNIQUE INDEX `custom_material_serial_number_uindex`(`serial_number`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 274 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '客户物料对照表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_custom_switch
-- ----------------------------
DROP TABLE IF EXISTS `t_custom_switch`;
CREATE TABLE `t_custom_switch`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `category` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '自定义类型',
  `status` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '自定义状态',
  `description` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '自定义说明',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '自定义状态说明表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_defective_product_repair
-- ----------------------------
DROP TABLE IF EXISTS `t_defective_product_repair`;
CREATE TABLE `t_defective_product_repair`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料编码 / 料号',
  `material_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料名称',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单ID',
  `material_production_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品编码 / 产品序列号',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `reason` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '不良原因',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 24775 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '不良品维修信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_electrical_measurement
-- ----------------------------
DROP TABLE IF EXISTS `t_electrical_measurement`;
CREATE TABLE `t_electrical_measurement`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `equipment_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备编号',
  `equipment_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备名称',
  `production_line_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '产线编号',
  `production_line_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '产线名称',
  `machine_type_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '机种id',
  `machine_type_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '机种名称',
  `resistance_upper_limit` double(7, 2) NOT NULL COMMENT '电阻上限',
  `resistance_lower_limit` double(7, 2) NOT NULL COMMENT '电阻下限',
  `resistance_value` double(20, 2) NOT NULL COMMENT '电阻值',
  `classes` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '班次',
  `result` tinyint(4) NOT NULL COMMENT '结果【1-OK;0-NG】',
  `create_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 30356779 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'TCO电测数据表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_electrical_measurement_3595
-- ----------------------------
DROP TABLE IF EXISTS `t_electrical_measurement_3595`;
CREATE TABLE `t_electrical_measurement_3595`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `equipment_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备编号',
  `equipment_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备名称',
  `production_line_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '产线编号',
  `production_line_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '产线名称',
  `machine_type_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '机种id',
  `machine_type_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '机种名称',
  `resistance_upper_limit1` double(7, 2) NOT NULL COMMENT '电阻上限',
  `resistance_lower_limit1` double(7, 2) NOT NULL COMMENT '电阻下限',
  `resistance_value1` double(20, 2) NOT NULL COMMENT '电阻值',
  `resistance_upper_limit2` double(7, 2) NOT NULL COMMENT '电阻上限',
  `resistance_lower_limit2` double(7, 2) NOT NULL COMMENT '电阻下限',
  `resistance_value2` double(20, 2) NOT NULL COMMENT '电阻值',
  `result` tinyint(4) NOT NULL COMMENT '结果【1-OK;0-NG】',
  `create_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 13294 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '3595电测数据表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_equipment
-- ----------------------------
DROP TABLE IF EXISTS `t_equipment`;
CREATE TABLE `t_equipment`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `equipment_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备编号',
  `name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备名称',
  `production_line_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '产线编号',
  `production_line_name` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `lower_limit` int(3) NOT NULL COMMENT '良率预警下限',
  `status` int(11) NOT NULL DEFAULT 2 COMMENT '状态:已审核、未审核',
  `bind_status` int(11) NULL DEFAULT 2 COMMENT '绑定状态',
  `remark` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `use_count` bigint(20) NULL DEFAULT 0 COMMENT '使用次数',
  `maintain_cycle` bigint(20) NULL DEFAULT NULL COMMENT '保养周期',
  `maintain_status` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '保养状态(1-待保养)',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `equipment_id`(`equipment_id`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 512 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_equipment_operation
-- ----------------------------
DROP TABLE IF EXISTS `t_equipment_operation`;
CREATE TABLE `t_equipment_operation`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `operation_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '操作编号',
  `equipment_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备编号',
  `status` int(11) NOT NULL DEFAULT 1 COMMENT '状态:已经绑定、解除绑定',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '创建人',
  `create_user_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '创建人编号',
  `update_user_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人编号',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_equipment_warning
-- ----------------------------
DROP TABLE IF EXISTS `t_equipment_warning`;
CREATE TABLE `t_equipment_warning`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `equipment_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备编号',
  `equipment_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备名称',
  `warning_type` int(11) NULL DEFAULT NULL COMMENT '异常类型（0-PLC、1-上位机、2-MES、3-人工上报、4-其他\r\n）',
  `warning_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常编码',
  `warning_appearance` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常现象',
  `warning_reason` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因',
  `warning_solution` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '解决方式',
  `request_data` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '请求参数',
  `response_data` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '返回结果',
  `error_message` varchar(2048) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '异常描述',
  `warning_time` datetime NULL DEFAULT NULL COMMENT '异常时间',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '设备异常记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_equipment_yield_warning
-- ----------------------------
DROP TABLE IF EXISTS `t_equipment_yield_warning`;
CREATE TABLE `t_equipment_yield_warning`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `warning_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '预警编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '设备编码',
  `equipment_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '设备名称',
  `yield_limit` int(11) NOT NULL COMMENT '良率下限',
  `current_yield` int(11) NOT NULL COMMENT '当前良率',
  `warning_time` datetime NOT NULL COMMENT '预警时间',
  `current_ok_count` int(11) NOT NULL,
  `current_ng_count` int(11) NOT NULL,
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '报工类型',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_equipment_yield_warning_warning_id_uindex`(`warning_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 24770 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '设备良率预警' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_exam_answer
-- ----------------------------
DROP TABLE IF EXISTS `t_exam_answer`;
CREATE TABLE `t_exam_answer`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '员工ID',
  `paper_id` varchar(15) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '试卷编码',
  `question_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '试题ID',
  `answer_content` text CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '员工答案',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_user_paper_question`(`user_id`, `paper_id`, `question_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1156 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '员工答题表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_exam_paper
-- ----------------------------
DROP TABLE IF EXISTS `t_exam_paper`;
CREATE TABLE `t_exam_paper`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `paper_id` varchar(15) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '试卷编码',
  `paper_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '试卷名称',
  `paper_config` json NOT NULL COMMENT '试卷配置',
  `question_count` int(11) NOT NULL COMMENT '试题数量',
  `exam_duration` int(11) NOT NULL COMMENT '答题时长（分钟）',
  `status` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '1' COMMENT '试卷状态(1-已创建，2-已发卷，3-已收卷)',
  `user_count` int(11) NULL DEFAULT 0 COMMENT '选择人数',
  `pending_user_ids` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '待分发的员工ID列表，逗号分隔',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 54 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '试卷表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_exam_paper_question
-- ----------------------------
DROP TABLE IF EXISTS `t_exam_paper_question`;
CREATE TABLE `t_exam_paper_question`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `paper_id` varchar(15) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '试卷编码',
  `question_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '试题唯一标识',
  `question_score` double(5, 2) NULL DEFAULT NULL COMMENT '试题分数',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1544 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '试卷题目关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_exam_question_bank
-- ----------------------------
DROP TABLE IF EXISTS `t_exam_question_bank`;
CREATE TABLE `t_exam_question_bank`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `question_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '试题唯一标识',
  `question_type` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '试题类型(1图片题，2选择题，3判断题)',
  `scope_id` varchar(8) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '考察范围编码',
  `question_content` text CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '试题内容',
  `question_option` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '试题选项',
  `is_multiple` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '试题是否多选（1是0否）',
  `question_result` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '试题答案',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `machine_type_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '机种名称',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1640 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '考试题库表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_exam_user
-- ----------------------------
DROP TABLE IF EXISTS `t_exam_user`;
CREATE TABLE `t_exam_user`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户ID',
  `paper_id` varchar(15) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '试卷编码',
  `paper_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '试卷名称',
  `question_count` int(11) NOT NULL COMMENT '试题数量',
  `exam_duration` int(11) NOT NULL COMMENT '答题时长（分钟）',
  `paper_status` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '2' COMMENT '试卷状态(1-已创建，2-已发卷，3-已收卷)',
  `exam_status` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '考试状态(1-未开始，2-进行中，3-已交卷)',
  `start_time` datetime NULL DEFAULT NULL COMMENT '考试开始时间',
  `end_time` datetime NULL DEFAULT NULL COMMENT '考试结束时间',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 76 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '个人试卷表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_exam_user_score
-- ----------------------------
DROP TABLE IF EXISTS `t_exam_user_score`;
CREATE TABLE `t_exam_user_score`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '员工ID',
  `user_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '员工姓名',
  `phone` varchar(11) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '手机号',
  `paper_id` varchar(15) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '试卷编码',
  `paper_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '试卷名称',
  `score` decimal(5, 2) NOT NULL COMMENT '得分',
  `exam_time` datetime NOT NULL COMMENT '考试完成时间',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 70 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '员工成绩表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_examination_scope
-- ----------------------------
DROP TABLE IF EXISTS `t_examination_scope`;
CREATE TABLE `t_examination_scope`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `scope_id` varchar(8) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '范围编码',
  `scope_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '范围名称',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `machine_type_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '机种名称',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 24 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '考察范围表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_factory
-- ----------------------------
DROP TABLE IF EXISTS `t_factory`;
CREATE TABLE `t_factory`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '单据编号',
  `name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工厂名称',
  `status` int(11) NOT NULL COMMENT '单据状态：1. 已审核   2. 未审核',
  `remarks` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `check_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '审核用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `check_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `code_indexes`(`code`, `deleted`) USING BTREE COMMENT '单据编号唯一'
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '工厂表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_factory_custom_label_compare
-- ----------------------------
DROP TABLE IF EXISTS `t_factory_custom_label_compare`;
CREATE TABLE `t_factory_custom_label_compare`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `batch_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '厂内批次编码',
  `custom_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '客户批次编码',
  `create_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '记录人/创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '记录时间/创建时间',
  `update_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = 'Tco厂内客户标签对照表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_factory_label
-- ----------------------------
DROP TABLE IF EXISTS `t_factory_label`;
CREATE TABLE `t_factory_label`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `factory_material_number` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '厂内料号',
  `custom_material_number` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '客户料号',
  `custom_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '客户编码',
  `production_date` date NOT NULL COMMENT '生产日期',
  `quantity` int(11) NOT NULL COMMENT '数量',
  `create_time` datetime NOT NULL,
  `create_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `update_time` datetime NOT NULL,
  `update_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `package_code` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '标签编码',
  `production_line` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '线别',
  `equipment_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备编号',
  `dc` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'DC',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 70477 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_feeding
-- ----------------------------
DROP TABLE IF EXISTS `t_feeding`;
CREATE TABLE `t_feeding`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '原材料批次号',
  `create_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人/投料人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间/投料时间',
  `update_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `add_time` date NULL DEFAULT NULL COMMENT '与标签打印的add_time关联',
  `finished_product_material_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '成品料号',
  `shipment_item_no` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'TCO料号',
  `model` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '型号',
  `production_line` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '产线',
  `classes` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '班次',
  `count` int(11) NULL DEFAULT NULL COMMENT '领料数',
  `confirm_time` datetime NULL DEFAULT NULL COMMENT '确认时间',
  `confirm_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '确认人',
  `confirm_status` int(11) NULL DEFAULT NULL COMMENT '确认状态',
  `order_quantity` int(11) NULL DEFAULT NULL COMMENT '订单数量',
  `order_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '订单编码',
  `copper_plate_model` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '铜片类别',
  `printed_quantity` int(11) NULL DEFAULT 0 COMMENT '已打印数量',
  `deduction_of_remaining_quantity` int(11) NULL DEFAULT 0 COMMENT '已消耗数量',
  `production_line_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '产线编号',
  `swing_tco` int(11) NOT NULL DEFAULT 0 COMMENT '摆TCO数',
  `hand_swing_tco` int(11) NOT NULL DEFAULT 0 COMMENT '手动摆TCO数',
  `ng_count` int(11) NOT NULL DEFAULT 0 COMMENT 'NG数量',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `INDEX_MF`(`material_code`, `finished_product_material_code`, `shipment_item_no`, `production_line`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 21599 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = 'Tco投料' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_feeding_confirm
-- ----------------------------
DROP TABLE IF EXISTS `t_feeding_confirm`;
CREATE TABLE `t_feeding_confirm`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '原材料批次号',
  `create_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人/投料人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间/投料时间',
  `update_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `add_time` date NULL DEFAULT NULL COMMENT '与标签打印的add_time关联',
  `finished_product_material_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '成品料号',
  `shipment_item_no` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'TCO料号',
  `model` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '型号',
  `production_line` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '产线',
  `classes` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '班次',
  `count` int(11) NULL DEFAULT NULL COMMENT '领料数',
  `confirm_time` datetime NULL DEFAULT NULL COMMENT '确认时间',
  `confirm_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '确认人',
  `confirm_status` int(11) NULL DEFAULT NULL COMMENT '确认状态（1-已确认，2-未确认）',
  `order_quantity` int(11) NULL DEFAULT NULL COMMENT '订单数量',
  `order_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '订单编码',
  `copper_plate_model` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '铜片类别',
  `printed_quantity` int(11) NULL DEFAULT 0 COMMENT '已打印数量',
  `deduction_of_remaining_quantity` int(11) NULL DEFAULT 0 COMMENT '已消耗数量',
  `feeding_id` int(11) NULL DEFAULT NULL COMMENT '投料id(tco投料表)',
  `production_line_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '产线编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 124159 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = 'Tco投料确认表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_feeding_copy
-- ----------------------------
DROP TABLE IF EXISTS `t_feeding_copy`;
CREATE TABLE `t_feeding_copy`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '原材料批次号',
  `create_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人/投料人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间/投料时间',
  `update_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `add_time` date NULL DEFAULT NULL COMMENT '与标签打印的add_time关联',
  `finished_product_material_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '成品料号',
  `shipment_item_no` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'TCO料号',
  `model` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '型号',
  `production_line` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '产线',
  `classes` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '班次',
  `count` int(11) NULL DEFAULT NULL COMMENT '领料数',
  `confirm_time` datetime NULL DEFAULT NULL COMMENT '确认时间',
  `confirm_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '确认人',
  `confirm_status` int(11) NULL DEFAULT NULL COMMENT '确认状态',
  `order_quantity` int(11) NULL DEFAULT NULL COMMENT '订单数量',
  `order_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '订单编码',
  `copper_plate_model` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '铜片类别',
  `printed_quantity` int(11) NULL DEFAULT 0 COMMENT '已打印数量',
  `deduction_of_remaining_quantity` int(11) NULL DEFAULT 0 COMMENT '已消耗数量',
  `production_line_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '产线编号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4051 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = 'Tco投料' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_feeding_print_record
-- ----------------------------
DROP TABLE IF EXISTS `t_feeding_print_record`;
CREATE TABLE `t_feeding_print_record`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `finished_product_material_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '成品料号',
  `copper_plate_model` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '铜片类别',
  `print_time` date NULL DEFAULT NULL COMMENT '日期',
  `classes` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '班次',
  `count` int(11) NULL DEFAULT NULL COMMENT '数量',
  `material_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '原材料批次号',
  `qr_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '二维码内容',
  `create_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `residue_count` int(11) NULL DEFAULT NULL COMMENT '剩余数量',
  `deduction_of_remaining_quantity` int(11) NULL DEFAULT 0 COMMENT '已消耗数量',
  `number` int(11) NULL DEFAULT 1 COMMENT '打印次数',
  `shipment_item_no` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'TCO料号',
  `feeding_id` int(11) NULL DEFAULT NULL COMMENT '投料id',
  `is_forward` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否结转（1:是，0：否）',
  `swing_count` int(11) NOT NULL DEFAULT 0 COMMENT '摆放数量',
  `ng_count` int(11) NOT NULL DEFAULT 0 COMMENT 'NG数量',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 71827 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'tco投料打印记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_feeding_relation
-- ----------------------------
DROP TABLE IF EXISTS `t_feeding_relation`;
CREATE TABLE `t_feeding_relation`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'tco料号',
  `model` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '型号',
  `length` int(11) NULL DEFAULT NULL COMMENT '条码长度限制',
  `create_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 245 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = 'TCO料号型号关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_film_application
-- ----------------------------
DROP TABLE IF EXISTS `t_film_application`;
CREATE TABLE `t_film_application`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `order_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单编号',
  `material_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码',
  `equipment_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备编号',
  `production_line` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '产线',
  `gauge_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具编码',
  `classes` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '班次',
  `cu_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'Cu标签',
  `pi_positive_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'PI正膜标签',
  `pi_negative_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'PI反膜标签',
  `turnover_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '周转标签',
  `turnover_quantity` int(11) NULL DEFAULT NULL COMMENT '周转数量',
  `use_count` int(11) NULL DEFAULT 0 COMMENT '使用数量',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5457 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '贴膜记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_film_application_copy1
-- ----------------------------
DROP TABLE IF EXISTS `t_film_application_copy1`;
CREATE TABLE `t_film_application_copy1`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `order_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单编号',
  `material_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码',
  `equipment_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备编号',
  `production_line` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '产线',
  `gauge_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具编码',
  `classes` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '班次',
  `cu_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'Cu标签',
  `pi_positive_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'PI正膜标签',
  `pi_negative_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'PI反膜标签',
  `turnover_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '周转标签',
  `turnover_quantity` int(11) NULL DEFAULT NULL COMMENT '周转数量',
  `use_count` int(11) NULL DEFAULT 0 COMMENT '使用数量',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1392 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '贴膜记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_first_sample_report
-- ----------------------------
DROP TABLE IF EXISTS `t_first_sample_report`;
CREATE TABLE `t_first_sample_report`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `work_procedure_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工序code',
  `work_procedure_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '工序名称',
  `mod_hole_num` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '模穴数',
  `machine_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '机台号',
  `sample_num` tinyint(2) NULL DEFAULT NULL COMMENT '样品数',
  `material` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '材料',
  `verifier` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '校验员',
  `inspect_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '检验项编码',
  `inspect_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '检验项名称',
  `method` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '方法/仪器',
  `norms` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '检验规格',
  `test_data1` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '实测数据1',
  `test_data2` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '实测数据2',
  `test_data3` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '实测数据3',
  `test_data4` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '实测数据4',
  `test_data5` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '实测数据5',
  `result` tinyint(4) NOT NULL COMMENT '判定结果【1-OK;0-NG】',
  `final_result` tinyint(4) NOT NULL COMMENT '最终判定结果【1-OK;0-NG】',
  `file_address` varchar(84) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图片地址',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 762 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '首样报告' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_fixed_asset
-- ----------------------------
DROP TABLE IF EXISTS `t_fixed_asset`;
CREATE TABLE `t_fixed_asset`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '资产类别',
  `tag_num` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标签号',
  `name` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '资产名称',
  `description` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述',
  `department` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '管理部门',
  `enable_date` date NULL DEFAULT NULL COMMENT '启用时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `t_material_point_material_production_code_IDX`(`type`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3166 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '固定资产表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_gauge
-- ----------------------------
DROP TABLE IF EXISTS `t_gauge`;
CREATE TABLE `t_gauge`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `gauge_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具编号',
  `gauge_name` varchar(60) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具名称',
  `gauge_status` int(11) NOT NULL DEFAULT 1 COMMENT '治具状态：1 正常 2 保养中',
  `status` int(11) NOT NULL DEFAULT 2 COMMENT '单据状态:已审核、未审核',
  `maintain_cycle` bigint(20) NULL DEFAULT 0 COMMENT '保养周期',
  `estimate_maintain_count` bigint(20) NULL DEFAULT 100000 COMMENT '预估下次保养次数',
  `last_maintain_count` bigint(20) NULL DEFAULT 0 COMMENT '上次保养次数',
  `use_count` bigint(20) NULL DEFAULT 0 COMMENT '使用次数',
  `surplus_use_count` bigint(20) NULL DEFAULT 0 COMMENT '预估剩余使用次数',
  `remark` varchar(60) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `serial_number_upper_limit` int(11) NULL DEFAULT NULL COMMENT '序列号上限个数',
  `yield_floor` int(11) NULL DEFAULT NULL COMMENT '良率下限',
  `life_upper_limit` int(11) NULL DEFAULT 100000 COMMENT '寿命上限',
  `gauge_type` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '治具类别：1 报工治具、2 非报工治具',
  `cavity` int(11) NULL DEFAULT NULL COMMENT '穴数',
  `procedure_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '所属工序编码',
  `procedure_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '所属工序',
  `machine_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '所属机种编码',
  `machine_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '所属机种',
  `maintenance_warning_threshold` int(11) NULL DEFAULT NULL COMMENT '保养预警阈值',
  `creation_date` date NULL DEFAULT NULL COMMENT '制造日期',
  `gauge_sheet_name` varchar(60) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '治具图纸上传名称',
  `gauge_sheet_address` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '治具图纸上传地址',
  `measurement_data_name` varchar(60) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '量测数据上传名称',
  `measurement_data_address` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '量测数据上传地址',
  `maintenance_start_time` datetime NULL DEFAULT NULL COMMENT '开始维修日期',
  `accept_time` date NULL DEFAULT NULL COMMENT '验收时间',
  `accept_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '验收人',
  `sheet_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图纸流水号',
  `category` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '治/模具类别：1 治具、2 模具',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `gauge_code_deleted_unique`(`gauge_code`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14355 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '焊接治具' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_gauge_accept
-- ----------------------------
DROP TABLE IF EXISTS `t_gauge_accept`;
CREATE TABLE `t_gauge_accept`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `gauge_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具编号',
  `gauge_name` varchar(60) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具名称',
  `accept_file_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '验收文件名称',
  `accept_file_address` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '验收文件地址',
  `original_file_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '原文件名称',
  `accept_time` datetime NULL DEFAULT NULL COMMENT '验收时间',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3662 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '治具验收记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_gauge_engineer
-- ----------------------------
DROP TABLE IF EXISTS `t_gauge_engineer`;
CREATE TABLE `t_gauge_engineer`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `gauge_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具编号',
  `gauge_name` varchar(60) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具名称',
  `engineer_file_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '工程试做文件名称',
  `engineer_file_address` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '工程试做文件地址',
  `original_file_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '原文件名称',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '工程试做记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_gauge_maintenance_items
-- ----------------------------
DROP TABLE IF EXISTS `t_gauge_maintenance_items`;
CREATE TABLE `t_gauge_maintenance_items`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '维修内容',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 72 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '治具维修项表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_gauge_maintenance_record
-- ----------------------------
DROP TABLE IF EXISTS `t_gauge_maintenance_record`;
CREATE TABLE `t_gauge_maintenance_record`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `gauge_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具编号',
  `gauge_name` varchar(60) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具名称',
  `content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '维修内容',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `result` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '维修结果【1-OK;0-NG】',
  `related_file` json NULL COMMENT '相关文件',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 328 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '治具维修记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_gauge_maintenance_warning
-- ----------------------------
DROP TABLE IF EXISTS `t_gauge_maintenance_warning`;
CREATE TABLE `t_gauge_maintenance_warning`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `gauge_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '冶具编码',
  `gauge_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '冶具名称',
  `maintenance_start_time` datetime NULL DEFAULT NULL COMMENT '开始维修时间',
  `timeout_duration` int(11) NOT NULL COMMENT '超时时长',
  `status` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '预警状态（1-已完成；0-预警中）',
  `warning_time` datetime NULL DEFAULT NULL COMMENT '预警时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '治具维修预警表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_gauge_report_record
-- ----------------------------
DROP TABLE IF EXISTS `t_gauge_report_record`;
CREATE TABLE `t_gauge_report_record`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `gauge_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具编号',
  `gauge_name` varchar(60) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具名称',
  `category` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '治/模具类别：1 治具、2 模具',
  `report_count` bigint(20) NULL DEFAULT NULL COMMENT '报工次数',
  `use_count` bigint(20) NULL DEFAULT NULL COMMENT '总使用次数',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 365449 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '治具报工记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_gauge_review
-- ----------------------------
DROP TABLE IF EXISTS `t_gauge_review`;
CREATE TABLE `t_gauge_review`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `gauge_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具编号',
  `gauge_name` varchar(60) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具名称',
  `review_type` int(11) NULL DEFAULT NULL COMMENT '审核类别：1、制造审核；2、品质审核；3、工程审核',
  `review_status` int(11) NOT NULL DEFAULT 2 COMMENT '审核状态：已审核、未审核',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审核人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 33599 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '治具审核表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_gauge_sheet
-- ----------------------------
DROP TABLE IF EXISTS `t_gauge_sheet`;
CREATE TABLE `t_gauge_sheet`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `sheet_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '图纸编号',
  `sheet_name` varchar(60) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '图纸名称',
  `sheet_file_address` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图纸文件地址',
  `original_file_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '原文件名称',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '上传人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '上传时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 978 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '治具图纸' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_gauge_spot_check_items
-- ----------------------------
DROP TABLE IF EXISTS `t_gauge_spot_check_items`;
CREATE TABLE `t_gauge_spot_check_items`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `spot_check_type` int(11) NOT NULL COMMENT '点检类别(1,日点检；2，月点检)',
  `content` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '点检项内容',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 24 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '治具点检项' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_gauge_spot_check_records
-- ----------------------------
DROP TABLE IF EXISTS `t_gauge_spot_check_records`;
CREATE TABLE `t_gauge_spot_check_records`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `gauge_code` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '治具编码',
  `gauge_name` varchar(60) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `spot_check_type` int(11) NOT NULL COMMENT '点检类别(1,日点检；2，月点检)',
  `spot_check_result` int(11) NOT NULL COMMENT '点检结果（1-OK；0-NG）',
  `work_procedure_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '工序编码',
  `work_procedure_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '工序名称',
  `machine_type_id` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `machine_type_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '机种名称',
  `reason` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '原因',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 88 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '点检记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_gauge_upkeep
-- ----------------------------
DROP TABLE IF EXISTS `t_gauge_upkeep`;
CREATE TABLE `t_gauge_upkeep`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `gauge_code` varchar(60) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具编号',
  `use_count` bigint(20) NULL DEFAULT NULL COMMENT '当前开始保养时、治具使用次数',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `start_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `end_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `upkeep_content` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '保养项内容',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8193 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '治具记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_gauge_upkeep_items
-- ----------------------------
DROP TABLE IF EXISTS `t_gauge_upkeep_items`;
CREATE TABLE `t_gauge_upkeep_items`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `content` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '保养项内容',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `file_address` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '文件地址',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 58 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '治具保养项' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_gauge_upkeep_warning
-- ----------------------------
DROP TABLE IF EXISTS `t_gauge_upkeep_warning`;
CREATE TABLE `t_gauge_upkeep_warning`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `gauge_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '冶具编码',
  `gauge_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '冶具名称',
  `warning_threshold` int(11) NULL DEFAULT NULL COMMENT '预警阈值',
  `current_threshold` int(11) NULL DEFAULT NULL COMMENT '当前阈值',
  `status` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '预警状态（1-已保养；0-预警中）',
  `warning_time` datetime NULL DEFAULT NULL COMMENT '预警时间',
  `category` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '治/模具类别：1 治具、2 模具',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5277 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '治具保养预警表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_gauge_yield_warning
-- ----------------------------
DROP TABLE IF EXISTS `t_gauge_yield_warning`;
CREATE TABLE `t_gauge_yield_warning`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `warning_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '预警id',
  `gauge_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '冶具编码',
  `gauge_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '冶具名称',
  `yield_limit` int(11) NULL DEFAULT NULL COMMENT '良率下限',
  `current_yield` int(11) NULL DEFAULT NULL COMMENT '当前良率',
  `warning_time` datetime NULL DEFAULT NULL COMMENT '预警时间',
  `current_ok_count` int(11) NULL DEFAULT NULL COMMENT '当前ok数量',
  `current_ng_count` int(11) NULL DEFAULT NULL COMMENT '当前ng数量',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_gauge_yield_warning_UN`(`warning_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 137275 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '治具良率预警' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_hot_pressing
-- ----------------------------
DROP TABLE IF EXISTS `t_hot_pressing`;
CREATE TABLE `t_hot_pressing`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `order_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单编号',
  `material_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码',
  `equipment_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备编号',
  `production_line` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '产线',
  `gauge_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具编码',
  `classes` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '班次',
  `film_application_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '贴膜周转标签',
  `turnover_quantity` int(11) NULL DEFAULT NULL COMMENT '周转数量',
  `use_count` int(11) NULL DEFAULT 0 COMMENT '使用数量',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5001 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '热压记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_inspect_item
-- ----------------------------
DROP TABLE IF EXISTS `t_inspect_item`;
CREATE TABLE `t_inspect_item`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `inspect_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '检验项编码',
  `inspect_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '检验项名称',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 762 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '检验项' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_inspect_norms
-- ----------------------------
DROP TABLE IF EXISTS `t_inspect_norms`;
CREATE TABLE `t_inspect_norms`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `inspect_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '检验项编码',
  `inspect_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '检验项名称',
  `method` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '方法/仪器',
  `norms` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '检验规格',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `material_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '料号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1330 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '检验规格' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_label_comparison
-- ----------------------------
DROP TABLE IF EXISTS `t_label_comparison`;
CREATE TABLE `t_label_comparison`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `custom_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编码',
  `custom_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户标签',
  `factory_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '厂内标签',
  `custom_label_count` double NULL DEFAULT NULL COMMENT '客户标签数量',
  `result` tinyint(4) NULL DEFAULT NULL COMMENT '结果【1-OK;0-NG】',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3289 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '标签比对表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_label_print
-- ----------------------------
DROP TABLE IF EXISTS `t_label_print`;
CREATE TABLE `t_label_print`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `batch_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '厂内批次编码',
  `material_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '料号',
  `create_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `count` int(11) NOT NULL COMMENT '本箱数量',
  `add_time` date NULL DEFAULT NULL COMMENT '与tco投料的add_time关联',
  `full_inspection` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '全检',
  `visual_inspection` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '目检',
  `line_type` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '线别',
  `classes` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '班次',
  `gng` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'GNG',
  `feeding_time` date NULL DEFAULT NULL COMMENT '投料时间',
  `feeding_count` int(11) NULL DEFAULT NULL COMMENT '用于比较是否添加了新的投料',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `batch_code`(`batch_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 24 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = 'tco标签打印列表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_laser_point
-- ----------------------------
DROP TABLE IF EXISTS `t_laser_point`;
CREATE TABLE `t_laser_point`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `equipment_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备id',
  `gauge_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '治具编码',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `point_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '点位',
  `tag` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '1' COMMENT '摆放位置',
  `report_count` int(11) NULL DEFAULT NULL COMMENT '报工总次数',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `first_report` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否是第一次报工(1:是，0：否)',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `unique`(`material_production_code`, `point_id`, `deleted`) USING BTREE,
  INDEX `INDEX_CREATE_TIME`(`material_production_code`, `create_time`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 218802 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '3514焊接线激光焊接点位信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_machine_type
-- ----------------------------
DROP TABLE IF EXISTS `t_machine_type`;
CREATE TABLE `t_machine_type`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `machine_type_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `workshop_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '机种编号',
  `name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '机种名称',
  `workshop_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '车间名称',
  `status` int(11) NOT NULL DEFAULT 1 COMMENT '状态:已审核、未审核',
  `remark` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  `approval_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '审批人',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `approval_time` datetime NULL DEFAULT NULL COMMENT '审批时间',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_machine_type_name_uindex`(`name`) USING BTREE,
  UNIQUE INDEX `machine_type_id`(`machine_type_id`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9337 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '机种' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_maintenance_personnel
-- ----------------------------
DROP TABLE IF EXISTS `t_maintenance_personnel`;
CREATE TABLE `t_maintenance_personnel`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `personal_no` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '检修人员编号',
  `name` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '检修人员名称',
  `extra` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `person_type` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '人员类型',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 34 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '检修人员表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_man_hour
-- ----------------------------
DROP TABLE IF EXISTS `t_man_hour`;
CREATE TABLE `t_man_hour`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `version` varchar(5) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '版本号',
  `status` tinyint(2) NULL DEFAULT NULL COMMENT '状态 1-未审核 2-送审中 3-已审核 4-已作废',
  `material_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料编码',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `audit_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `audit_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审核人',
  `bottleneck_process` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '瓶颈工站',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '工时计算' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for t_man_hour_calculation
-- ----------------------------
DROP TABLE IF EXISTS `t_man_hour_calculation`;
CREATE TABLE `t_man_hour_calculation`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `version` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '版本号',
  `material_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料编码',
  `work_procedure_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '瓶颈工站',
  `demand` bigint(255) NULL DEFAULT NULL COMMENT '总需求量',
  `human_resources` decimal(11, 2) NULL DEFAULT NULL COMMENT '人力资源',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '工时人力计算' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for t_man_hour_detail
-- ----------------------------
DROP TABLE IF EXISTS `t_man_hour_detail`;
CREATE TABLE `t_man_hour_detail`  (
  `id` bigint(11) NOT NULL AUTO_INCREMENT,
  `version` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '所属版本',
  `work_procedure_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工序code',
  `work_procedure_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工序名称',
  `process_code` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工艺路线编号',
  `serial_num` int(11) NOT NULL COMMENT '序号',
  `work_report_non_scan` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '非扫码报工标识',
  `work_report` tinyint(1) NULL DEFAULT NULL COMMENT '报工：0：bu需报工 1：需报工',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `man_hour_num` int(11) NULL DEFAULT NULL COMMENT '标准工时',
  `capacity_num` int(11) NULL DEFAULT NULL COMMENT '标准产能',
  `material_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '物料编码',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '工时工序明细表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for t_manage_kanban
-- ----------------------------
DROP TABLE IF EXISTS `t_manage_kanban`;
CREATE TABLE `t_manage_kanban`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `model_output` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '机种产量',
  `product_output` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '产品产量',
  `model_output_trend` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '机种产量趋势',
  `downtime_machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '设备宕机次数（机种id)',
  `downtime_equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '设备宕机次数（设备id）',
  `achievement_rate_machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '产品达成率（机种id）',
  `product_achievement_rate_trend` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '产品达成率趋势',
  `poor_machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '机种不良（机种id）',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '创建人',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '更新人',
  `update_time` datetime NOT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_manage_kanban_user`(`create_user`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 16 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '管理看板配置表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material
-- ----------------------------
DROP TABLE IF EXISTS `t_material`;
CREATE TABLE `t_material`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码',
  `old_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '物料编码',
  `bill_state` int(11) NOT NULL COMMENT '单据状态：1. 已审核   2. 未审核',
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料名称',
  `norms` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '规格',
  `sign` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '原料标记',
  `type` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '物料类型',
  `material_group` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '物料组',
  `source` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '物料来源',
  `company` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '基本单位',
  `warehouse` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '仓库',
  `classify` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'ABC分类',
  `cu_num` int(11) NULL DEFAULT 0 COMMENT '原料Cu数',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `is_project` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否专案',
  `is_lock` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '是否锁定(1:锁定，0：未锁定)',
  `is_limit` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '是否采用证书限制（1：采用，0：未采用）',
  `package_num` int(11) NULL DEFAULT 0 COMMENT '原料满箱数',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `code`(`code`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8717 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '物料表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_batch
-- ----------------------------
DROP TABLE IF EXISTS `t_material_batch`;
CREATE TABLE `t_material_batch`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料名称',
  `batch_num` int(3) NOT NULL DEFAULT 1 COMMENT '批次数',
  `batch1_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '批次1名称',
  `batch2_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '批次2名称',
  `batch3_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '批次3名称',
  `batch4_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '批次4名称',
  `deduct_type` varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '扣除方式(投料：release 投料标签：releaseLabel）',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `is_shutdown` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否停机清料(1:是,0:否)',
  `dot_number` int(11) NULL DEFAULT NULL COMMENT '点位数',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `code`(`code`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8815 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料产品批次表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_bill
-- ----------------------------
DROP TABLE IF EXISTS `t_material_bill`;
CREATE TABLE `t_material_bill`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码',
  `material_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料名称',
  `tco_material_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'TCO物料编码',
  `tco_material_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'TCO物料名称',
  `dosage` decimal(19, 8) NOT NULL DEFAULT 1.00000000 COMMENT '用量',
  `bill_state` int(1) NOT NULL DEFAULT 2 COMMENT '单据状态：1. 已审核   2. 未审核',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `company` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '单位',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `code`(`material_code`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9327 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料清单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_firm
-- ----------------------------
DROP TABLE IF EXISTS `t_material_firm`;
CREATE TABLE `t_material_firm`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(225) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '料号',
  `firm` varchar(225) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '厂商',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '料号厂商信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_gauge
-- ----------------------------
DROP TABLE IF EXISTS `t_material_gauge`;
CREATE TABLE `t_material_gauge`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码',
  `material_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '物料名称',
  `gauge_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具编号',
  `gauge_name` varchar(60) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '治具名称',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `material_gauge`(`material_code`, `gauge_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9066 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '料号与磨具关系表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_model_comparison
-- ----------------------------
DROP TABLE IF EXISTS `t_material_model_comparison`;
CREATE TABLE `t_material_model_comparison`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码',
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '物料名称',
  `model` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'TCO型号',
  `length` int(11) NULL DEFAULT NULL COMMENT '条码长度限制',
  `bill_state` int(11) NOT NULL COMMENT '单据状态：1. 已审核   2. 未审核',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_model_comparison_un`(`code`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 707 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料TCO型号对照表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_point
-- ----------------------------
DROP TABLE IF EXISTS `t_material_point`;
CREATE TABLE `t_material_point`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `point_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '点位',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息(点位信息、结果、图片路径)',
  `report_count` int(11) NULL DEFAULT NULL COMMENT '报工总次数',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `t_material_point_material_production_code_IDX`(`material_production_code`, `operation_type`) USING BTREE,
  INDEX `INDEX_OPERATION_TYPE`(`operation_type`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 65735019 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '开裂检测序列号点位报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report`;
CREATE TABLE `t_material_produce_report`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `report_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `extra_info` varchar(2048) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_0
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_0`;
CREATE TABLE `t_material_produce_report_0`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_1
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_1`;
CREATE TABLE `t_material_produce_report_1`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_CODE_TYPE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_10
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_10`;
CREATE TABLE `t_material_produce_report_10`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_CODE_TYPE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_11
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_11`;
CREATE TABLE `t_material_produce_report_11`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_CODE_TYPE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_12
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_12`;
CREATE TABLE `t_material_produce_report_12`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_CODE_TYPE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_13
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_13`;
CREATE TABLE `t_material_produce_report_13`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_CODE_TYPE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_14
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_14`;
CREATE TABLE `t_material_produce_report_14`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_CODE_TYPE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_15
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_15`;
CREATE TABLE `t_material_produce_report_15`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_CODE_TYPE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_16
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_16`;
CREATE TABLE `t_material_produce_report_16`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_CODE_TYPE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_17
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_17`;
CREATE TABLE `t_material_produce_report_17`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_CODE_TYPE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_18
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_18`;
CREATE TABLE `t_material_produce_report_18`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_CODE_TYPE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_19
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_19`;
CREATE TABLE `t_material_produce_report_19`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_TYPE_CODE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_2
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_2`;
CREATE TABLE `t_material_produce_report_2`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_CODE_TYPE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_20
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_20`;
CREATE TABLE `t_material_produce_report_20`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_TYPE_CODE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_21
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_21`;
CREATE TABLE `t_material_produce_report_21`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_TYPE_CODE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_22
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_22`;
CREATE TABLE `t_material_produce_report_22`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_TYPE_CODE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_23
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_23`;
CREATE TABLE `t_material_produce_report_23`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_TYPE_CODE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_24
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_24`;
CREATE TABLE `t_material_produce_report_24`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_TYPE_CODE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_25
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_25`;
CREATE TABLE `t_material_produce_report_25`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_TYPE_CODE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_26
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_26`;
CREATE TABLE `t_material_produce_report_26`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_TYPE_CODE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_27
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_27`;
CREATE TABLE `t_material_produce_report_27`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_TYPE_CODE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_28
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_28`;
CREATE TABLE `t_material_produce_report_28`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_TYPE_CODE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_29
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_29`;
CREATE TABLE `t_material_produce_report_29`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_TYPE_CODE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_3
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_3`;
CREATE TABLE `t_material_produce_report_3`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_CODE_TYPE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_30
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_30`;
CREATE TABLE `t_material_produce_report_30`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_TYPE_CODE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_31
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_31`;
CREATE TABLE `t_material_produce_report_31`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_TYPE_CODE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_32
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_32`;
CREATE TABLE `t_material_produce_report_32`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_TYPE_CODE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_33
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_33`;
CREATE TABLE `t_material_produce_report_33`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_34
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_34`;
CREATE TABLE `t_material_produce_report_34`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_35
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_35`;
CREATE TABLE `t_material_produce_report_35`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_36
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_36`;
CREATE TABLE `t_material_produce_report_36`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_37
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_37`;
CREATE TABLE `t_material_produce_report_37`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_38
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_38`;
CREATE TABLE `t_material_produce_report_38`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_39
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_39`;
CREATE TABLE `t_material_produce_report_39`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_4
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_4`;
CREATE TABLE `t_material_produce_report_4`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_CODE_TYPE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_40
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_40`;
CREATE TABLE `t_material_produce_report_40`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_41
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_41`;
CREATE TABLE `t_material_produce_report_41`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_42
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_42`;
CREATE TABLE `t_material_produce_report_42`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_43
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_43`;
CREATE TABLE `t_material_produce_report_43`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_44
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_44`;
CREATE TABLE `t_material_produce_report_44`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_45
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_45`;
CREATE TABLE `t_material_produce_report_45`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_46
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_46`;
CREATE TABLE `t_material_produce_report_46`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_47
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_47`;
CREATE TABLE `t_material_produce_report_47`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_48
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_48`;
CREATE TABLE `t_material_produce_report_48`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_49
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_49`;
CREATE TABLE `t_material_produce_report_49`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_5
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_5`;
CREATE TABLE `t_material_produce_report_5`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_CODE_TYPE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_50
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_50`;
CREATE TABLE `t_material_produce_report_50`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_51
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_51`;
CREATE TABLE `t_material_produce_report_51`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_52
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_52`;
CREATE TABLE `t_material_produce_report_52`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_53
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_53`;
CREATE TABLE `t_material_produce_report_53`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_54
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_54`;
CREATE TABLE `t_material_produce_report_54`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_55
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_55`;
CREATE TABLE `t_material_produce_report_55`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_56
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_56`;
CREATE TABLE `t_material_produce_report_56`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_57
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_57`;
CREATE TABLE `t_material_produce_report_57`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_58
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_58`;
CREATE TABLE `t_material_produce_report_58`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_59
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_59`;
CREATE TABLE `t_material_produce_report_59`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_6
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_6`;
CREATE TABLE `t_material_produce_report_6`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_CODE_TYPE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_60
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_60`;
CREATE TABLE `t_material_produce_report_60`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_61
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_61`;
CREATE TABLE `t_material_produce_report_61`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_62
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_62`;
CREATE TABLE `t_material_produce_report_62`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_63
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_63`;
CREATE TABLE `t_material_produce_report_63`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_64
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_64`;
CREATE TABLE `t_material_produce_report_64`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_7
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_7`;
CREATE TABLE `t_material_produce_report_7`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_CODE_TYPE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_8
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_8`;
CREATE TABLE `t_material_produce_report_8`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_CODE_TYPE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_produce_report_9
-- ----------------------------
DROP TABLE IF EXISTS `t_material_produce_report_9`;
CREATE TABLE `t_material_produce_report_9`  (
  `id` bigint(20) NOT NULL,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `material_production_code_auxiliary` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料产品副编码 / 产品副序列号',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '设备ID',
  `equipment_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包装报工箱号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息',
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '异常原因编码',
  `production_line_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线名称',
  `procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `production_line_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线ID',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `new_record` tinyint(1) NULL DEFAULT NULL COMMENT '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `production_date` datetime NULL DEFAULT NULL COMMENT 'äº§å“æ—¥æœŸ',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  `repaint_sign` tinyint(1) NULL DEFAULT 0 COMMENT '重绘标识，1 重绘 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE,
  INDEX `idx_t_material_produce_report_operation_time`(`operation_time`, `machine_type_id`, `report_type`) USING BTREE,
  INDEX `material_production_code_index`(`material_production_code`, `report_type`) USING BTREE,
  INDEX `INDEX_CODE_TYPE`(`material_code`, `report_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物料工序报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_product
-- ----------------------------
DROP TABLE IF EXISTS `t_material_product`;
CREATE TABLE `t_material_product`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_product_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料产品编码',
  `material_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码',
  `order_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单ID',
  `current_procedure` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '当前工序编码',
  `package_type` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '包装箱类型 / 箱号',
  `create_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT NULL,
  `update_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `update_time` datetime NULL DEFAULT NULL,
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_product_material_product_code_uindex`(`material_product_code`, `deleted`) USING BTREE,
  INDEX `INDEX_TIME`(`material_product_code`, `create_time`) USING BTREE,
  INDEX `INDEX_PACKAGE_CODE`(`package_type`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 78459377 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '物料产品表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_product_2022
-- ----------------------------
DROP TABLE IF EXISTS `t_material_product_2022`;
CREATE TABLE `t_material_product_2022`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_product_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料产品编码',
  `material_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码',
  `order_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单ID',
  `current_procedure` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '当前工序编码',
  `package_type` varchar(16) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '包装箱类型 / 箱号',
  `create_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT NULL,
  `update_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `update_time` datetime NULL DEFAULT NULL,
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_product_material_product_code_uindex`(`material_product_code`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3317645 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '物料产品表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_material_product_2023
-- ----------------------------
DROP TABLE IF EXISTS `t_material_product_2023`;
CREATE TABLE `t_material_product_2023`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_product_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料产品编码',
  `material_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码',
  `order_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单ID',
  `current_procedure` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '当前工序编码',
  `package_type` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '包装箱类型 / 箱号',
  `create_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT NULL,
  `update_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `update_time` datetime NULL DEFAULT NULL,
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_product_material_product_code_uindex`(`material_product_code`, `deleted`) USING BTREE,
  INDEX `INDEX_TIME`(`material_product_code`, `create_time`) USING BTREE,
  INDEX `INDEX_PACKAGE_CODE`(`package_type`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 24481876 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '物料产品历史表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for t_models_attendance
-- ----------------------------
DROP TABLE IF EXISTS `t_models_attendance`;
CREATE TABLE `t_models_attendance`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `attendance_id` varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '考勤编码',
  `attendance_date` date NOT NULL COMMENT '考勤日期',
  `machine_type_id` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '机种编码',
  `machine_type_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '机种名称',
  `shift` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '班次【A、B】',
  `supposed_num` int(11) NOT NULL COMMENT '应到人数',
  `actual_num` int(11) NOT NULL COMMENT '实到人数',
  `status` tinyint(4) NOT NULL COMMENT '状态【1-已审核；2-未审核】',
  `auditor` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审核人',
  `audit_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '创建人',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '修改人',
  `update_time` datetime NOT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_models_attendance_attendance_date_index`(`attendance_date`, `machine_type_id`, `shift`, `deleted`) USING BTREE,
  UNIQUE INDEX `t_models_attendance_attendance_id_deleted_uindex`(`attendance_id`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '机种每日出勤表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_non_scan_report
-- ----------------------------
DROP TABLE IF EXISTS `t_non_scan_report`;
CREATE TABLE `t_non_scan_report`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `report_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工ID',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码',
  `work_procedure_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序id',
  `work_procedure_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序code',
  `work_procedure_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序名称',
  `ok_num` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'ok数量',
  `ng_num` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'ng数量',
  `report_time` datetime NULL DEFAULT NULL COMMENT '报工时间',
  `report_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '报工人',
  `gauge_code1` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '治具编号1',
  `gauge_code2` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '治具编号2',
  `gauge_code3` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '治具编号3',
  `gauge_code4` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '治具编号4',
  `gauge_code5` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '治具编号5',
  `gauge_code6` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '治具编号6',
  `gauge_code7` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '治具编号7',
  `gauge_code8` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '治具编号8',
  `gauge_code9` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '治具编号9',
  `gauge_code10` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '治具编号10',
  `gauge_code11` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '治具编号11',
  `gauge_code12` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '治具编号12',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_material_produce_report_report_id_uindex`(`report_id`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '非扫码报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_osp
-- ----------------------------
DROP TABLE IF EXISTS `t_osp`;
CREATE TABLE `t_osp`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `order_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单编号',
  `material_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码',
  `equipment_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备编号',
  `production_line` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '产线',
  `gauge_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具编码',
  `classes` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '班次',
  `film_application_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '贴膜周转标签',
  `turnover_quantity` int(11) NULL DEFAULT NULL COMMENT '周转数量',
  `use_count` int(11) NULL DEFAULT 0 COMMENT '使用数量',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4981 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'OSP记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_package_material_check
-- ----------------------------
DROP TABLE IF EXISTS `t_package_material_check`;
CREATE TABLE `t_package_material_check`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `inner_box_label` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '内箱标签',
  `outer_box_label` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '外箱标签',
  `serial_number` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '序列号',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `update_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `order_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '订单编号',
  `material_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `custom_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '客户id',
  `custom_material_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '客户物料编码',
  `validation_result` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '验证结果(success:成功,fail：失败)',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '物料校验表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_package_records
-- ----------------------------
DROP TABLE IF EXISTS `t_package_records`;
CREATE TABLE `t_package_records`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '箱号',
  `package_capacity` int(11) NOT NULL DEFAULT 0 COMMENT '箱子容量',
  `accomplish_quantity` int(11) NULL DEFAULT 0 COMMENT '完成数量',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料号',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT NULL,
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `status` int(11) NULL DEFAULT 1 COMMENT '1:标准，2：尾箱(默认标准)',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `package_code_uindex`(`package_code`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 124403 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_package_replace
-- ----------------------------
DROP TABLE IF EXISTS `t_package_replace`;
CREATE TABLE `t_package_replace`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `package_code_old` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '老箱号',
  `package_code_new` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '新箱号',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT NULL,
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 88 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '箱号替换' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_package_transfer
-- ----------------------------
DROP TABLE IF EXISTS `t_package_transfer`;
CREATE TABLE `t_package_transfer`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `transfer_code` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '单据编号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '订单编号',
  `new_package` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '新箱号',
  `old_package` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '旧箱号',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `old_material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '旧 物料编码 / 料号',
  `new_material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '新 物料编码 / 料号',
  `status` int(11) NOT NULL DEFAULT 2 COMMENT '状态:已审核、未审核',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `transfer_code_deleted_unique`(`transfer_code`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 74687 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '箱号列表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_pda_busbar_print_record
-- ----------------------------
DROP TABLE IF EXISTS `t_pda_busbar_print_record`;
CREATE TABLE `t_pda_busbar_print_record`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `factory_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '厂内条码',
  `machine_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种',
  `custom_material_number` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户料号',
  `factory_material_number` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '厂内料号',
  `count` int(11) NULL DEFAULT NULL COMMENT '数量',
  `date` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '批次（打印的日期）',
  `bus_bar_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '内外箱条码',
  `pallet_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '栈板条码',
  `number` int(11) NULL DEFAULT NULL COMMENT '本栈板的第几箱',
  `create_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `custom_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户id',
  `serial_code` int(11) NULL DEFAULT 0 COMMENT '初始流水码',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'C022客户内外箱标签打印记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_pda_label_print_record
-- ----------------------------
DROP TABLE IF EXISTS `t_pda_label_print_record`;
CREATE TABLE `t_pda_label_print_record`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `factory_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '厂内条码',
  `custom_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户条码',
  `label_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '类型',
  `custom_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户id',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'pda标签打印记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_pda_pallet
-- ----------------------------
DROP TABLE IF EXISTS `t_pda_pallet`;
CREATE TABLE `t_pda_pallet`  (
  `pallet_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '栈板条码',
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `pallet_capacity` int(11) NULL DEFAULT 0 COMMENT '栈板容量',
  `accomplish_quantity` int(11) NULL DEFAULT 0 COMMENT '完成数量',
  `create_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `material_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料编码',
  `serial_code` int(11) NULL DEFAULT NULL COMMENT '初始流水码',
  `custom_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编码',
  `order_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单号',
  `batch` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '批次',
  `box_number` int(11) NULL DEFAULT NULL COMMENT '箱数',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_pda_pallet_un`(`pallet_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_pda_shipment_verification
-- ----------------------------
DROP TABLE IF EXISTS `t_pda_shipment_verification`;
CREATE TABLE `t_pda_shipment_verification`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `factory_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '厂内条码',
  `custom_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户条码',
  `create_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'pda出货校验表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_pda_shipping_label
-- ----------------------------
DROP TABLE IF EXISTS `t_pda_shipping_label`;
CREATE TABLE `t_pda_shipping_label`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `custom_id` varchar(225) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户id',
  `factory_code` varchar(225) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '厂内标签编码',
  `custom_code` varchar(225) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户标签编码',
  `custom_material_code` varchar(225) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户料号',
  `custom_batch_code` varchar(225) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户批次号',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `reel_code` varchar(225) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '卷盘号',
  `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '类型',
  `material_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料编码',
  `shipment_quantity` int(11) NULL DEFAULT NULL COMMENT '发货数量',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `INDEX_FACTORY`(`factory_code`) USING BTREE,
  INDEX `INDEX_REELCODE`(`reel_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 102710 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'pda出货标签追溯表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_pi_records
-- ----------------------------
DROP TABLE IF EXISTS `t_pi_records`;
CREATE TABLE `t_pi_records`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单ID',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物料编码',
  `device_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备编码',
  `gauge_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '治具编码',
  `production_line` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产线',
  `material_label` varchar(150) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '原料标签',
  `raw_material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '原料料号',
  `raw_material_batch` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '原料批次',
  `raw_material_number` double(11, 2) NULL DEFAULT NULL COMMENT '原料数量',
  `turnover_label` varchar(150) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '周转标签',
  `turnover_quantity` double(11, 2) NULL DEFAULT NULL COMMENT '周转数量',
  `used_number` double(11, 2) NULL DEFAULT NULL COMMENT '使用数量',
  `cross_order` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '是否允许跨订单 0-否，1-是',
  `pi_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT 'A' COMMENT 'pi膜类别 A-正膜，B-反膜',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `shift` varchar(5) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '班次',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6053 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '冲PI记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_picture_data
-- ----------------------------
DROP TABLE IF EXISTS `t_picture_data`;
CREATE TABLE `t_picture_data`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `image_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '图片地址',
  `plan_num` int(11) NULL DEFAULT NULL COMMENT '计划数量',
  `finish_num` int(11) NULL DEFAULT NULL COMMENT '完成数量',
  `extra_info` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_pr_work_procedure
-- ----------------------------
DROP TABLE IF EXISTS `t_pr_work_procedure`;
CREATE TABLE `t_pr_work_procedure`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `work_procedure_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工序code',
  `work_procedure_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工序名称',
  `process_code` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工艺路线编号',
  `serial_num` int(11) NOT NULL COMMENT '序号',
  `work_report` tinyint(1) NULL DEFAULT NULL COMMENT '报工：0：bu需报工 1：需报工',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `work_report_non_scan` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '非扫码报工标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 42778 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '工艺路线-工序表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_pr_wp_equipment
-- ----------------------------
DROP TABLE IF EXISTS `t_pr_wp_equipment`;
CREATE TABLE `t_pr_wp_equipment`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `equipment_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备code',
  `equipment_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备名称',
  `process_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工艺路线编号',
  `work_procedure_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '工序编号',
  `work_procedure_serial_num` int(11) NULL DEFAULT NULL COMMENT '工序序号',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 16106 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '工艺路线-工序-设备表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_pre_process_order_relation
-- ----------------------------
DROP TABLE IF EXISTS `t_pre_process_order_relation`;
CREATE TABLE `t_pre_process_order_relation`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `order_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '生产订单ID',
  `pre_process_order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '前制程订单ID',
  `cu1` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'cu1标签',
  `cu2` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'cu2标签',
  `cu3` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'cu3标签',
  `cu4` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'cu4标签',
  `cu5` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'cu5标签',
  `cu6` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'cu6标签',
  `cu7` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'cu7标签',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1921 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '后制程订单关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_process_condition_control
-- ----------------------------
DROP TABLE IF EXISTS `t_process_condition_control`;
CREATE TABLE `t_process_condition_control`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `work_procedure_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工序code',
  `work_procedure_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工序名称（管制内容）',
  `specification_value` decimal(8, 4) NULL DEFAULT NULL COMMENT '规格值（mm）',
  `tolerance` decimal(8, 4) NULL DEFAULT NULL COMMENT '公差（mm）',
  `description` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '规格说明',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4328 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '制程条件管制' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_process_condition_control_records
-- ----------------------------
DROP TABLE IF EXISTS `t_process_condition_control_records`;
CREATE TABLE `t_process_condition_control_records`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '订单ID',
  `work_procedure_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工序code',
  `work_procedure_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工序名称（管制内容）',
  `station_type` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '站别',
  `verifier` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '校验员',
  `specification_value` decimal(8, 4) NULL DEFAULT NULL COMMENT '规格值（mm）',
  `tolerance` decimal(8, 4) NULL DEFAULT NULL COMMENT '公差（mm）',
  `test_data1` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '实测数值1',
  `test_data2` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '实测数值2',
  `description` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '规格说明',
  `result` tinyint(4) NOT NULL COMMENT '判定结果【1-OK;0-NG】',
  `final_result` tinyint(4) NOT NULL COMMENT '最终判定结果【1-OK;0-NG】',
  `check_time` datetime NULL DEFAULT NULL COMMENT '校验日期',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 24732 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '制程条件管制记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_process_route
-- ----------------------------
DROP TABLE IF EXISTS `t_process_route`;
CREATE TABLE `t_process_route`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '单据编号',
  `name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工艺名称',
  `step_num` int(11) NULL DEFAULT NULL COMMENT '工序步骤数',
  `factory_code` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '工厂编号',
  `factory_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '工厂名称',
  `material_code` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '物料编号',
  `material_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '物料名称',
  `status` int(11) NOT NULL COMMENT '单据状态：1. 已审核   2. 未审核',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `check_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '审核用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `check_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `code_indexes`(`code`, `deleted`) USING BTREE,
  UNIQUE INDEX `t_process_route_material_code_deleted_uindex`(`material_code`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 176 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '工艺路线表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_product_production_records
-- ----------------------------
DROP TABLE IF EXISTS `t_product_production_records`;
CREATE TABLE `t_product_production_records`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_product_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料产品编码',
  `material_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码',
  `order_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '机种编号',
  `machine_type_name` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '机种名称',
  `start_time` datetime NULL DEFAULT NULL COMMENT '产品开始时间',
  `end_time` datetime NULL DEFAULT NULL COMMENT '产品结束时间',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `end_time_index`(`end_time`) USING BTREE,
  INDEX `material_product_code_index`(`material_product_code`) USING BTREE,
  INDEX `INDEX_MATERIAL_CODE`(`material_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 77234527 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '产品生产记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_product_production_records_2022
-- ----------------------------
DROP TABLE IF EXISTS `t_product_production_records_2022`;
CREATE TABLE `t_product_production_records_2022`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_product_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料产品编码',
  `material_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码',
  `order_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单ID',
  `machine_type_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '机种编号',
  `machine_type_name` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '机种名称',
  `start_time` datetime NULL DEFAULT NULL COMMENT '产品开始时间',
  `end_time` datetime NULL DEFAULT NULL COMMENT '产品结束时间',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `end_time_index`(`end_time`) USING BTREE,
  INDEX `material_product_code_index`(`material_product_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2644839 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '产品生产记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_production_error
-- ----------------------------
DROP TABLE IF EXISTS `t_production_error`;
CREATE TABLE `t_production_error`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `error_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '单据编码',
  `error_reason` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '异常原因',
  `status` int(11) NOT NULL COMMENT '单据状态：1. 已审核   2. 未审核',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新用户',
  `check_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审核用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `check_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 352 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '生产异常原因表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_production_kanban
-- ----------------------------
DROP TABLE IF EXISTS `t_production_kanban`;
CREATE TABLE `t_production_kanban`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `kanban_id` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '看板ID',
  `machine_type_id` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '机种编码',
  `machine_type_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '机种名称',
  `kanban_date` date NOT NULL COMMENT '看板日期（对应考勤日期）',
  `statistics_start_time` datetime NOT NULL COMMENT '统计开始时间',
  `statistics_end_time` datetime NOT NULL COMMENT '统计结束时间',
  `shift_a_start_time` datetime NOT NULL COMMENT 'A班开始时间',
  `shift_a_end_time` datetime NOT NULL COMMENT 'A班结束时间',
  `shift_b_start_time` datetime NOT NULL COMMENT 'B班开始时间',
  `shift_b_end_time` datetime NOT NULL COMMENT 'B班结束时间',
  `production_line_schedule` json NULL COMMENT '产线产出明细配置【产线排班】',
  `production_line_statistics_time` json NULL COMMENT '产线时间配置【产线统计时间区间】',
  `equipment_output` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '设备产出明细选择设备列表【存储设备编码，以 , 分隔】',
  `equipment_yield_warning` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '不良预警选择设备列表【存储设备编码列表，以 , 分隔】',
  `equipment_ng_trend` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '设备不良(ng)趋势【存储设备编码列表，以 , 分隔】',
  `produce_output_trend` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '工序产量趋势【存储工序编码列表，以 , 分隔】',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '创建人',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '更新人',
  `update_time` datetime NOT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL,
  `produce_ng_yield` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_production_kanban_kanban_id_uindex`(`kanban_id`) USING BTREE,
  UNIQUE INDEX `t_production_kanban_kanban_date`(`kanban_date`, `machine_type_id`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '生产看板配置表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_production_line
-- ----------------------------
DROP TABLE IF EXISTS `t_production_line`;
CREATE TABLE `t_production_line`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `production_line_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '产线编号',
  `machine_type_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '车间名称',
  `status` int(11) NOT NULL DEFAULT 2 COMMENT '状态:已审核、未审核',
  `remark` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  `approval_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '审批人',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `approval_time` datetime NULL DEFAULT NULL COMMENT '审批时间',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `production_line_id`(`production_line_id`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 122 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '产线' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_production_order
-- ----------------------------
DROP TABLE IF EXISTS `t_production_order`;
CREATE TABLE `t_production_order`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `order_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单编号',
  `parent_order_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '母订单编号',
  `certificate_time` datetime NOT NULL COMMENT '凭证日期',
  `status` int(11) NOT NULL DEFAULT 2 COMMENT '状态',
  `close_status` int(11) NOT NULL DEFAULT 3 COMMENT '结案状态1. 手动结案   2. 自动结案  3.未结案',
  `machine_type_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '机种编号',
  `machine_type_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '机种名称',
  `material_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '材料编号',
  `material_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '材料名称',
  `work_center_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '工作中心名称',
  `planned_quantity` int(11) NOT NULL COMMENT '计划数量',
  `accomplish_quantity` int(11) NULL DEFAULT 0 COMMENT '完成数量',
  `unit` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '单位',
  `process_details` json NULL COMMENT '工艺路线详情',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `process_route_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '工艺路线编号',
  `order_type` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '2' COMMENT '订单类别(1-NPI；2-量产)',
  `relaxation_quantity` int(11) NULL DEFAULT 0 COMMENT '放宽量',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_production_order_pk`(`order_id`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2937 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_production_order_detail
-- ----------------------------
DROP TABLE IF EXISTS `t_production_order_detail`;
CREATE TABLE `t_production_order_detail`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `order_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单ID',
  `procedure_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工序编码',
  `procedure_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工序名称',
  `planned_quantity` int(11) NOT NULL DEFAULT 0 COMMENT '计划数量',
  `ng_quantity` int(11) NULL DEFAULT 0,
  `ok_quantity` int(11) NULL DEFAULT 0,
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint(4) NULL DEFAULT NULL COMMENT '删除标识',
  `work_report` tinyint(1) NOT NULL COMMENT '报工：0：需报工 1：不需报工',
  `work_report_non_scan` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '非扫码报工标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `order_produce_code_index`(`order_id`, `procedure_code`, `ok_quantity`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 25503 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '订单产品明细表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_pull_control_rule
-- ----------------------------
DROP TABLE IF EXISTS `t_pull_control_rule`;
CREATE TABLE `t_pull_control_rule`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `produce` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '制造站别/工序',
  `produce_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '制造站别/工序编码',
  `standard` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '拉力标准',
  `standard_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '标准名称',
  `norms` double(8, 4) NOT NULL COMMENT '规格',
  `norms_upper_limit` double(8, 4) NOT NULL COMMENT '规格上限',
  `norms_core` double(8, 4) NOT NULL COMMENT '规格中心',
  `norms_lower_limit` double(8, 4) NOT NULL COMMENT '规格下限',
  `production_unit` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '生产单位',
  `machine_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机器编号',
  `inspector` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '检验员',
  `sampling_quantity` int(11) NOT NULL COMMENT '抽样数量',
  `point_number` int(11) NULL DEFAULT NULL COMMENT '点位数',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uniqueKey`(`material_code`, `produce`, `standard_name`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 60 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '拉力管控规则表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_pull_test_data
-- ----------------------------
DROP TABLE IF EXISTS `t_pull_test_data`;
CREATE TABLE `t_pull_test_data`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `produce` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '制造站别/工序',
  `produce_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '制造站别/工序编码',
  `standard` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '拉力标准',
  `standard_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '标准名称',
  `norms` double(8, 4) NOT NULL COMMENT '规格',
  `norms_upper_limit` double(8, 4) NOT NULL COMMENT '规格上限',
  `norms_core` double(8, 4) NOT NULL COMMENT '规格中心',
  `norms_lower_limit` double(8, 4) NOT NULL COMMENT '规格下限',
  `production_unit` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '生产单位',
  `machine_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机器编号',
  `inspector` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '检验员',
  `sampling_quantity` int(11) NOT NULL COMMENT '抽样数量',
  `point_number` int(11) NULL DEFAULT NULL COMMENT '点位数',
  `test_value` double(8, 4) NOT NULL COMMENT '测试值',
  `max_value` double(8, 4) NOT NULL COMMENT '最大值',
  `min_value` double(8, 4) NOT NULL COMMENT '最小值',
  `sum_value` double(10, 4) NOT NULL COMMENT '求和值',
  `average_value` double(8, 4) NOT NULL COMMENT '平均值',
  `r_value` double(8, 4) NOT NULL COMMENT '最大值与最小值的差值',
  `date_str` date NULL DEFAULT NULL COMMENT '日期',
  `time_str` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '时间',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `category` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '类别',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3776 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '拉力测试数据表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_punch_shape
-- ----------------------------
DROP TABLE IF EXISTS `t_punch_shape`;
CREATE TABLE `t_punch_shape`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `order_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单编号',
  `material_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码',
  `equipment_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备编号',
  `production_line` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '产线',
  `gauge_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具编码',
  `classes` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '班次',
  `film_application_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '贴膜周转标签',
  `turnover_quantity` int(11) NULL DEFAULT NULL COMMENT '周转数量',
  `use_count` int(11) NULL DEFAULT 0 COMMENT '使用数量',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4955 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '冲外形记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_report_lock
-- ----------------------------
DROP TABLE IF EXISTS `t_report_lock`;
CREATE TABLE `t_report_lock`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '序列号',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `INDEX_MATERIAL_CODE`(`material_production_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1954800332010422274 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '报工锁定表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_scan_code_report
-- ----------------------------
DROP TABLE IF EXISTS `t_scan_code_report`;
CREATE TABLE `t_scan_code_report`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码',
  `material_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料名称',
  `material_production_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产品序列号',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '箱号',
  `package_capacity` int(11) NOT NULL COMMENT '箱子容量',
  `package_time` datetime NULL DEFAULT NULL COMMENT '包装时间',
  `custom_id` varchar(8) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '客户ID',
  `order_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工单号',
  `package_number` varchar(25) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '箱号流水',
  `unbind_sign` tinyint(1) NULL DEFAULT 0 COMMENT '解绑标识，1 解绑 0 正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_scan_code_report_un`(`deleted`, `material_production_code`, `operation_time`, `package_code`) USING BTREE,
  INDEX `INDEX_PACKAGE_CODE`(`package_code`, `deleted`, `material_production_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1952253908689457154 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '扫码报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_scan_package_records
-- ----------------------------
DROP TABLE IF EXISTS `t_scan_package_records`;
CREATE TABLE `t_scan_package_records`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `package_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '箱号',
  `package_capacity` int(11) NOT NULL COMMENT '箱子容量',
  `accomplish_quantity` int(11) NULL DEFAULT 0 COMMENT '完成数量',
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '物料号',
  `operation_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT NULL,
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `package_number` varchar(25) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '箱号流水',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_scan_package_records_un`(`package_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2497 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '扫码报工箱号表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_serial_number_marking
-- ----------------------------
DROP TABLE IF EXISTS `t_serial_number_marking`;
CREATE TABLE `t_serial_number_marking`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `serial_number` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '序列号',
  `plain_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '明码',
  `order_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单编号',
  `material_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码',
  `product_time` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生产日期',
  `line_class` varchar(5) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生产线体班别',
  `status` int(11) NOT NULL DEFAULT 0 COMMENT '状态(0:未生效，1：已生效)',
  `machine_type_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种代码',
  `bus_bar_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'BusBar厂商代码',
  `flex_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'Flex厂商代码',
  `tco_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'Tco厂商代码',
  `rev_information` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'Rev信息',
  `time_stamp` bigint(20) NULL DEFAULT NULL COMMENT '时间戳用来排序',
  `serial_number_digit` int(11) NULL DEFAULT NULL COMMENT '流水号位数',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_serial_number_marking_un`(`serial_number`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 352 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '序列号喷码记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_serial_number_marking_config
-- ----------------------------
DROP TABLE IF EXISTS `t_serial_number_marking_config`;
CREATE TABLE `t_serial_number_marking_config`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码',
  `plain_code_pre` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '明码前缀',
  `category` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '类别：1--一行明码(固定英文+年月日)；2--两行明码(固定英文;年月日)；3--两行明码(YB+年;月日)',
  `product_time` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生产日期(类型有yyMMdd、yMMdd、ywwd)',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '喷码配置表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_serial_number_rule
-- ----------------------------
DROP TABLE IF EXISTS `t_serial_number_rule`;
CREATE TABLE `t_serial_number_rule`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码',
  `material_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料名称',
  `rule` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '编码规则',
  `code_index` int(11) NOT NULL COMMENT '索引',
  `digit` int(11) NOT NULL COMMENT '条码位数',
  `machine_type_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机种代码',
  `bus_bar_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'BusBar厂商代码',
  `flex_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'Flex厂商代码',
  `tco_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'Tco厂商代码',
  `rev_information` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'Rev信息',
  `product_time` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生产日期(类型有yyMMdd、yMMdd、ywwd)',
  `line_class` varchar(5) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生产线体班别',
  `serial_number_digit` int(11) NULL DEFAULT NULL COMMENT '流水号位数',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `encoding_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '编码顺序/种类',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_serial_number_rule_un`(`material_code`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 170 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '序列号编码规则表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_shift_schedule
-- ----------------------------
DROP TABLE IF EXISTS `t_shift_schedule`;
CREATE TABLE `t_shift_schedule`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '班次编码',
  `name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '班次名称',
  `start_time` time NULL DEFAULT NULL COMMENT '开始时间',
  `end_time` time NULL DEFAULT NULL COMMENT '结束时间',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `code_indexes`(`code`, `deleted`) USING BTREE COMMENT '单据编号唯一'
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '班次表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_shifts
-- ----------------------------
DROP TABLE IF EXISTS `t_shifts`;
CREATE TABLE `t_shifts`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `shift_date` date NULL DEFAULT NULL COMMENT '日期',
  `shift_category` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '排班类型 (\'marking\' 表示喷码排班，\'product\' 表示生产排班)',
  `shift_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '班次类型 (\'day\' 表示白班，\'night\' 表示夜班)',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `material_code` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '料号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3471 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '排班信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_shutdown_clean_material
-- ----------------------------
DROP TABLE IF EXISTS `t_shutdown_clean_material`;
CREATE TABLE `t_shutdown_clean_material`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `production_line_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '产线名称',
  `equipment_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备名称',
  `finished_product_material_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '成品料号',
  `shipment_item_no` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'TCO料号',
  `shutdown_duration` int(11) NOT NULL COMMENT '停机时长',
  `create_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `start_time` datetime NULL DEFAULT NULL COMMENT '停机开始时间',
  `end_time` datetime NULL DEFAULT NULL COMMENT '停机结束时间',
  `production_line_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '产线编号',
  `equipment_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4485 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '停机清料表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_shutdown_clean_material_equipment
-- ----------------------------
DROP TABLE IF EXISTS `t_shutdown_clean_material_equipment`;
CREATE TABLE `t_shutdown_clean_material_equipment`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `equipment_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备名称',
  `equipment_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备id',
  `start_time` datetime NULL DEFAULT NULL COMMENT '停机开始时间',
  `end_time` datetime NULL DEFAULT NULL COMMENT '停机结束时间',
  `status` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '停机状态（1：是，0：否）',
  `create_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 33 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '设备停机状态表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_size_control_rule
-- ----------------------------
DROP TABLE IF EXISTS `t_size_control_rule`;
CREATE TABLE `t_size_control_rule`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `produce` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '制造站别/工序',
  `produce_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '制造站别/工序编码',
  `standard` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '尺寸标准',
  `norms` double(8, 4) NOT NULL COMMENT '规格',
  `norms_upper_limit` double(8, 4) NOT NULL COMMENT '规格上限',
  `norms_core` double(8, 4) NOT NULL COMMENT '规格中心',
  `norms_lower_limit` double(8, 4) NOT NULL COMMENT '规格下限',
  `production_unit` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '生产单位',
  `machine_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机器编号',
  `inspector` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '检验员',
  `sampling_quantity` int(11) NOT NULL COMMENT '抽样数量',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_size_control_rule_un`(`material_code`, `produce`, `standard`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4238 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '尺寸管控规则表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_size_test_data
-- ----------------------------
DROP TABLE IF EXISTS `t_size_test_data`;
CREATE TABLE `t_size_test_data`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `produce` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '制造站别/工序',
  `produce_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '制造站别/工序编码',
  `standard` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '尺寸标准',
  `norms` double(8, 4) NOT NULL COMMENT '规格',
  `norms_upper_limit` double(8, 4) NOT NULL COMMENT '规格上限',
  `norms_core` double(8, 4) NOT NULL COMMENT '规格中心',
  `norms_lower_limit` double(8, 4) NOT NULL COMMENT '规格下限',
  `production_unit` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '生产单位',
  `machine_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机器编号',
  `inspector` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '检验员',
  `sampling_quantity` int(11) NOT NULL COMMENT '抽样数量',
  `test_value` double(8, 4) NOT NULL COMMENT '测试值',
  `max_value` double(8, 4) NOT NULL COMMENT '最大值',
  `min_value` double(8, 4) NOT NULL COMMENT '最小值',
  `sum_value` double(10, 4) NOT NULL COMMENT '求和值',
  `average_value` double(8, 4) NOT NULL COMMENT '平均值',
  `r_value` double(8, 4) NOT NULL COMMENT '最大值与最小值的差值',
  `date_str` date NULL DEFAULT NULL COMMENT '日期',
  `time_str` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '时间',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `category` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '类别',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1160823 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '尺寸测试数据表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_solder_pad_material_point
-- ----------------------------
DROP TABLE IF EXISTS `t_solder_pad_material_point`;
CREATE TABLE `t_solder_pad_material_point`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
  `operation_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
  `point_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '点位',
  `extra_info` varchar(2048) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '额外信息(点位信息、结果、图片路径)',
  `report_count` int(11) NULL DEFAULT NULL COMMENT '报工总次数',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `t_solder_pad_material_point_material_production_code_IDX`(`material_production_code`, `point_id`, `operation_type`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 31598319 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '焊盘校验序列号点位报工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_station_yield_warning
-- ----------------------------
DROP TABLE IF EXISTS `t_station_yield_warning`;
CREATE TABLE `t_station_yield_warning`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `warning_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '预警id',
  `station_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '报工工站',
  `statistics_time` date NULL DEFAULT NULL COMMENT '统计时间',
  `current_ok_count` int(11) NULL DEFAULT NULL COMMENT '当前ok数量',
  `current_ng_count` int(11) NULL DEFAULT NULL COMMENT '当前ng数量',
  `defect_rate` double NULL DEFAULT NULL COMMENT '不良率',
  `report_type` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '报工类型',
  `update_time` datetime NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_station_yield_un`(`warning_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1904 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '工站良率表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_sys_permission
-- ----------------------------
DROP TABLE IF EXISTS `t_sys_permission`;
CREATE TABLE `t_sys_permission`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `permission_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `parent_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '父权限ID',
  `name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '权限名称',
  `type` varchar(4) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '权限类型【 0 - 目录；1 - 菜单 ；2 - 按钮 ；3 - 链接 】',
  `identification` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '权限标识，可用于判断前端按钮展示功能',
  `path` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '请求路径',
  `sequence` int(11) NULL DEFAULT NULL COMMENT '顺序，用于前端展示',
  `enable_state` tinyint(4) NOT NULL DEFAULT 1 COMMENT '启用状态【1-启用；0-未启用】',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `permission_id`(`permission_id`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 403 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '权限表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_sys_permission_copy1
-- ----------------------------
DROP TABLE IF EXISTS `t_sys_permission_copy1`;
CREATE TABLE `t_sys_permission_copy1`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `permission_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `parent_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '父权限ID',
  `name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '权限名称',
  `type` varchar(4) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '权限类型【 0 - 目录；1 - 菜单 ；2 - 按钮 ；3 - 链接 】',
  `identification` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '权限标识，可用于判断前端按钮展示功能',
  `path` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '请求路径',
  `sequence` int(11) NULL DEFAULT NULL COMMENT '顺序，用于前端展示',
  `enable_state` tinyint(4) NOT NULL DEFAULT 1 COMMENT '启用状态【1-启用；0-未启用】',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `permission_id`(`permission_id`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 330 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '权限表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_sys_role
-- ----------------------------
DROP TABLE IF EXISTS `t_sys_role`;
CREATE TABLE `t_sys_role`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `role_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '角色ID',
  `name` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '角色名称',
  `description` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '角色描述',
  `enable_state` tinyint(4) NOT NULL DEFAULT 1 COMMENT '启用状态【1-启用；0-未启用】',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` tinyint(4) NULL DEFAULT 0 COMMENT '删除标识',
  `type` int(11) NULL DEFAULT 1,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_role_role_id_uindex`(`role_id`) USING BTREE,
  UNIQUE INDEX `role_id`(`role_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 143 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '角色表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_sys_role_permission
-- ----------------------------
DROP TABLE IF EXISTS `t_sys_role_permission`;
CREATE TABLE `t_sys_role_permission`  (
  `permission_id` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `role_id` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_sys_sequence
-- ----------------------------
DROP TABLE IF EXISTS `t_sys_sequence`;
CREATE TABLE `t_sys_sequence`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(150) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '序列号名称',
  `value` bigint(20) NOT NULL DEFAULT 0,
  `update_time` datetime NOT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `shard_sequence_name_uindex`(`name`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 42707 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_sys_user
-- ----------------------------
DROP TABLE IF EXISTS `t_sys_user`;
CREATE TABLE `t_sys_user`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户编号',
  `nickname` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '姓名',
  `password` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码',
  `phone` varchar(11) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '手机号',
  `status` int(11) NOT NULL DEFAULT 1 COMMENT '审核状态',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `operation_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '操作时间',
  `email` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户邮箱',
  `locked` tinyint(1) NULL DEFAULT 0 COMMENT '锁定状态',
  `login_attempts` int(11) NULL DEFAULT 0 COMMENT '登录错误次数',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `phone`(`phone`, `deleted`) USING BTREE,
  INDEX `INDEX_USERID`(`user_id`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2827 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `t_sys_user_role`;
CREATE TABLE `t_sys_user_role`  (
  `user_id` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户编号',
  `role_id` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '角色编号'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_target_yield
-- ----------------------------
DROP TABLE IF EXISTS `t_target_yield`;
CREATE TABLE `t_target_yield`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `yield_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '单据编码',
  `attendance_date` date NOT NULL COMMENT '考勤日期',
  `status` int(11) NOT NULL COMMENT '单据状态：1. 已审核   2. 未审核',
  `machine_type_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '机种id',
  `machine_type_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '机种名称',
  `shift` varchar(5) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT 'A-白班，B-夜班',
  `target_yield` int(11) NOT NULL COMMENT '目标产量',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新用户',
  `check_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审核用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `check_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `date_yield_uindex`(`attendance_date`, `machine_type_id`, `shift`) USING BTREE COMMENT '日产量唯一索引'
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '目标产量表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_tco_factory_label
-- ----------------------------
DROP TABLE IF EXISTS `t_tco_factory_label`;
CREATE TABLE `t_tco_factory_label`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `factory_material_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '厂内料号',
  `machine_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '机种',
  `count` int(11) NOT NULL COMMENT '数量',
  `production_line` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '线别',
  `classes` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '班别',
  `print_time` date NOT NULL COMMENT '打印日期',
  `full_inspection` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '全检',
  `visual_inspection` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '目检',
  `gng` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'GNG',
  `package_code` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '包装箱号',
  `create_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `equipment_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备编号',
  `dc` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'DC',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_tco_factory_label_un`(`package_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 59363 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'tco厂内标签打印记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_tco_feeding
-- ----------------------------
DROP TABLE IF EXISTS `t_tco_feeding`;
CREATE TABLE `t_tco_feeding`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '原材料批次号',
  `create_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人/投料人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间/投料时间',
  `update_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `add_time` date NULL DEFAULT NULL COMMENT '与标签打印的add_time关联',
  `finished_product_material_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '成品料号',
  `shipment_item_no` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '料号',
  `model` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '型号',
  `production_line` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '产线',
  `classes` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '班次',
  `count` int(11) NULL DEFAULT NULL COMMENT '领料数',
  `confirm_time` datetime NULL DEFAULT NULL COMMENT '确认时间',
  `confirm_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '确认人',
  `confirm_status` int(11) NULL DEFAULT NULL COMMENT '确认状态',
  `order_quantity` int(11) NULL DEFAULT NULL COMMENT '订单数量',
  `order_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单编码',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = 'Tco投料' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_tco_gauge
-- ----------------------------
DROP TABLE IF EXISTS `t_tco_gauge`;
CREATE TABLE `t_tco_gauge`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `gauge_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具编号',
  `gauge_name` varchar(60) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具名称',
  `gauge_status` int(11) NOT NULL DEFAULT 1 COMMENT '治具状态：1 正常 2 保养中',
  `status` int(11) NOT NULL DEFAULT 2 COMMENT '单据状态:已审核、未审核',
  `maintain_cycle` bigint(20) NULL DEFAULT 0 COMMENT '保养周期',
  `estimate_maintain_count` bigint(20) NULL DEFAULT 0 COMMENT '预估下次保养次数',
  `last_maintain_count` bigint(20) NULL DEFAULT 0 COMMENT '上次保养次数',
  `use_count` bigint(20) NULL DEFAULT 0 COMMENT '使用次数',
  `surplus_use_count` bigint(20) NULL DEFAULT 0 COMMENT '预估剩余使用次数',
  `remark` varchar(60) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `gauge_code_deleted_unique`(`gauge_code`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '焊接治具' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_tco_gauge_machine
-- ----------------------------
DROP TABLE IF EXISTS `t_tco_gauge_machine`;
CREATE TABLE `t_tco_gauge_machine`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `gauge_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具编号',
  `gauge_name` varchar(60) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具名称',
  `machine_type_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '机种名称',
  `create_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2295 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'TCO治具与机种关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_tco_gauge_upkeep
-- ----------------------------
DROP TABLE IF EXISTS `t_tco_gauge_upkeep`;
CREATE TABLE `t_tco_gauge_upkeep`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `gauge_code` varchar(60) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具编号',
  `use_count` bigint(20) NULL DEFAULT NULL COMMENT '当前开始保养时、治具使用次数',
  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `start_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `end_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '治具记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_tco_resistance
-- ----------------------------
DROP TABLE IF EXISTS `t_tco_resistance`;
CREATE TABLE `t_tco_resistance`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `machine_type_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '机种主键id',
  `machine_type_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '机种名称',
  `resistance_upper_limit` double(7, 2) NOT NULL COMMENT '电阻上限',
  `status` int(11) NOT NULL DEFAULT 2 COMMENT '单据状态:已审核、未审核',
  `resistance_lower_limit` double(7, 2) NOT NULL COMMENT '电阻下限',
  `create_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4547 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'TCO电测阻值规则' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_temp
-- ----------------------------
DROP TABLE IF EXISTS `t_temp`;
CREATE TABLE `t_temp`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `material_product_code_old` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `material_product_code_new` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2382 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_temp_0927
-- ----------------------------
DROP TABLE IF EXISTS `t_temp_0927`;
CREATE TABLE `t_temp_0927`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `order_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `material_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `material_product_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `INDEX_CODE`(`material_product_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 153574 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_torsion_control_rule
-- ----------------------------
DROP TABLE IF EXISTS `t_torsion_control_rule`;
CREATE TABLE `t_torsion_control_rule`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `produce` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '制造站别/工序',
  `produce_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '制造站别/工序编码',
  `standard` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '扭力标准',
  `norms` double(8, 4) NOT NULL COMMENT '规格',
  `norms_upper_limit` double(8, 4) NOT NULL COMMENT '规格上限',
  `norms_core` double(8, 4) NOT NULL COMMENT '规格中心',
  `norms_lower_limit` double(8, 4) NOT NULL COMMENT '规格下限',
  `production_unit` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '生产单位',
  `machine_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机器编号',
  `inspector` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '检验员',
  `sampling_quantity` int(11) NOT NULL COMMENT '抽样数量',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_size_control_rule_un`(`material_code`, `produce`, `standard`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 38 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '扭力管控规则表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_torsion_test_data
-- ----------------------------
DROP TABLE IF EXISTS `t_torsion_test_data`;
CREATE TABLE `t_torsion_test_data`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物料编码 / 料号',
  `produce` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '制造站别/工序',
  `produce_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '制造站别/工序编码',
  `standard` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '扭力标准',
  `tco_dc` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'TCO DC',
  `norms` double(8, 4) NOT NULL COMMENT '规格',
  `norms_upper_limit` double(8, 4) NOT NULL COMMENT '规格上限',
  `norms_core` double(8, 4) NOT NULL COMMENT '规格中心',
  `norms_lower_limit` double(8, 4) NOT NULL COMMENT '规格下限',
  `production_unit` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '生产单位',
  `machine_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机器编号',
  `inspector` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '检验员',
  `sampling_quantity` int(11) NOT NULL COMMENT '抽样数量',
  `test_value` double(8, 4) NOT NULL COMMENT '测试值',
  `max_value` double(8, 4) NOT NULL COMMENT '最大值',
  `min_value` double(8, 4) NOT NULL COMMENT '最小值',
  `sum_value` double(10, 4) NOT NULL COMMENT '求和值',
  `average_value` double(8, 4) NOT NULL COMMENT '平均值',
  `r_value` double(8, 4) NOT NULL COMMENT '最大值与最小值的差值',
  `date_str` date NULL DEFAULT NULL COMMENT '日期',
  `time_str` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '时间',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `category` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '类别',
  `classes` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '班别',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '扭力测试数据表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_uac_log
-- ----------------------------
DROP TABLE IF EXISTS `t_uac_log`;
CREATE TABLE `t_uac_log`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `log_type` varchar(2) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '日志类型',
  `log_name` varchar(8) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '日志操作名称',
  `ip` varchar(16) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '客户端IP',
  `request_data` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '请求参数',
  `request_url` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '请求链接',
  `result` tinyint(4) NOT NULL COMMENT '结果',
  `response_data` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '返回结果',
  `error_message` varchar(2048) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '异常描述',
  `error_stack` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '异常堆栈信息',
  `class_name` varchar(256) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '执行类名',
  `method_name` varchar(256) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '执行方法名',
  `start_time` datetime NOT NULL,
  `end_time` datetime NOT NULL,
  `cost_millis` int(11) NOT NULL,
  `user_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '登录用户ID',
  `username` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '登录用户姓名',
  `user_info` varchar(2048) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1416892 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '日志表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for t_upload_file
-- ----------------------------
DROP TABLE IF EXISTS `t_upload_file`;
CREATE TABLE `t_upload_file`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `file_name` varchar(48) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '文件名称',
  `original_file_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '原文件名称',
  `file_address` varchar(84) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '文件链接',
  `status` tinyint(4) NOT NULL COMMENT '文件状态【1-临时文件；2-永久文件】',
  `create_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '创建人',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NOT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '上传文件表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_verify_rule
-- ----------------------------
DROP TABLE IF EXISTS `t_verify_rule`;
CREATE TABLE `t_verify_rule`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `type` varchar(16) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '料号',
  `flag` varchar(16) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '标记',
  `subscript` int(2) NOT NULL COMMENT '索引',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 160 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '序列号编码规则表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for t_warning_config
-- ----------------------------
DROP TABLE IF EXISTS `t_warning_config`;
CREATE TABLE `t_warning_config`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `warning_time_interval` int(11) NOT NULL COMMENT '预警时间间隔',
  `warning_low_limit` int(11) NOT NULL COMMENT '预警数量下限',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 40 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '预警配置表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_warning_day_statistics
-- ----------------------------
DROP TABLE IF EXISTS `t_warning_day_statistics`;
CREATE TABLE `t_warning_day_statistics`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工序名称',
  `machine_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `machine_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '机种名称',
  `warning_ng_value` double NULL DEFAULT NULL COMMENT '不良率值',
  `ok_number` int(11) NULL DEFAULT NULL COMMENT '良品数',
  `ng_number` int(11) NULL DEFAULT NULL COMMENT '不良数',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `warning_count` int(11) NULL DEFAULT NULL COMMENT '预警次数',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7697 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '良率预警每日统计表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_warning_email
-- ----------------------------
DROP TABLE IF EXISTS `t_warning_email`;
CREATE TABLE `t_warning_email`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `email_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '被通知人姓名',
  `email` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '邮箱',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '通知类别 1-预警 2-工时',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 72 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '预警邮件通知人信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_warning_permissions
-- ----------------------------
DROP TABLE IF EXISTS `t_warning_permissions`;
CREATE TABLE `t_warning_permissions`  (
  `id` int(11) NOT NULL,
  `user_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '用户id',
  `user_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '用户姓名',
  `permissions` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '权限1.模治具预警\n2.工序良率预警\n3.良率预警趋势图\n',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` tinyint(4) NULL DEFAULT 0 COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '预警权限表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_warning_statistics
-- ----------------------------
DROP TABLE IF EXISTS `t_warning_statistics`;
CREATE TABLE `t_warning_statistics`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '工序编码',
  `name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工序名称',
  `machine_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '机种编码',
  `machine_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '机种名称',
  `low_limit` int(11) NULL DEFAULT NULL COMMENT '良率预警值下限',
  `warning_value` double NULL DEFAULT NULL COMMENT '良率值',
  `ok_number` int(11) NULL DEFAULT NULL COMMENT '良品数',
  `ng_number` int(11) NULL DEFAULT NULL COMMENT '不良数',
  `is_warning` int(11) NULL DEFAULT NULL COMMENT '是否预警：1. 是   2. 否',
  `value_period` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '取值时间段',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 188971 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '预警统计表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_weld_before_report
-- ----------------------------
DROP TABLE IF EXISTS `t_weld_before_report`;
CREATE TABLE `t_weld_before_report`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `material_production_code` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `order_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单编号',
  `material_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '物料名称',
  `material_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编号',
  `gauge_code` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '治具编号',
  `gauge_name` varchar(60) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '治具名称',
  `point_info` int(2) NULL DEFAULT NULL COMMENT '点位信息',
  `equipment_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备编号',
  `equipment_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设备名称',
  `tco_lot` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '原材料批次号',
  `position` varchar(16) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '摆放位置',
  `points_num` int(2) NULL DEFAULT NULL COMMENT '总点位数',
  `operation_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `INDEX_CODE`(`material_production_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 222172 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '3514线焊接前报工明细表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_weld_report
-- ----------------------------
DROP TABLE IF EXISTS `t_weld_report`;
CREATE TABLE `t_weld_report`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `report_id` varchar(16) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '物料工序报工ID',
  `material_production_code` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `procedure_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工序编码',
  `order_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单编号',
  `material_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料名称',
  `material_code` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编号',
  `equipment_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备编号',
  `equipment_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备名称',
  `result` tinyint(4) NOT NULL COMMENT '报工结果',
  `report_type` varchar(4) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '报工类型',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` tinyint(4) NULL DEFAULT NULL COMMENT '删除标识',
  `operation_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '操作人',
  `operation_time` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '操作时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_weld_rework
-- ----------------------------
DROP TABLE IF EXISTS `t_weld_rework`;
CREATE TABLE `t_weld_rework`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `material_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料编码',
  `material_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '物料名称',
  `replace_dot` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '替换点位',
  `replace_dc` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '替换DC',
  `material_production_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产品序列号',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_weld_rework_un`(`material_production_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1747196587020369923 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '焊接返工表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_work_procedure
-- ----------------------------
DROP TABLE IF EXISTS `t_work_procedure`;
CREATE TABLE `t_work_procedure`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '单据编号',
  `name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工序名称',
  `status` int(11) NOT NULL COMMENT '单据状态：1. 已审核   2. 未审核',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '更新用户',
  `check_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '审核用户',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `check_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  `warning_procedure` int(11) NULL DEFAULT NULL COMMENT '预警工序：1. 是   2. 否',
  `low_limit` double NULL DEFAULT NULL COMMENT '良率下限(%)',
  `calculate_re_judgment` int(11) NULL DEFAULT NULL COMMENT '是否计算复判:1. 是   2. 否',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `t_work_procedure_code_uindex`(`code`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 672 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '工序表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_workshop
-- ----------------------------
DROP TABLE IF EXISTS `t_workshop`;
CREATE TABLE `t_workshop`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '车间名称',
  `workshop_id` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '车间编号',
  `factory_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工厂编号',
  `factory_name` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工厂名称',
  `status` int(11) NOT NULL DEFAULT 2 COMMENT '状态:已审核、未审核',
  `remark` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  `approval_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '审批人',
  `create_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '修改人',
  `approval_time` datetime NULL DEFAULT NULL COMMENT '审批时间',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `workshop_id`(`workshop_id`, `deleted`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '车间' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_yield_warn_detail
-- ----------------------------
DROP TABLE IF EXISTS `t_yield_warn_detail`;
CREATE TABLE `t_yield_warn_detail`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `warn_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '预警编码',
  `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
  `equipment_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '设备ID',
  `gauge_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '治具ID',
  `result` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '报工结果 1-OK 2-NG',
  `report_time` datetime NULL DEFAULT NULL COMMENT '报工时间',
  `create_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_user` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime NULL DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11949100 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '良率预警明细表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Procedure structure for sp_generate_shifts
-- ----------------------------
DROP PROCEDURE IF EXISTS `sp_generate_shifts`;
delimiter ;;
CREATE PROCEDURE `sp_generate_shifts`(IN `p_year` INT, -- 输入年份
    IN `p_month` INT)
BEGIN
    DECLARE v_start_date DATE;
    DECLARE v_end_date DATE;
    DECLARE v_current_date DATE;
    DECLARE v_count INT DEFAULT 0;

    -- 获取该月的第一天和最后一天
    SET v_start_date = STR_TO_DATE(CONCAT(p_year, '-', p_month, '-01'), '%Y-%m-%d');
    SET v_end_date = LAST_DAY(v_start_date);

    -- 检查当前月份是否已有排班记录
    SELECT COUNT(*) INTO v_count
    FROM t_shifts
    WHERE YEAR(shift_date) = p_year AND MONTH(shift_date) = p_month;

    -- 如果没有记录则生成数据
    IF v_count = 0 THEN
        SET v_current_date = v_start_date;

        -- 循环遍历该月的每一天
        WHILE v_current_date <= v_end_date DO

            INSERT INTO t_shifts (shift_date, shift_category, create_time, update_time)
			VALUES
    			(v_current_date, 'marking', NOW(), NOW()),
    			(v_current_date, 'product', NOW(), NOW());


            -- 处理下一个日期
            SET v_current_date = v_current_date + INTERVAL 1 DAY;

        END WHILE;

       
    END IF;

END
;;
delimiter ;

-- ----------------------------
-- Triggers structure for table t_equipment
-- ----------------------------
DROP TRIGGER IF EXISTS `update_maintain_status`;
delimiter ;;
CREATE TRIGGER `update_maintain_status` BEFORE UPDATE ON `t_equipment` FOR EACH ROW BEGIN
    IF NEW.use_count = NEW.maintain_cycle THEN
        SET NEW.maintain_status = '1'; -- 自动更新状态为1
    END IF;
END
;;
delimiter ;

SET FOREIGN_KEY_CHECKS = 1;
