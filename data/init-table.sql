-- MySQL dump 10.13  Distrib 8.0.27, for Win64 (x86_64)
--
-- Host: 192.168.200.12    Database: mes
-- ------------------------------------------------------
-- Server version	5.7.35-log

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `fm_import_export_task`
--

DROP TABLE IF EXISTS `fm_import_export_task`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `fm_import_export_task` (
                                         `id` int(11) NOT NULL AUTO_INCREMENT,
                                         `fm_task_id` varchar(32) NOT NULL COMMENT '任务ID',
                                         `identifier` varchar(32) NOT NULL COMMENT '任务标识',
                                         `total` int(11) NOT NULL DEFAULT '0',
                                         `fail_count` int(11) NOT NULL DEFAULT '0',
                                         `success_count` int(11) NOT NULL DEFAULT '0',
                                         `original_file_name` varchar(256) DEFAULT NULL COMMENT '原文件名',
                                         `save_file_name` varchar(64) DEFAULT NULL,
                                         `fail_file_name` varchar(40) DEFAULT NULL COMMENT '失败文件名',
                                         `error_msg` varchar(256) DEFAULT NULL COMMENT '异常信息',
                                         `status` varchar(4) DEFAULT NULL COMMENT '任务状态',
                                         `execution_time` datetime DEFAULT NULL COMMENT '执行时间',
                                         `complete_time` datetime DEFAULT NULL COMMENT '完成时间',
                                         `is_success` int(11) DEFAULT NULL COMMENT '是否成功【1-是；0-否】',
                                         `param` varchar(1024) DEFAULT NULL COMMENT '参数',
                                         `create_time` datetime NOT NULL,
                                         `create_user` varchar(32) DEFAULT NULL,
                                         `update_time` datetime NOT NULL,
                                         `update_user` varchar(32) DEFAULT NULL,
                                         `task_type` int(11) NOT NULL COMMENT '任务类型【1-导入；2-导出】',
                                         PRIMARY KEY (`id`),
                                         UNIQUE KEY `fm_import_export_task_fm_task_id_uindex` (`fm_task_id`)
) ENGINE=InnoDB AUTO_INCREMENT=83 DEFAULT CHARSET=utf8 COMMENT='导入导出任务表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `shard_sequence`
--

DROP TABLE IF EXISTS `shard_sequence`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `shard_sequence` (
                                  `name` varchar(32) NOT NULL COMMENT '序列号名称',
                                  `value` bigint(20) NOT NULL DEFAULT '0',
                                  `update_time` datetime NOT NULL,
                                  UNIQUE KEY `shard_sequence_name_uindex` (`name`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shard_sequence`
--

LOCK TABLES `shard_sequence` WRITE;
UNLOCK TABLES;

--
-- Table structure for table `t_equipment`
--

DROP TABLE IF EXISTS `t_equipment`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_equipment` (
                               `id` int(11) NOT NULL AUTO_INCREMENT,
                               `equipment_id` varchar(64) NOT NULL COMMENT '设备编号',
                               `name` varchar(50) NOT NULL COMMENT '设备名称',
                               `production_line_id` varchar(64) NOT NULL COMMENT '产线编号',
                               `production_line_name` varchar(20) NOT NULL,
                               `status` int(11) NOT NULL DEFAULT '2' COMMENT '状态:已审核、未审核',
                               `bind_status` int(11) DEFAULT '2' COMMENT '绑定状态',
                               `remark` varchar(200) DEFAULT NULL COMMENT '备注',
                               `create_user` varchar(20) DEFAULT NULL COMMENT '创建人',
                               `update_user` varchar(20) DEFAULT NULL COMMENT '修改人',
                               `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                               `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                               `deleted` tinyint(4) DEFAULT NULL COMMENT '删除标识',
                               PRIMARY KEY (`id`),
                               UNIQUE KEY `equipment_id` (`equipment_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=20 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_equipment_operation`
--

DROP TABLE IF EXISTS `t_equipment_operation`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_equipment_operation` (
                                         `id` int(11) NOT NULL AUTO_INCREMENT,
                                         `operation_id` varchar(64) NOT NULL COMMENT '操作编号',
                                         `equipment_id` varchar(64) NOT NULL COMMENT '设备编号',
                                         `status` int(11) NOT NULL DEFAULT '1' COMMENT '状态:已经绑定、解除绑定',
                                         `create_user` varchar(20) NOT NULL COMMENT '创建人',
                                         `create_user_id` varchar(32) NOT NULL COMMENT '创建人编号',
                                         `update_user_id` varchar(32) DEFAULT NULL COMMENT '修改人编号',
                                         `update_user` varchar(20) DEFAULT NULL COMMENT '修改人',
                                         `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                         `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                         PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_factory`
--

DROP TABLE IF EXISTS `t_factory`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_factory` (
                             `id` int(11) NOT NULL AUTO_INCREMENT,
                             `code` varchar(64) NOT NULL COMMENT '单据编号',
                             `name` varchar(64) NOT NULL COMMENT '工厂名称',
                             `status` int(11) NOT NULL COMMENT '单据状态：1. 已审核   2. 未审核',
                             `remarks` varchar(255) DEFAULT NULL COMMENT '备注',
                             `create_user` varchar(20) DEFAULT NULL COMMENT '创建用户',
                             `update_user` varchar(20) DEFAULT NULL COMMENT '更新用户',
                             `check_user` varchar(20) DEFAULT NULL COMMENT '审核用户',
                             `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                             `check_time` datetime DEFAULT NULL COMMENT '审核时间',
                             `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                             `deleted` tinyint(4) DEFAULT NULL COMMENT '删除标识',
                             PRIMARY KEY (`id`),
                             UNIQUE KEY `code_indexes` (`code`) COMMENT '单据编号唯一'
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8 COMMENT='工厂表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_machine_type`
--

DROP TABLE IF EXISTS `t_machine_type`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_machine_type` (
                                  `id` int(11) NOT NULL AUTO_INCREMENT,
                                  `machine_type_id` varchar(20) NOT NULL,
                                  `workshop_id` varchar(20) NOT NULL COMMENT '机种编号',
                                  `name` varchar(50) NOT NULL COMMENT '机种名称',
                                  `workshop_name` varchar(50) NOT NULL COMMENT '车间名称',
                                  `status` int(11) NOT NULL DEFAULT '1' COMMENT '状态:已审核、未审核',
                                  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
                                  `approval_user` varchar(20) DEFAULT NULL COMMENT '审批人',
                                  `create_user` varchar(20) DEFAULT NULL COMMENT '创建人',
                                  `update_user` varchar(20) DEFAULT NULL COMMENT '修改人',
                                  `approval_time` datetime DEFAULT NULL COMMENT '审批时间',
                                  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                  `deleted` tinyint(4) DEFAULT NULL COMMENT '删除标识',
                                  PRIMARY KEY (`id`),
                                  UNIQUE KEY `machine_type_id` (`machine_type_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=utf8 COMMENT='机种';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_material`
--

DROP TABLE IF EXISTS `t_material`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_material` (
                              `id` int(11) NOT NULL AUTO_INCREMENT,
                              `code` varchar(64) NOT NULL COMMENT '物料编码',
                              `bill_state` int(11) NOT NULL COMMENT '单据状态：1. 已审核   2. 未审核',
                              `name` varchar(255) NOT NULL COMMENT '物料名称',
                              `norms` varchar(255) DEFAULT NULL COMMENT '规格',
                              `sign` varchar(32) DEFAULT NULL COMMENT '原料标记',
                              `type` varchar(32) DEFAULT NULL COMMENT '物料类型',
                              `material_group` varchar(32) DEFAULT NULL COMMENT '物料组',
                              `source` varchar(32) DEFAULT NULL COMMENT '物料来源',
                              `company` varchar(32) DEFAULT NULL COMMENT '基本单位',
                              `warehouse` varchar(32) DEFAULT NULL COMMENT '仓库',
                              `classify` varchar(32) DEFAULT NULL COMMENT 'ABC分类',
                              `create_user` varchar(20) DEFAULT NULL COMMENT '创建用户',
                              `update_user` varchar(20) DEFAULT NULL COMMENT '更新用户',
                              `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                              `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                              `deleted` tinyint(4) DEFAULT NULL COMMENT '删除标识',
                              PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=12083 DEFAULT CHARSET=utf8 COMMENT='物料表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_material_produce_report`
--

DROP TABLE IF EXISTS `t_material_produce_report`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_material_produce_report` (
                                             `id` int(11) NOT NULL AUTO_INCREMENT,
                                             `report_id` varchar(20) NOT NULL COMMENT '物料工序报工ID',
                                             `material_production_code` varchar(20) NOT NULL COMMENT '物料产品编码 / 产品序列号',
                                             `material_code` varchar(32) NOT NULL COMMENT '物料编码 / 料号',
                                             `order_id` varchar(32) NOT NULL COMMENT '订单ID',
                                             `equipment_id` varchar(64) NOT NULL COMMENT '设备ID',
                                             `equipment_name` varchar(32) DEFAULT NULL COMMENT '设备名称',
                                             `operation_user` varchar(32) DEFAULT NULL COMMENT '操作人',
                                             `operation_time` datetime DEFAULT NULL COMMENT '操作时间',
                                             `create_user` varchar(32) DEFAULT NULL COMMENT '创建人',
                                             `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                             `update_user` varchar(32) DEFAULT NULL COMMENT '修改人',
                                             `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                             `report_type` varchar(4) NOT NULL COMMENT '报工类型',
                                             `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
                                             `extra_info` varchar(2048) DEFAULT NULL COMMENT '额外信息',
                                             `production_line_name` varchar(32) DEFAULT NULL COMMENT '产线名称',
                                             `procedure_code` varchar(64) NOT NULL COMMENT '工序编码',
                                             `production_line_id` varchar(32) DEFAULT NULL COMMENT '产线ID',
                                             `deleted` tinyint(4) NOT NULL DEFAULT '0' COMMENT '删除标识',
                                             PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8 COMMENT='物料工序报工表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_material_product`
--

DROP TABLE IF EXISTS `t_material_product`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_material_product` (
                                      `id` int(11) NOT NULL AUTO_INCREMENT,
                                      `material_product_code` varchar(32) NOT NULL COMMENT '物料产品编码',
                                      `material_code` varchar(32) NOT NULL COMMENT '物料编码',
                                      `order_id` varchar(32) NOT NULL COMMENT '订单ID',
                                      `current_procedure` varchar(64) DEFAULT NULL COMMENT '当前工序编码',
                                      `package_type` varchar(16) DEFAULT NULL COMMENT '包装箱类型 / 箱号',
                                      `create_user` varchar(32) DEFAULT NULL,
                                      `create_time` datetime DEFAULT NULL,
                                      `update_user` varchar(32) DEFAULT NULL,
                                      `update_time` datetime DEFAULT NULL,
                                      PRIMARY KEY (`id`) USING BTREE,
                                      UNIQUE KEY `t_material_product_material_product_code_uindex` (`material_product_code`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC COMMENT='物料产品表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_pr_work_procedure`
--

DROP TABLE IF EXISTS `t_pr_work_procedure`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_pr_work_procedure` (
                                       `id` int(11) NOT NULL AUTO_INCREMENT,
                                       `work_procedure_code` varchar(64) NOT NULL COMMENT '工序code',
                                       `work_procedure_name` varchar(64) NOT NULL COMMENT '工序名称',
                                       `process_code` varchar(20) NOT NULL COMMENT '工艺路线编号',
                                       `serial_num` int(11) NOT NULL COMMENT '序号',
                                       `work_report` tinyint(1) DEFAULT NULL COMMENT '报工：0：需报工 1：不需报工',
                                       `create_user` varchar(20) DEFAULT NULL COMMENT '创建用户',
                                       `update_user` varchar(20) DEFAULT NULL COMMENT '更新用户',
                                       `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                       `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                       `deleted` tinyint(4) DEFAULT NULL COMMENT '删除标识',
                                       PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=945 DEFAULT CHARSET=utf8 COMMENT='工艺路线-工序表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_pr_wp_equipment`
--

DROP TABLE IF EXISTS `t_pr_wp_equipment`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_pr_wp_equipment` (
                                     `id` int(11) NOT NULL AUTO_INCREMENT,
                                     `equipment_id` varchar(64) NOT NULL COMMENT '设备code',
                                     `equipment_name` varchar(64) NOT NULL COMMENT '设备名称',
                                     `process_code` varchar(64) NOT NULL COMMENT '工艺路线编号',
                                     `work_procedure_code` varchar(64) DEFAULT NULL COMMENT '工序编号',
                                     `work_procedure_serial_num` int(11) DEFAULT NULL COMMENT '工序序号',
                                     `create_user` varchar(20) DEFAULT NULL COMMENT '创建用户',
                                     `update_user` varchar(20) DEFAULT NULL COMMENT '更新用户',
                                     `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                     `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                     `deleted` tinyint(4) DEFAULT NULL COMMENT '删除标识',
                                     PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=51 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC COMMENT='工艺路线-工序-设备表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_process_route`
--

DROP TABLE IF EXISTS `t_process_route`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_process_route` (
                                   `id` int(11) NOT NULL AUTO_INCREMENT,
                                   `code` varchar(64) NOT NULL COMMENT '单据编号',
                                   `name` varchar(64) NOT NULL COMMENT '工艺名称',
                                   `step_num` int(11) DEFAULT NULL COMMENT '工序步骤数',
                                   `factory_code` varchar(20) DEFAULT NULL COMMENT '工厂编号',
                                   `factory_name` varchar(64) DEFAULT NULL COMMENT '工厂名称',
                                   `material_code` varchar(20) DEFAULT NULL COMMENT '物料编号',
                                   `material_name` varchar(64) DEFAULT NULL COMMENT '物料名称',
                                   `status` int(11) NOT NULL COMMENT '单据状态：1. 已审核   2. 未审核',
                                   `create_user` varchar(20) DEFAULT NULL COMMENT '创建用户',
                                   `update_user` varchar(20) DEFAULT NULL COMMENT '更新用户',
                                   `check_user` varchar(20) DEFAULT NULL COMMENT '审核用户',
                                   `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                   `check_time` datetime DEFAULT NULL COMMENT '审核时间',
                                   `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                   `deleted` tinyint(4) DEFAULT NULL COMMENT '删除标识',
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `code_indexes` (`code`) COMMENT '单据编号唯一'
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8 COMMENT='工艺路线表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_production_line`
--

DROP TABLE IF EXISTS `t_production_line`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_production_line` (
                                     `id` int(11) NOT NULL AUTO_INCREMENT,
                                     `production_line_id` varchar(20) NOT NULL COMMENT '产线编号',
                                     `machine_type_id` varchar(20) NOT NULL,
                                     `name` varchar(50) NOT NULL COMMENT '车间名称',
                                     `status` int(11) NOT NULL DEFAULT '2' COMMENT '状态:已审核、未审核',
                                     `remark` varchar(200) DEFAULT NULL COMMENT '备注',
                                     `approval_user` varchar(20) DEFAULT NULL COMMENT '审批人',
                                     `create_user` varchar(20) DEFAULT NULL COMMENT '创建人',
                                     `update_user` varchar(20) DEFAULT NULL COMMENT '修改人',
                                     `approval_time` datetime DEFAULT NULL COMMENT '审批时间',
                                     `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                     `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                     `deleted` tinyint(4) DEFAULT NULL COMMENT '删除标识',
                                     PRIMARY KEY (`id`),
                                     UNIQUE KEY `production_line_id` (`production_line_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8 COMMENT='产线';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_production_order`
--

DROP TABLE IF EXISTS `t_production_order`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_production_order` (
                                      `id` int(11) NOT NULL AUTO_INCREMENT,
                                      `order_id` varchar(32) NOT NULL COMMENT '订单编号',
                                      `parent_order_id` varchar(32) NOT NULL COMMENT '母订单编号',
                                      `certificate_time` datetime NOT NULL COMMENT '凭证日期',
                                      `status` int(11) NOT NULL DEFAULT '2' COMMENT '状态',
                                      `close_status` int(11) NOT NULL DEFAULT '3' COMMENT '结案状态1. 手动结案   2. 自动结案  3.未结案',
                                      `material_code` varchar(32) NOT NULL COMMENT '材料编号',
                                      `material_name` varchar(64) DEFAULT NULL COMMENT '材料名称',
                                      `work_center_name` varchar(64) NOT NULL COMMENT '工作中心名称',
                                      `planned_quantity` int(11) NOT NULL COMMENT '计划数量',
                                      `accomplish_quantity` int(11) DEFAULT '0' COMMENT '完成数量',
                                      `unit` varchar(32) NOT NULL COMMENT '单位',
                                      `process_details` json DEFAULT NULL COMMENT '工艺路线详情',
                                      `create_user` varchar(20) DEFAULT NULL COMMENT '创建人',
                                      `update_user` varchar(20) DEFAULT NULL COMMENT '修改人',
                                      `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                      `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                      `deleted` tinyint(4) DEFAULT NULL COMMENT '删除标识',
                                      PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=27 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_production_order_detail`
--

DROP TABLE IF EXISTS `t_production_order_detail`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_production_order_detail` (
                                             `id` int(11) NOT NULL AUTO_INCREMENT,
                                             `material_production_code` varchar(20) DEFAULT NULL COMMENT '物料产品编码 / 产品序列号',
                                             `material_code` varchar(32) NOT NULL COMMENT '物料编码 / 料号',
                                             `order_id` varchar(32) NOT NULL COMMENT '订单ID',
                                             `procedure_code` varchar(64) NOT NULL COMMENT '工序编码',
                                             `procedure_name` varchar(64) NOT NULL COMMENT '工序名称',
                                             `planned_quantity` int(11) NOT NULL DEFAULT '0' COMMENT '计划数量',
                                             `ng_quantity` int(11) DEFAULT '0',
                                             `ok_quantity` int(11) DEFAULT '0',
                                             `update_user` varchar(20) DEFAULT NULL COMMENT '修改人',
                                             `create_user` varchar(20) DEFAULT NULL COMMENT '创建人',
                                             `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                             `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                             `deleted` tinyint(4) DEFAULT NULL COMMENT '删除标识',
                                             PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=61 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC COMMENT='订单产品明细表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_sys_permission`
--

DROP TABLE IF EXISTS `t_sys_permission`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_sys_permission` (
                                    `id` int(11) NOT NULL AUTO_INCREMENT,
                                    `permission_id` varchar(32) NOT NULL,
                                    `parent_id` varchar(32) NOT NULL COMMENT '父权限ID',
                                    `name` varchar(64) NOT NULL COMMENT '权限名称',
                                    `type` varchar(4) NOT NULL COMMENT '权限类型【 0 - 目录；1 - 菜单 ；2 - 按钮 ；3 - 链接 】',
                                    `identification` varchar(64) DEFAULT NULL COMMENT '权限标识，可用于判断前端按钮展示功能',
                                    `path` varchar(128) DEFAULT NULL COMMENT '请求路径',
                                    `sequence` int(11) DEFAULT NULL COMMENT '顺序，用于前端展示',
                                    `enable_state` tinyint(4) NOT NULL DEFAULT '1' COMMENT '启用状态【1-启用；0-未启用】',
                                    `create_user` varchar(20) DEFAULT NULL COMMENT '创建用户',
                                    `update_user` varchar(20) DEFAULT NULL COMMENT '更新用户',
                                    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                    `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                    `deleted` tinyint(4) DEFAULT NULL COMMENT '删除标识【1-启用；0-未启用】',
                                    PRIMARY KEY (`id`) USING BTREE,
                                    UNIQUE KEY `permission_id` (`permission_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=40 DEFAULT CHARSET=utf8 COMMENT='权限表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_sys_role`
--

DROP TABLE IF EXISTS `t_sys_role`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_sys_role` (
                              `id` int(11) NOT NULL AUTO_INCREMENT,
                              `role_id` varchar(32) NOT NULL COMMENT '角色ID',
                              `name` varchar(32) NOT NULL COMMENT '角色名称',
                              `description` varchar(64) DEFAULT NULL COMMENT '角色描述',
                              `enable_state` tinyint(4) NOT NULL DEFAULT '1' COMMENT '启用状态【1-启用；0-未启用】',
                              `create_user` varchar(20) DEFAULT NULL COMMENT '创建用户',
                              `update_user` varchar(20) DEFAULT NULL COMMENT '更新用户',
                              `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                              `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                              `deleted` tinyint(4) DEFAULT '0' COMMENT '删除标识',
                              `type` int(11) DEFAULT '1',
                              PRIMARY KEY (`id`),
                              UNIQUE KEY `t_role_role_id_uindex` (`role_id`),
                              UNIQUE KEY `role_id` (`role_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8 COMMENT='角色表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_sys_role_permission`
--

DROP TABLE IF EXISTS `t_sys_role_permission`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_sys_role_permission` (
                                         `permission_id` varchar(10) NOT NULL,
                                         `role_id` varchar(10) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_sys_sequence`
--

DROP TABLE IF EXISTS `t_sys_sequence`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_sys_sequence` (
                                  `name` varchar(32) NOT NULL COMMENT '序列号名称',
                                  `value` bigint(20) NOT NULL DEFAULT '0',
                                  `update_time` datetime NOT NULL,
                                  UNIQUE KEY `shard_sequence_name_uindex` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_sys_user`
--

DROP TABLE IF EXISTS `t_sys_user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_sys_user` (
                              `id` int(11) NOT NULL AUTO_INCREMENT,
                              `user_id` varchar(32) NOT NULL COMMENT '用户编号',
                              `nickname` varchar(64) NOT NULL COMMENT '姓名',
                              `password` varchar(64) NOT NULL COMMENT '密码',
                              `phone` varchar(11) NOT NULL COMMENT '手机号',
                              `status` int(11) NOT NULL DEFAULT '1' COMMENT '审核状态',
                              `create_user` varchar(20) DEFAULT NULL COMMENT '创建用户',
                              `update_user` varchar(20) DEFAULT NULL COMMENT '更新用户',
                              `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                              `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                              `deleted` tinyint(4) DEFAULT NULL COMMENT '删除标识',
                              `operation_user` varchar(32) DEFAULT NULL COMMENT '操作人',
                              `operation_time` varchar(32) DEFAULT NULL COMMENT '操作时间',
                              PRIMARY KEY (`id`),
                              UNIQUE KEY `phone` (`phone`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=25 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_sys_user_role`
--

DROP TABLE IF EXISTS `t_sys_user_role`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_sys_user_role` (
                                   `user_id` varchar(10) NOT NULL COMMENT '用户编号',
                                   `role_id` varchar(10) NOT NULL COMMENT '角色编号'
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_uac_log`
--

DROP TABLE IF EXISTS `t_uac_log`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_uac_log` (
                             `id` int(11) NOT NULL AUTO_INCREMENT,
                             `log_type` varchar(2) NOT NULL COMMENT '日志类型',
                             `log_name` varchar(8) NOT NULL COMMENT '日志操作名称',
                             `ip` varchar(16) DEFAULT NULL COMMENT '客户端IP',
                             `request_data` text COMMENT '请求参数',
                             `request_url` varchar(64) NOT NULL COMMENT '请求链接',
                             `result` tinyint(4) NOT NULL COMMENT '结果',
                             `response_data` text COMMENT '返回结果',
                             `error_message` varchar(2048) DEFAULT NULL COMMENT '异常描述',
                             `error_stack` text COMMENT '异常堆栈信息',
                             `class_name` varchar(256) NOT NULL COMMENT '执行类名',
                             `method_name` varchar(256) DEFAULT NULL COMMENT '执行方法名',
                             `start_time` datetime NOT NULL,
                             `end_time` datetime NOT NULL,
                             `cost_millis` int(11) NOT NULL,
                             `user_id` varchar(32) DEFAULT NULL COMMENT '登录用户ID',
                             `username` varchar(32) DEFAULT NULL COMMENT '登录用户姓名',
                             `user_info` varchar(2048) DEFAULT NULL,
                             PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1164 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC COMMENT='日志表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_weld_report`
--

DROP TABLE IF EXISTS `t_weld_report`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_weld_report` (
                                 `id` int(11) NOT NULL AUTO_INCREMENT,
                                 `report_id` varchar(16) CHARACTER SET utf32 DEFAULT NULL COMMENT '物料工序报工ID',
                                 `material_production_code` varchar(20) NOT NULL COMMENT '物料产品编码 / 产品序列号',
                                 `procedure_code` varchar(64) NOT NULL COMMENT '工序编码',
                                 `order_id` varchar(32) NOT NULL COMMENT '订单编号',
                                 `material_name` varchar(64) NOT NULL COMMENT '物料名称',
                                 `material_code` varchar(32) NOT NULL COMMENT '物料编号',
                                 `equipment_id` varchar(32) NOT NULL COMMENT '设备编号',
                                 `equipment_name` varchar(255) NOT NULL COMMENT '设备名称',
                                 `result` tinyint(4) NOT NULL COMMENT '报工结果',
                                 `report_type` varchar(4) NOT NULL COMMENT '报工类型',
                                 `create_user` varchar(20) DEFAULT NULL COMMENT '创建用户',
                                 `update_user` varchar(20) DEFAULT NULL COMMENT '更新用户',
                                 `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                 `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                 `deleted` tinyint(4) DEFAULT NULL COMMENT '删除标识',
                                 `operation_user` varchar(32) DEFAULT NULL COMMENT '操作人',
                                 `operation_time` varchar(32) DEFAULT NULL COMMENT '操作时间',
                                 PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_work_procedure`
--

DROP TABLE IF EXISTS `t_work_procedure`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_work_procedure` (
                                    `id` int(11) NOT NULL AUTO_INCREMENT,
                                    `code` varchar(64) NOT NULL COMMENT '单据编号',
                                    `name` varchar(64) NOT NULL COMMENT '工序名称',
                                    `status` int(11) NOT NULL COMMENT '单据状态：1. 已审核   2. 未审核',
                                    `create_user` varchar(20) DEFAULT NULL COMMENT '创建用户',
                                    `update_user` varchar(20) DEFAULT NULL COMMENT '更新用户',
                                    `check_user` varchar(20) DEFAULT NULL COMMENT '审核用户',
                                    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                    `check_time` datetime DEFAULT NULL COMMENT '审核时间',
                                    `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                    `deleted` tinyint(4) DEFAULT NULL COMMENT '删除标识',
                                    PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=808 DEFAULT CHARSET=utf8 COMMENT='工序表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `t_workshop`
--

DROP TABLE IF EXISTS `t_workshop`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `t_workshop` (
                              `id` int(11) NOT NULL AUTO_INCREMENT,
                              `name` varchar(50) NOT NULL COMMENT '车间名称',
                              `workshop_id` varchar(20) NOT NULL COMMENT '车间编号',
                              `factory_id` varchar(64) NOT NULL COMMENT '工厂编号',
                              `factory_name` varchar(20) NOT NULL COMMENT '工厂名称',
                              `status` int(11) NOT NULL DEFAULT '2' COMMENT '状态:已审核、未审核',
                              `remark` varchar(200) DEFAULT NULL COMMENT '备注',
                              `approval_user` varchar(20) DEFAULT NULL COMMENT '审批人',
                              `create_user` varchar(20) DEFAULT NULL COMMENT '创建人',
                              `update_user` varchar(20) DEFAULT NULL COMMENT '修改人',
                              `approval_time` datetime DEFAULT NULL COMMENT '审批时间',
                              `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                              `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                              `deleted` tinyint(4) DEFAULT NULL COMMENT '删除标识',
                              PRIMARY KEY (`id`),
                              UNIQUE KEY `workshop_id` (`workshop_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8 COMMENT='车间';
/*!40101 SET character_set_client = @saved_cs_client */;

/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2022-01-21 11:12:27
