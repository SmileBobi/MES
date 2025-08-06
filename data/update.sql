/****************** 2022.02.08 ****************/
alter table t_production_order_detail drop column material_production_code;

alter table t_production_order_detail
    add constraint order_produce_code_index
        unique (order_id, procedure_code);
/****************** 2022.02.08 ****************/

/****************** 2022.02.09 ****************/
create unique index t_material_produce_report_report_id_uindex
    on t_material_produce_report (report_id);

alter table t_material_produce_report
    add new_record tinyint(1) null comment '新的纪录标识，1是0否，每个产品序列号一个工序只有一条为1的数据';
/****************** 2022.02.09 ****************/


/****************** 2022.02.11 ****************/
/****************** 修改删除标识 ****************/
delete from t_equipment where deleted = 1;
update t_equipment set deleted = null where deleted = 0;
alter table t_equipment modify deleted datetime null comment '删除标识';
alter table t_equipment drop key equipment_id;
alter table t_equipment add constraint equipment_id unique (equipment_id, deleted);


delete from t_sys_user where deleted = 1;
update t_sys_user set deleted = null where deleted = 0;
alter table t_sys_user modify deleted datetime null comment '删除标识';
alter table t_sys_user drop key phone;
alter table t_sys_user add constraint phone unique (phone, deleted);

delete from t_factory where deleted = 1;
update t_factory set deleted = null where deleted = 0;
alter table t_factory modify deleted datetime null comment '删除标识';
alter table t_factory drop key code_indexes;
alter table t_factory add constraint code_indexes unique (code, deleted) comment '单据编号唯一';

delete from t_machine_type where deleted = 1;
update t_machine_type set deleted = null where deleted = 0;
alter table t_machine_type modify deleted datetime null comment '删除标识';
alter table t_machine_type drop key machine_type_id;
alter table t_machine_type add constraint machine_type_id unique(machine_type_id, deleted);

delete from t_material where deleted = 1;
update t_material set deleted = null where deleted = 0;
alter table t_material modify deleted datetime null comment '删除标识';
alter table t_material add constraint code unique (code, deleted);

delete from t_material_produce_report where deleted = 1;
update t_material_produce_report set deleted = null where deleted = 0;
alter table t_material_produce_report modify deleted datetime null comment '删除标识';
alter table t_material_produce_report drop key t_material_produce_report_report_id_uindex;
alter table t_material_produce_report add constraint t_material_produce_report_report_id_uindex unique(report_id, deleted);

delete from t_sys_permission where deleted = 1;
update t_sys_permission set deleted = null where deleted = 0;
alter table t_sys_permission modify deleted datetime null comment '删除标识';
alter table t_sys_permission drop key permission_id;
alter table t_sys_permission add constraint permission_id unique(permission_id, deleted);

delete from t_pr_work_procedure where deleted = 1;
update t_pr_work_procedure set deleted = null where deleted = 0;
alter table t_pr_work_procedure modify deleted datetime null comment '删除标识';

delete from t_pr_wp_equipment where deleted = 1;
update t_pr_wp_equipment set deleted = null where deleted = 0;
alter table t_pr_wp_equipment modify deleted datetime null comment '删除标识';

delete from t_process_route where deleted = 1;
update t_process_route set deleted = null where deleted = 0;
alter table t_process_route modify deleted datetime null comment '删除标识';
alter table t_process_route drop key code_indexes;
alter table t_process_route add constraint code_indexes unique(code, deleted);

delete from t_production_line where deleted = 1;
update t_production_line set deleted = null where deleted = 0;
alter table t_production_line modify deleted datetime null comment '删除标识';
alter table t_production_line drop key production_line_id;
alter table t_production_line add constraint production_line_id unique(production_line_id, deleted);

delete from t_production_order where deleted = 1;
update t_production_order set deleted = null where deleted = 0;
alter table t_production_order modify deleted datetime null comment '删除标识';
alter table t_production_order add constraint t_production_order_pk unique (order_id, deleted);

delete from t_work_procedure where deleted = 1;
update t_work_procedure set deleted = null where deleted = 0;
alter table t_work_procedure modify deleted datetime null comment '删除标识';

delete from t_workshop where deleted = 1;
update t_workshop set deleted = null where deleted = 0;
alter table t_workshop modify deleted datetime null comment '删除标识';
alter table t_workshop drop key workshop_id;
alter table t_workshop add constraint workshop_id unique(workshop_id, deleted);
/****************** 修改删除标识 ****************/

/****************** 物料产品表增加逻辑删除 ***************/
alter table t_material_product
    add deleted datetime null comment '删除标识';

alter table t_material_product
drop key t_material_product_material_product_code_uindex;

alter table t_material_product
    add constraint t_material_product_material_product_code_uindex
        unique (material_product_code, deleted);

/****************** 2022.02.11 ****************/

/****************** 2022.02.14 ****************/
create unique index t_work_procedure_code_uindex
    on t_work_procedure (code, deleted);
create unique index t_process_route_material_code_deleted_uindex
    on t_process_route (material_code, deleted);
/****************** 2022.02.14 ****************/

/****************** 2022.02.16 ****************/
drop table t_uac_log;

/****************** 2022.02.17 ****************/
create index material_production_code_index
    on t_material_produce_report (material_production_code, procedure_code);

/****************** 2022.02.22 ****************/
create table t_equipment_yield_warning
(
    id             int auto_increment,
    warning_id     varchar(20) not null comment '预警编码',
    equipment_id   varchar(64) not null comment '设备编码',
    equipment_name varchar(50) not null comment '设备名称',
    yield_limit    int         not null comment '良率下限',
    current_yield  int         not null comment '当前良率',
    warning_time   datetime    not null comment '预警时间',
    constraint t_equipment_yield_warning_pk
        primary key (id)
) comment '设备良率预警';

create unique index t_equipment_yield_warning_warning_id_uindex
    on t_equipment_yield_warning (warning_id);

ALTER TABLE t_equipment
    ADD COLUMN lower_limit int(3) NOT NULL COMMENT '良率预警下限' AFTER `production_line_name`;
/****************** 2022.02.22 ****************/

/****************** 2022.03.09 ****************/
create table if not exists t_models_attendance
(
    id                int auto_increment
    primary key,
    attendance_id     varchar(12) not null comment '考勤编码',
    attendance_date   date        not null comment '考勤日期',
    machine_type_id   varchar(16) not null comment '机种编码',
    machine_type_name varchar(64) null comment '机种名称',
    shift             char        not null comment '班次【A、B】',
    supposed_num      int         not null comment '应到人数',
    actual_num        int         not null comment '实到人数',
    status            tinyint     not null comment '状态【1-已审核；2-未审核】',
    auditor           varchar(32) null comment '审核人',
    audit_time        datetime    null comment '审核时间',
    create_user       varchar(32) not null comment '创建人',
    create_time       datetime    not null comment '创建时间',
    update_user       varchar(32) not null comment '修改人',
    update_time       datetime    not null comment '修改时间',
    deleted           datetime    null,
    constraint t_models_attendance_attendance_date_index
    unique (attendance_date, machine_type_id, shift, deleted),
    constraint t_models_attendance_attendance_id_deleted_uindex
    unique (attendance_id, deleted)
    )
    comment '机种每日出勤表';
/****************** 2022.03.14 ****************/
CREATE TABLE if not exists t_upload_file
(
    id int
(
    11
) NOT NULL AUTO_INCREMENT,
    file_name varchar
(
    48
) DEFAULT NULL COMMENT '文件名称',
    original_file_name varchar
(
    64
) NOT NULL COMMENT '原文件名称',
    file_address varchar
(
    84
) NOT NULL COMMENT '文件链接',
    status tinyint
(
    4
) NOT NULL COMMENT '文件状态【1-临时文件；2-永久文件】',
    create_user varchar
(
    32
) NOT NULL COMMENT '创建人',
    create_time datetime NOT NULL COMMENT '创建时间',
    update_user varchar
(
    32
) DEFAULT NULL COMMENT '修改人',
    update_time datetime NOT NULL COMMENT '修改时间',
    deleted datetime DEFAULT NULL COMMENT '删除标识',
    PRIMARY KEY
(
    id
) USING BTREE,
    UNIQUE KEY t_upload_file_file_name_uindex
(
    file_name
)
  USING BTREE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT= DYNAMIC COMMENT='上传文件表';

ALTER TABLE t_production_order
    ADD COLUMN machine_type_id varchar(20) NOT NULL COMMENT '机种编号' AFTER close_status,
    ADD COLUMN machine_type_name varchar(50) NULL COMMENT '机种名称' AFTER machine_type_id;

ALTER TABLE t_material_produce_report
    ADD COLUMN machine_type_id varchar(20) NOT NULL COMMENT '机种编码' AFTER order_id;

/****************** 2022.03.15 ****************/
alter table t_production_order_detail
    add work_report TINYINT(1)  NOT NULL comment '报工：0：需报工 1：不需报工';
alter table t_production_order
    add process_route_code VARCHAR(64) comment '工艺路线编号';

CREATE TABLE `t_product_production_records`
(
    `id`                    int(11) NOT NULL AUTO_INCREMENT,
    `material_product_code` varchar(32) NOT NULL COMMENT '物料产品编码',
    `material_code`         varchar(32) NOT NULL COMMENT '物料编码',
    `order_id`              varchar(32) NOT NULL COMMENT '订单ID',
    `machine_type_id`       varchar(20) NOT NULL COMMENT '机种编号',
    `machine_type_name`     varchar(20) NOT NULL COMMENT '机种名称',
    `start_time`            datetime DEFAULT NULL COMMENT '产品开始时间',
    `end_time`              datetime DEFAULT NULL COMMENT '产品结束时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `t_product_production_records_material_product_code_uindex` (`material_product_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='产品生产记录表';
/****************** 2022.03.14 ****************/
create table if not exists t_production_kanban
(
    id                              int auto_increment
    primary key,
    kanban_id                       varchar(16)   not null comment '看板ID',
    machine_type_id                 varchar(36)   not null comment '机种编码',
    machine_type_name               varchar(32)   not null comment '机种名称',
    kanban_date                     date          not null comment '看板日期（对应考勤日期）',
    statistics_start_time           datetime      not null comment '统计开始时间',
    statistics_end_time             datetime      not null comment '统计结束时间',
    shift_a_start_time              datetime      not null comment 'A班开始时间',
    shift_a_end_time                datetime      not null comment 'A班结束时间',
    shift_b_start_time              datetime      not null comment 'B班开始时间',
    shift_b_end_time                datetime      not null comment 'B班结束时间',
    production_line_schedule        json          null comment '产线产出明细配置【产线排班】',
    production_line_statistics_time json          null comment '产线时间配置【产线统计时间区间】',
    equipment_output                varchar(1024) null comment '设备产出明细选择设备列表【存储设备编码，以 , 分隔】',
    equipment_yield_warning         varchar(1024) null comment '不良预警选择设备列表【存储设备编码列表，以 , 分隔】',
    equipment_ng_trend              varchar(1024) null comment '设备不良(ng)趋势【存储设备编码列表，以 , 分隔】',
    produce_output_trend            varchar(1024) null comment '工序产量趋势【存储工序编码列表，以 , 分隔】',
    create_user                     varchar(32)   not null comment '创建人',
    create_time                     datetime      not null comment '创建时间',
    update_user                     varchar(32)   not null comment '更新人',
    update_time                     datetime      not null comment '更新时间',
    deleted                         datetime      null,
    constraint t_production_kanban_kanban_date
    unique (kanban_date, machine_type_id, deleted),
    constraint t_production_kanban_kanban_id_uindex
    unique (kanban_id)
    )
    comment '生产看板配置表';
/****************** 2022.03.16 ****************/
ALTER TABLE t_material_produce_report
    MODIFY COLUMN machine_type_id varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '机种编码' AFTER `order_id`;
/****************** 2022.03.23 ****************/
ALTER TABLE `mes`.`t_pr_work_procedure`
    MODIFY COLUMN `work_report` tinyint(1) NULL DEFAULT NULL COMMENT '报工：0：bu需报工 1：需报工' AFTER `serial_num`;

/****************** 报工表增加索引 ******************/
create index idx_t_material_produce_report_operation_time
    on t_material_produce_report (operation_time, machine_type_id, deleted);


/****************** 2022.03.25 ****************/
alter table t_equipment_yield_warning
    add current_ok_count int not null;

alter table t_equipment_yield_warning
    add current_ng_count int not null;

/****************** 2022.03.28 ****************/
create index end_time_index
    on t_product_production_records (end_time);

/****************** 2022.04/08 新增设备名称唯一 ****************/
create unique index t_machine_type_name_uindex on t_machine_type (name, deleted);

/****************** 2022.04/12 新增报工字段加锁 ****************/
ALTER TABLE t_material_produce_report
    ADD COLUMN `report_lock` tinyint(4) NOT NULL COMMENT '锁定状态【1-锁定;0-未锁定】' AFTER `report_type`;

/****************** 2022.04/21 新增生产异常原因表 ****************/
CREATE TABLE t_production_error (
                                      `id` int(11) NOT NULL AUTO_INCREMENT,
                                      `error_code` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '单据编码',
                                      `error_reason` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '异常原因',
                                      `status` int(11) NOT NULL COMMENT '单据状态：1. 已审核   2. 未审核',
                                      `create_user` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建用户',
                                      `update_user` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新用户',
                                      `check_user` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '审核用户',
                                      `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                      `check_time` datetime DEFAULT NULL COMMENT '审核时间',
                                      `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                      `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                      PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='生产异常原因表';

/****************** 2022.04/22 报工表异常原因添加 ****************/
ALTER TABLE t_material_produce_report
    ADD COLUMN `error_code` varchar(20) NULL COMMENT '异常原因编码' AFTER `extra_info`;

/****************** 2022.04/21 4.0 版本 ****************/
ALTER TABLE t_material_produce_report
    ADD COLUMN `package_code` varchar (20)  COMMENT '包装报工箱号' AFTER `report_lock`;

CREATE TABLE `t_package_records` (
                                     `id` int(11) NOT NULL AUTO_INCREMENT,
                                     `package_code` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '箱号',
                                     `package_capacity` int(11) NOT NULL COMMENT '箱子容量',
                                     `accomplish_quantity` int(11) DEFAULT '0' COMMENT '完成数量',
                                     `operation_user` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '操作人',
                                     `operation_time` datetime DEFAULT NULL COMMENT '操作时间',
                                     `create_user` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
                                     `create_time` datetime DEFAULT NULL,
                                     `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                     `update_user` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '修改人',
                                     `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                     PRIMARY KEY (`id`),
                                     UNIQUE KEY `package_code_uindex` (`package_code`,`deleted`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=37 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

/****************** 2022.04/21 4.2 版本 报工记录新增物料号、治具 箱号转移  ****************/
ALTER TABLE t_package_records
    ADD COLUMN `material_code` varchar (32) NOT NULL  COMMENT '物料号' AFTER `accomplish_quantity`;

CREATE TABLE `t_gauge` (
                           `id` int(11) NOT NULL AUTO_INCREMENT,
                           `gauge_code` varchar(30) NOT NULL COMMENT '治具编号',
                           `gauge_name` varchar(60) NOT NULL COMMENT '治具名称',
                           `gauge_status` int(11) NOT NULL DEFAULT '1' COMMENT '治具状态：1 正常 2 保养中',
                           `status` int(11) NOT NULL DEFAULT '2' COMMENT '单据状态:已审核、未审核',
                           `use_count` bigint(20) DEFAULT '0' COMMENT '使用次数',
                           `remark` varchar(60) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
                           `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
                           `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '修改人',
                           `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                           `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                           `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                           PRIMARY KEY (`id`),
                           UNIQUE KEY `gauge_code_deleted_unique` (`gauge_code`,`deleted`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8 COMMENT='焊接治具';

CREATE TABLE `t_gauge_upkeep` (
                                  `id` int(11) NOT NULL AUTO_INCREMENT,
                                  `gauge_code` varchar(60) NOT NULL COMMENT '治具编号',
                                  `use_count` bigint(20) DEFAULT NULL COMMENT '当前开始保养时、治具使用次数',
                                  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
                                  `start_time` datetime DEFAULT NULL COMMENT '创建时间',
                                  `end_time` datetime DEFAULT NULL COMMENT '更新时间',
                                  `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8 COMMENT='治具记录';

CREATE TABLE `t_package_transfer` (
                                      `id` int(11) NOT NULL AUTO_INCREMENT,
                                      `transfer_code` varchar(20) NOT NULL COMMENT '单据编号',
                                      `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '订单编号',
                                      `new_package` varchar(20) NOT NULL COMMENT '新箱号',
                                      `old_package` varchar(20) NOT NULL COMMENT '旧箱号',
                                      `material_production_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
                                      `old_material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '旧 物料编码 / 料号',
                                      `new_material_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '新 物料编码 / 料号',
                                      `status` int(11) NOT NULL DEFAULT '2' COMMENT '状态:已审核、未审核',
                                      `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
                                      `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '修改人',
                                      `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                      `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                      `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                      PRIMARY KEY (`id`),
                                      UNIQUE KEY `transfer_code_deleted_unique` (`transfer_code`,`deleted`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 COMMENT='箱号列表';

/****************** 2022.07/29  ****************/
ALTER TABLE t_gauge ADD serial_number_upper_limit INT(11) NULL COMMENT '序列号上限个数';

CREATE TABLE `t_label_print` (
                                 `id` int(11) NOT NULL AUTO_INCREMENT,
                                 `batch_code` varchar(50) NOT NULL COMMENT '厂内批次编码',
                                 `material_code` varchar(50) NOT NULL COMMENT '料号',
                                 `create_user` varchar(50) DEFAULT NULL COMMENT '创建人',
                                 `update_user` varchar(50) DEFAULT NULL COMMENT '修改人',
                                 `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                 `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                 `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                 `count` int(11) NOT NULL COMMENT '本箱数量',
                                 `add_time` date DEFAULT NULL COMMENT '与tco投料的add_time关联',
                                 `full_inspection` varchar(50) DEFAULT NULL COMMENT '全检',
                                 `visual_inspection` varchar(50) DEFAULT NULL COMMENT '目检',
                                 `line_type` varchar(50) DEFAULT NULL COMMENT '线别',
                                 `classes` varchar(50) DEFAULT NULL COMMENT '班次',
                                 `gng` varchar(50) DEFAULT NULL COMMENT 'GNG',
                                 `feeding_time` date DEFAULT NULL COMMENT '投料时间',
                                 `feeding_count` int(11) DEFAULT NULL COMMENT '用于比较是否添加了新的投料',
                                 PRIMARY KEY (`id`),
                                 UNIQUE KEY `batch_code` (`batch_code`)
) ENGINE=InnoDB AUTO_INCREMENT=5499 DEFAULT CHARSET=utf8 COMMENT='tco标签打印列表';

CREATE TABLE `t_custom` (
                            `id` int(11) NOT NULL AUTO_INCREMENT,
                            `custom_id` varchar(8) NOT NULL COMMENT '客户ID',
                            `create_time` datetime NOT NULL,
                            `create_user` varchar(32) DEFAULT NULL,
                            `update_time` datetime NOT NULL,
                            `update_user` varchar(32) DEFAULT NULL,
                            PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8 COMMENT='客户表';

CREATE TABLE `t_custom_material` (
                                     `id` int(11) NOT NULL AUTO_INCREMENT,
                                     `serial_number` varchar(16) NOT NULL,
                                     `custom_id` varchar(8) NOT NULL COMMENT '客户ID',
                                     `factory_material_number` varchar(50) NOT NULL COMMENT '厂内料号',
                                     `custom_material_number` varchar(50) NOT NULL COMMENT '客户料号',
                                     `specification` varchar(128) NOT NULL COMMENT '规格',
                                     `create_time` datetime NOT NULL,
                                     `create_user` varchar(32) DEFAULT NULL,
                                     `update_time` datetime NOT NULL,
                                     `update_user` varchar(32) DEFAULT NULL,
                                     `print_number` varchar(100) DEFAULT NULL COMMENT '最新一次打印的包装箱号编码',
                                     PRIMARY KEY (`id`),
                                     UNIQUE KEY `custom_material_material` (`custom_id`,`factory_material_number`),
                                     UNIQUE KEY `custom_material_serial_number_uindex` (`serial_number`)
) ENGINE=InnoDB AUTO_INCREMENT=20 DEFAULT CHARSET=utf8 COMMENT='客户物料对照表';

CREATE TABLE `Q_feeding` (
                             `id` int(11) NOT NULL AUTO_INCREMENT,
                             `material_code` varchar(50) NOT NULL COMMENT '原材料批次号',
                             `create_user` varchar(50) DEFAULT NULL COMMENT '创建人/投料人',
                             `create_time` datetime DEFAULT NULL COMMENT '创建时间/投料时间',
                             `update_user` varchar(50) DEFAULT NULL COMMENT '修改人',
                             `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                             `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                             `add_time` date DEFAULT NULL COMMENT '与标签打印的add_time关联',
                             PRIMARY KEY (`id`),
                             UNIQUE KEY `material_code` (`material_code`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8 COMMENT='Tco投料';

CREATE TABLE `t_factory_custom_label_compare` (
                                                  `id` int(11) NOT NULL AUTO_INCREMENT,
                                                  `batch_code` varchar(50) NOT NULL COMMENT '厂内批次编码',
                                                  `custom_code` varchar(50) NOT NULL COMMENT '客户批次编码',
                                                  `create_user` varchar(50) DEFAULT NULL COMMENT '记录人/创建人',
                                                  `create_time` datetime DEFAULT NULL COMMENT '记录时间/创建时间',
                                                  `update_user` varchar(50) DEFAULT NULL COMMENT '修改人',
                                                  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                                  `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                                  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8 COMMENT='Tco厂内客户标签对照表';

CREATE TABLE `t_package_material_check` (
                                            `id` int(11) NOT NULL AUTO_INCREMENT,
                                            `inner_box_label` varchar(50) NOT NULL COMMENT '内箱标签',
                                            `outer_box_label` varchar(50) NOT NULL COMMENT '外箱标签',
                                            `serial_number` varchar(50) NOT NULL COMMENT '序列号',
                                            `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                            `create_user` varchar(32) DEFAULT NULL COMMENT '创建人',
                                            `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                            `update_user` varchar(32) DEFAULT NULL COMMENT '更新人',
                                            `order_id` varchar(50) DEFAULT NULL COMMENT '订单编号',
                                            `material_code` varchar(50) DEFAULT NULL,
                                            `custom_id` varchar(50) DEFAULT NULL COMMENT '客户id',
                                            `custom_material_code` varchar(50) DEFAULT NULL COMMENT '客户物料编码',
                                            `validation_result` varchar(100) DEFAULT NULL COMMENT '验证结果(success:成功,fail：失败)',
                                            PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8 COMMENT='物料校验表';

ALTER TABLE t_custom ADD code varchar(50) NULL COMMENT '单据编号';
ALTER TABLE t_custom ADD status INTEGER NULL COMMENT '单据状态';
ALTER TABLE t_custom ADD check_user varchar(50) NULL COMMENT '审核人';
ALTER TABLE t_custom ADD check_time DATETIME NULL COMMENT '审核时间';

/****************** 2022.08/12 修改包装箱号字段长度  ****************/
ALTER TABLE t_package_records MODIFY COLUMN package_code varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '箱号';
ALTER TABLE t_material_produce_report MODIFY COLUMN package_code varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '包装报工箱号';

/****************** 2022.08/15 修改序列号字段长度  ****************/
ALTER TABLE t_sys_sequence MODIFY COLUMN name varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '序列号名称';

/****************** 2022.08/19 修改箱号字段长度（测试、正式已更新）  ****************/
ALTER TABLE t_package_transfer MODIFY COLUMN new_package varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '新箱号';
ALTER TABLE t_package_transfer MODIFY COLUMN old_package varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '旧箱号';

/****************** 2022.08/23 模治具表新增良率下限字段  ****************/
ALTER TABLE t_gauge ADD yield_floor INT NULL COMMENT '良率下限';
ALTER TABLE t_equipment_yield_warning ADD report_type varchar(4) NULL COMMENT '报工类型';
ALTER TABLE t_package_records ADD COLUMN status int(11) NULL COMMENT '1:标准，2：尾箱(默认标准)';

CREATE TABLE `t_gauge_yield_warning` (
                                         `id` int(11) NOT NULL AUTO_INCREMENT,
                                         `warning_id` varchar(50) NOT NULL COMMENT '预警id',
                                         `gauge_code` varchar(50) NOT NULL COMMENT '冶具编码',
                                         `gauge_name` varchar(50) NOT NULL COMMENT '冶具名称',
                                         `yield_limit` int(11) DEFAULT NULL COMMENT '良率下限',
                                         `current_yield` int(11) DEFAULT NULL COMMENT '当前良率',
                                         `warning_time` datetime DEFAULT NULL COMMENT '预警时间',
                                         `current_ok_count` int(11) DEFAULT NULL COMMENT '当前ok数量',
                                         `current_ng_count` int(11) DEFAULT NULL COMMENT '当前ng数量',
                                         PRIMARY KEY (`id`),
                                         UNIQUE KEY `t_gauge_yield_warning_UN` (`warning_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COMMENT='冶具良率预警';


CREATE TABLE `t_box_number_management` (
                                           `id` int(11) NOT NULL AUTO_INCREMENT,
                                           `box_number` varchar(50) NOT NULL COMMENT '箱号编码',
                                           `status` int(11) NOT NULL COMMENT '状态',
                                           `days_allowed` int(11) DEFAULT NULL COMMENT '允许天数',
                                           `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                           `create_user` varchar(50) DEFAULT NULL COMMENT '创建人',
                                           `update_user` varchar(50) DEFAULT NULL COMMENT '修改人',
                                           `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                           PRIMARY KEY (`id`),
                                           UNIQUE KEY `t_box_number_management1_UN` (`box_number`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 COMMENT='箱号管理表';





/****************** 2022.10/10 tco投料  ****************/
ALTER TABLE t_feeding ADD finished_product_material_code varchar(50) NULL COMMENT '成品料号';
ALTER TABLE t_feeding ADD shipment_item_no varchar(50) NULL COMMENT '料号';
ALTER TABLE t_feeding ADD model varchar(100) NULL COMMENT '型号';
ALTER TABLE t_feeding ADD production_line varchar(50) NULL COMMENT '产线';
ALTER TABLE t_feeding ADD classes varchar(50) NULL COMMENT '班次';


CREATE TABLE `t_feeding_relation` (
                                      `id` int(11) NOT NULL AUTO_INCREMENT,
                                      `material_code` varchar(50) NOT NULL COMMENT 'tco料号',
                                      `model` varchar(100) DEFAULT NULL COMMENT '型号',
                                      `length` int(11) DEFAULT NULL COMMENT '条码长度限制',
                                      `create_user` varchar(50) DEFAULT NULL COMMENT '创建人',
                                      `update_user` varchar(50) DEFAULT NULL COMMENT '更新人',
                                      `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                      `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                      `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                      PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='TCO料号型号关联表';

/****************** 2022.10/17 tco投料  ****************/
ALTER TABLE t_feeding ADD count INT NULL COMMENT '领料数';
ALTER TABLE t_feeding ADD confirm_time DATETIME NULL COMMENT '确认时间';
ALTER TABLE t_feeding ADD confirm_user varchar(50) NULL COMMENT '确认人';
ALTER TABLE t_feeding ADD confirm_status INT NULL COMMENT '确认状态';

/****************** 2022.12/14 厂内标签记录  ****************/
CREATE TABLE `t_factory_label` (
                                   `id` int(11) NOT NULL AUTO_INCREMENT,
                                   `factory_material_number` varchar(50) NOT NULL COMMENT '厂内料号',
                                   `custom_material_number` varchar(50) NOT NULL COMMENT '客户料号',
                                   `custom_id` varchar(50) NOT NULL COMMENT '客户编码',
                                   `production_date` date NOT NULL COMMENT '生产日期',
                                   `quantity` int(11) NOT NULL COMMENT '数量',
                                   `create_time` datetime NOT NULL,
                                   `create_user` varchar(32) CHARACTER SET utf8 DEFAULT NULL,
                                   `update_time` datetime NOT NULL,
                                   `update_user` varchar(32) CHARACTER SET utf8 DEFAULT NULL,
                                   `package_code` varchar(50) NOT NULL COMMENT '标签编码',
                                   PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4;

/****************** 2023.1/13 tco投料  ****************/
ALTER TABLE t_feeding ADD order_quantity int(11) NULL COMMENT '订单数量';
ALTER TABLE t_feeding ADD order_id varchar(50) NOT NULL COMMENT '订单编码';

/************************ 2023.1/28 非扫码报工 ************************/
alter table t_pr_work_procedure add work_report_non_scan varchar(10) default '0' comment '非扫码报工标识';

alter table t_production_order_detail add work_report_non_scan varchar(10) default '0' comment '非扫码报工标识';

CREATE TABLE `t_non_scan_report` (
                                     `id` bigint(20) NOT NULL AUTO_INCREMENT,
                                     `report_id` varchar(20) NOT NULL COMMENT '报工ID',
                                     `order_id` varchar(32) NOT NULL COMMENT '订单ID',
                                     `material_production_code` varchar(20) NOT NULL COMMENT '物料编码',
                                     `work_procedure_id` varchar(64) NOT NULL COMMENT '工序id',
                                     `work_procedure_code` varchar(64) NOT NULL COMMENT '工序code',
                                     `work_procedure_name` varchar(64) NOT NULL COMMENT '工序名称',
                                     `ok_num` varchar(20) NOT NULL COMMENT 'ok数量',
                                     `ng_num` varchar(20) NOT NULL COMMENT 'ng数量',
                                     `report_time` datetime DEFAULT NULL COMMENT '报工时间',
                                     `report_user` varchar(32) DEFAULT NULL COMMENT '报工人',
                                     `gauge_code1` varchar(30) COMMENT '治具编号1',
                                     `gauge_code2` varchar(30) COMMENT '治具编号2',
                                     `gauge_code3` varchar(30) COMMENT '治具编号3',
                                     `gauge_code4` varchar(30) COMMENT '治具编号4',
                                     `gauge_code5` varchar(30) COMMENT '治具编号5',
                                     `gauge_code6` varchar(30) COMMENT '治具编号6',
                                     `gauge_code7` varchar(30) COMMENT '治具编号7',
                                     `gauge_code8` varchar(30) COMMENT '治具编号8',
                                     `gauge_code9` varchar(30) COMMENT '治具编号9',
                                     `gauge_code10` varchar(30) COMMENT '治具编号10',
                                     `gauge_code11` varchar(30) COMMENT '治具编号11',
                                     `gauge_code12` varchar(30) COMMENT '治具编号12',
                                     `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                     PRIMARY KEY (`id`),
                                     UNIQUE KEY `t_material_produce_report_report_id_uindex` (`report_id`,`deleted`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='非扫码报工表';

/****************** 2023.2/3 tco厂内标签  ****************/
ALTER TABLE t_material ADD is_project varchar(1) NULL COMMENT '是否专案';
CREATE TABLE `t_tco_factory_label` (
                                       `id` int(11) NOT NULL AUTO_INCREMENT,
                                       `factory_material_code` varchar(50) NOT NULL COMMENT '厂内料号',
                                       `machine_type` varchar(50) NOT NULL COMMENT '机种',
                                       `count` int(11) NOT NULL COMMENT '数量',
                                       `production_line` varchar(50) NOT NULL COMMENT '线别',
                                       `classes` varchar(50) NOT NULL COMMENT '班别',
                                       `print_time` date NOT NULL COMMENT '打印日期',
                                       `full_inspection` varchar(50) CHARACTER SET utf8 NOT NULL COMMENT '全检',
                                       `visual_inspection` varchar(50) CHARACTER SET utf8 NOT NULL COMMENT '目检',
                                       `gng` varchar(50) CHARACTER SET utf8 NOT NULL COMMENT 'GNG',
                                       `package_code` varchar(50) NOT NULL COMMENT '包装箱号',
                                       `create_user` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建人',
                                       `update_user` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '修改人',
                                       `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                       `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                       `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                       PRIMARY KEY (`id`),
                                       UNIQUE KEY `t_tco_factory_label_un` (`package_code`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COMMENT='tco厂内标签打印记录表';

/************************ 2023.2/8 良率预警明细表 ************************/
CREATE TABLE `t_yield_warn_detail` (
                                       `id` int(11) NOT NULL AUTO_INCREMENT,
                                       `warn_id` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '预警编码',
                                       `material_production_code` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '物料产品编码 / 产品序列号',
                                       `equipment_id` varchar(64) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '设备ID',
                                       `gauge_id` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '治具ID',
                                       `result` varchar(10) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '报工结果 1-OK 2-NG',
                                       `report_time` datetime DEFAULT NULL COMMENT '报工时间',
                                       `create_user` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
                                       `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                       `update_user` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '修改人',
                                       `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                       `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                       PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=5679317 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='良率预警明细表';


/************************ 2023.4/6 pda出货标签追溯表 ************************/
CREATE TABLE `t_pda_shipping_label` (
                                        `id` int(11) NOT NULL AUTO_INCREMENT,
                                        `custom_id` varchar(225) DEFAULT NULL COMMENT '客户id',
                                        `factory_code` varchar(225) DEFAULT NULL COMMENT '厂内标签编码',
                                        `custom_code` varchar(225) DEFAULT NULL COMMENT '客户标签编码',
                                        `custom_material_code` varchar(225) DEFAULT NULL COMMENT '客户料号',
                                        `custom_batch_code` varchar(225) DEFAULT NULL COMMENT '客户批次号',
                                        `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                        `create_user` varchar(50) DEFAULT NULL COMMENT '创建人',
                                        `update_user` varchar(50) DEFAULT NULL COMMENT '更新人',
                                        `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                        `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                        PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COMMENT='pda出货标签追溯表';

ALTER TABLE t_pda_shipping_label ADD reel_code varchar(225) NULL COMMENT '卷盘号';

ALTER TABLE t_factory_label ADD production_line varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '线别';

/************************ 2023.4/18 tco_lot字段添加 ************************/
ALTER TABLE `mes`.`t_material_produce_report_0` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_1` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_2` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_3` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_4` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_5` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_6` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_7` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_8` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_9` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_10` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_11` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_12` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_13` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_14` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_15` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_16` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_17` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_18` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_19` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_20` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_21` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_22` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_23` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_24` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_25` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_26` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_27` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_28` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_29` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_30` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_31` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_32` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_33` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_34` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_35` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_36` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_37` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_38` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_39` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_40` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_41` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_42` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_43` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_44` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_45` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_46` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_47` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_48` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_49` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_50` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_51` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_52` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_53` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_54` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_55` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_56` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_57` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_58` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_59` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_60` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_61` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_62` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_63` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_64` ADD COLUMN `tco_lot` varchar(64) NULL COMMENT '客户编号' AFTER `result`;

ALTER TABLE t_tco_factory_label ADD equipment_id varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备编号';
ALTER TABLE t_tco_factory_label ADD dc varchar(50) NOT NULL COMMENT 'DC';

ALTER TABLE t_factory_label ADD equipment_id varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '设备编号';
ALTER TABLE t_factory_label ADD dc varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'DC';


/************************ 2023.5/6 喷码重绘字段添加 ************************/
ALTER TABLE t_code_repaint ADD keep_work_procedure_code varchar(64) NULL COMMENT '保留至工序编码';

/************************ 2023.5/9 tco_lot字段修改 ************************/
ALTER TABLE `mes`.`t_material_produce_report_0` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_1` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_2` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_3` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_4` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_5` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_6` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_7` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_8` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_9` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_10` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_11` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_12` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_13` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_14` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_15` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_16` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_17` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_18` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_19` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_20` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_21` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_22` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_23` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_24` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_25` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_26` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_27` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_28` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_29` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_30` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_31` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_32` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_33` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_34` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_35` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_36` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_37` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_38` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_39` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_40` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_41` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_42` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_43` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_44` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_45` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_46` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_47` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_48` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_49` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_50` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_51` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_52` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_53` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_54` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_55` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_56` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_57` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_58` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_59` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_60` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_61` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_62` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_63` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;
ALTER TABLE `mes`.`t_material_produce_report_64` MODIFY COLUMN `tco_lot` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户编号' AFTER `result`;

/************************ 2023.5/24 投料字段新增 ************************/
ALTER TABLE mes.t_feeding ADD copper_plate_model varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '铜片类别';
ALTER TABLE mes.t_feeding ADD printed_quantity int(11) NULL COMMENT '已打印数量';
ALTER TABLE mes.t_feeding ADD deduction_of_remaining_quantity int(11) NULL COMMENT '已消耗数量';
ALTER TABLE mes.t_feeding MODIFY COLUMN printed_quantity int(11) DEFAULT 0 NULL COMMENT '已打印数量';
ALTER TABLE mes.t_feeding MODIFY COLUMN deduction_of_remaining_quantity int(11) DEFAULT 0 NULL COMMENT '已消耗数量';


CREATE TABLE `t_feeding_print_record` (
                                          `id` int(11) NOT NULL AUTO_INCREMENT,
                                          `finished_product_material_code` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '成品料号',
                                          `copper_plate_model` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '铜片类别',
                                          `print_time` date DEFAULT NULL COMMENT '日期',
                                          `classes` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '班次',
                                          `count` int(11) DEFAULT NULL COMMENT '数量',
                                          `material_code` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '原材料批次号',
                                          `qr_code` varchar(50) DEFAULT NULL COMMENT '二维码内容',
                                          `create_user` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建人',
                                          `update_user` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '修改人',
                                          `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                          `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                          `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                          `residue_count` int(11) DEFAULT NULL COMMENT '剩余数量',
                                          `deduction_of_remaining_quantity` int(11) DEFAULT '0' COMMENT '已消耗数量',
                                          `number` int(11) DEFAULT '0' COMMENT '打印次数',
                                          PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=131 DEFAULT CHARSET=utf8mb4 COMMENT='tco投料打印记录';

CREATE TABLE `t_material_model_comparison` (
                                               `id` int(11) NOT NULL AUTO_INCREMENT,
                                               `code` varchar(64) CHARACTER SET utf8 NOT NULL COMMENT '物料编码',
                                               `name` varchar(255) CHARACTER SET utf8 DEFAULT NULL COMMENT '物料名称',
                                               `model` varchar(100) NOT NULL COMMENT 'TCO型号',
                                               `bill_state` int(11) NOT NULL COMMENT '单据状态：1. 已审核   2. 未审核',
                                               `create_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建用户',
                                               `update_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '更新用户',
                                               `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                               `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                               `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                               PRIMARY KEY (`id`),
                                               UNIQUE KEY `t_material_model_comparison_un` (`code`,`deleted`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COMMENT='物料TCO型号对照表';

ALTER TABLE mes.t_material_produce_report_0 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_1 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_2 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_3 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_4 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_5 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_6 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_7 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_8 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_9 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_10 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_11 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_12 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_13 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_14 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_15 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_16 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_17 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_18 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_19 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_20 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_21 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_22 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_23 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_24 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_25 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_26 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_27 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_28 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_29 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_30 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_31 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_32 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_33 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_34 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_35 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_36 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_37 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_38 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_39 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_40 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_41 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_42 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_43 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_44 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_45 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_46 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_47 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_48 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_49 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_50 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_51 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_52 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_53 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_54 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_55 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_56 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_57 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_58 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_59 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_60 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_61 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_62 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_63 ADD production_date DATETIME NULL COMMENT '产品日期';
ALTER TABLE mes.t_material_produce_report_64 ADD production_date DATETIME NULL COMMENT '产品日期';
/************************ 2023.6/2 新增物料编码、发货数量 ************************/
ALTER TABLE mes.t_pda_shipping_label ADD material_code varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '物料编码';
ALTER TABLE mes.t_pda_shipping_label ADD shipment_quantity int(11) NULL COMMENT '发货数量';

/************************ 2023.6/6 新增TCO料号 ************************/
ALTER TABLE mes.t_feeding_print_record ADD shipment_item_no varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT 'TCO料号';
ALTER TABLE mes.t_feeding MODIFY COLUMN shipment_item_no varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT 'TCO料号';

/************************ 2023.7/31 新增TCO料号 ************************/
ALTER TABLE mes.t_material_batch DROP COLUMN is_shutdown;
ALTER TABLE mes.t_material_batch DROP COLUMN dot_number;
ALTER TABLE mes.t_material_batch ADD is_shutdown varchar(1) NULL COMMENT '是否停机清料(1:OK,0:NG)';
ALTER TABLE mes.t_material_batch ADD dot_number INT NULL COMMENT '点位数';

CREATE TABLE `t_shutdown_clean_material` (
                                             `id` int(11) NOT NULL AUTO_INCREMENT,
                                             `production_line_name` varchar(50) CHARACTER SET utf8 NOT NULL COMMENT '产线名称',
                                             `equipment_name` varchar(50) CHARACTER SET utf8 NOT NULL COMMENT '设备名称',
                                             `finished_product_material_code` varchar(50) CHARACTER SET utf8 NOT NULL COMMENT '成品料号',
                                             `shipment_item_no` varchar(50) CHARACTER SET utf8 NOT NULL COMMENT 'TCO料号',
                                             `shutdown_duration` int(11) NOT NULL COMMENT '停机时长',
                                             `create_user` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建人',
                                             `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                             `update_user` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '修改人',
                                             `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                             `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                             `start_time` datetime DEFAULT NULL COMMENT '停机开始时间',
                                             `end_time` datetime DEFAULT NULL COMMENT '停机结束时间',
                                             `production_line_id` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '产线编号',
                                             `equipment_id` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '设备id',
                                             PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COMMENT='停机清料表';

/************************ 2023.8/23 焊接返工表 ************************/
CREATE TABLE `t_weld_rework` (
                                 `id` bigint(20) NOT NULL AUTO_INCREMENT,
                                 `material_code` varchar(64) CHARACTER SET utf8 NOT NULL COMMENT '物料编码',
                                 `material_name` varchar(255) CHARACTER SET utf8 NOT NULL COMMENT '物料名称',
                                 `replace_dot` varchar(50) NOT NULL COMMENT '替换点位',
                                 `replace_dc` varchar(100) NOT NULL COMMENT '替换DC',
                                 `material_production_code` varchar(50) NOT NULL COMMENT '产品序列号',
                                 `create_user` varchar(32) DEFAULT NULL COMMENT '创建人',
                                 `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                 `update_user` varchar(32) DEFAULT NULL COMMENT '修改人',
                                 `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                 `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                 PRIMARY KEY (`id`),
                                 UNIQUE KEY `t_weld_rework_un` (`material_production_code`)
) ENGINE=InnoDB AUTO_INCREMENT=1694164035795283970 DEFAULT CHARSET=utf8mb4 COMMENT='焊接返工表';

-- mes.t_shutdown_clean_material_equipment definition

CREATE TABLE `t_shutdown_clean_material_equipment` (
                                                       `id` int(11) NOT NULL AUTO_INCREMENT,
                                                       `equipment_name` varchar(50) CHARACTER SET utf8 NOT NULL COMMENT '设备名称',
                                                       `equipment_id` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '设备id',
                                                       `start_time` datetime DEFAULT NULL COMMENT '停机开始时间',
                                                       `end_time` datetime DEFAULT NULL COMMENT '停机结束时间',
                                                       `status` varchar(1) DEFAULT NULL COMMENT '停机状态（1：是，0：否）',
                                                       `create_user` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建人',
                                                       `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                                       `update_user` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '修改人',
                                                       `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                                       `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                                       PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COMMENT='设备停机状态表';


ALTER TABLE t_feeding ADD hand_swing_tco int(11) DEFAULT 0 NOT NULL COMMENT '手动摆TCO数';
ALTER TABLE t_feeding ADD ng_count int(11) DEFAULT 0 NOT NULL COMMENT 'NG数量';

/***权限增加****/
INSERT INTO `mes`.`t_sys_permission`( `permission_id`, `parent_id`, `name`, `type`, `identification`, `path`, `sequence`, `enable_state`, `create_user`, `update_user`, `create_time`, `update_time`, `deleted`) VALUES ( '00019009', '0', '复判权限', '1', 'DoubleCheck', 'DoubleCheck', NULL, 1, '管理员', NULL, '2022-01-17 16:12:58', '2022-01-17 16:12:58', NULL);

/***物料表新增锁定字段****/
ALTER TABLE mes.t_material ADD is_lock varchar(1) DEFAULT 0 NULL COMMENT '是否锁定(1:锁定，0：未锁定)';
ALTER TABLE mes.t_box_number_management ADD is_lock varchar(1) DEFAULT 0 NULL COMMENT '是否锁定(1:锁定，0：未锁定)';

/***非A项目包装标签打印****/
-- mes.t_c0001_label definition

CREATE TABLE `t_c0001_label` (
                                 `id` int(11) NOT NULL AUTO_INCREMENT,
                                 `label_type` varchar(1) NOT NULL COMMENT '标签类别(1：内箱：金属，2：内箱：金属+PI，3：外箱)',
                                 `part_no` varchar(50) DEFAULT NULL COMMENT 'PartNo',
                                 `origin` varchar(50) DEFAULT NULL COMMENT 'from',
                                 `destination` varchar(50) DEFAULT NULL COMMENT 'to',
                                 `factory_material_number` varchar(50) NOT NULL COMMENT '厂内料号',
                                 `custom_material_number` varchar(50) NOT NULL COMMENT '客户料号',
                                 `label_date` date NOT NULL COMMENT '标签日期',
                                 `quantity` int(11) NOT NULL COMMENT '数量',
                                 `serial_number` varchar(50) NOT NULL COMMENT '流水号',
                                 `create_user` varchar(32) DEFAULT NULL COMMENT '创建人',
                                 `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                 `update_user` varchar(32) DEFAULT NULL COMMENT '修改人',
                                 `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                 `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                 PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=53 DEFAULT CHARSET=utf8mb4 COMMENT='C0001标签记录';

-- mes.t_c0002_label definition
CREATE TABLE `t_c0002_label` (
                                 `id` int(11) NOT NULL AUTO_INCREMENT,
                                 `label_type` varchar(1) DEFAULT NULL COMMENT '标签类别(1：内箱,2：外箱)',
                                 `leed_free_from` varchar(50) DEFAULT NULL COMMENT 'Leed Free From',
                                 `destination` varchar(50) DEFAULT NULL COMMENT 'To',
                                 `pkg_id` varchar(50) DEFAULT NULL COMMENT 'PKG.ID',
                                 `der_or` varchar(50) DEFAULT NULL COMMENT 'PURCHASE.PR.DER.OR',
                                 `factory_material_number` varchar(50) NOT NULL COMMENT '厂内料号',
                                 `custom_material_number` varchar(60) NOT NULL COMMENT '客户料号',
                                 `label_date` datetime NOT NULL COMMENT '标签日期',
                                 `delivery_quantity` int(11) DEFAULT NULL COMMENT '发货数量',
                                 `package_quantity` int(11) DEFAULT NULL COMMENT '整箱数量',
                                 `inner_box_quantity` int(11) DEFAULT NULL COMMENT '内箱数量',
                                 `min_packaging_quantity` int(11) DEFAULT NULL COMMENT '最小包装数量',
                                 `current_package` int(11) DEFAULT NULL COMMENT '当前箱',
                                 `total_box_number` int(11) DEFAULT NULL COMMENT '总箱数',
                                 `is_bond` varchar(1) DEFAULT NULL COMMENT '是否报税(1：是，2：否)',
                                 `create_user` varchar(32) DEFAULT NULL COMMENT '创建人',
                                 `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                 `update_user` varchar(32) DEFAULT NULL COMMENT '修改人',
                                 `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                 `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                 PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=578 DEFAULT CHARSET=utf8mb4 COMMENT='C0002标签记录';
-- mes.t_c0015_label definition

CREATE TABLE `t_c0015_label` (
                                 `id` int(11) NOT NULL AUTO_INCREMENT,
                                 `label_type` varchar(4) DEFAULT NULL COMMENT '标签类别【WX-外箱；NX-内箱】',
                                 `mpn` varchar(100) DEFAULT NULL COMMENT 'MPN',
                                 `factory_material_number` varchar(50) NOT NULL COMMENT '厂内料号',
                                 `custom_material_number` varchar(60) NOT NULL COMMENT '客户料号',
                                 `supplier_code` varchar(60) NOT NULL COMMENT '供应商代码',
                                 `batch_number` varchar(20) NOT NULL COMMENT '批次号',
                                 `label_date` datetime NOT NULL COMMENT '生产日期',
                                 `packaging_quantity` int(10) NOT NULL COMMENT '包装数量',
                                 `serial_number` varchar(150) DEFAULT NULL COMMENT '流水号',
                                 `po_no` varchar(60) DEFAULT NULL COMMENT 'PO',
                                 `create_user` varchar(32) DEFAULT NULL COMMENT '打印人',
                                 `create_time` datetime DEFAULT NULL COMMENT '打印时间',
                                 `update_user` varchar(32) DEFAULT NULL COMMENT '修改人',
                                 `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                 `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                 PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=133 DEFAULT CHARSET=utf8mb4;

/***序列号编码规则表新增字段****/
ALTER TABLE mes.t_serial_number_rule ADD machine_type_code varchar(50) NULL COMMENT '机种代码';
ALTER TABLE mes.t_serial_number_rule ADD bus_bar_code varchar(50) NULL COMMENT 'BusBar厂商代码';
ALTER TABLE mes.t_serial_number_rule ADD flex_code varchar(50) NULL COMMENT 'Flex厂商代码';
ALTER TABLE mes.t_serial_number_rule ADD tco_code varchar(50) NULL COMMENT 'Tco厂商代码';
ALTER TABLE mes.t_serial_number_rule ADD rev_information varchar(50) NULL COMMENT 'Rev信息';
ALTER TABLE mes.t_serial_number_rule ADD product_time varchar(25) NULL COMMENT '生产日期';
ALTER TABLE mes.t_serial_number_rule ADD line_class varchar(5) NULL COMMENT '生产线体班别';
ALTER TABLE mes.t_serial_number_rule ADD serial_number_digit INTEGER NULL COMMENT '流水号位数';

-- mes.t_serial_number_marking definition

CREATE TABLE `t_serial_number_marking` (
                                           `id` int(11) NOT NULL AUTO_INCREMENT,
                                           `serial_number` varchar(50) DEFAULT NULL COMMENT '序列号',
                                           `order_id` varchar(32) CHARACTER SET utf8 NOT NULL COMMENT '订单编号',
                                           `material_code` varchar(64) CHARACTER SET utf8 NOT NULL COMMENT '物料编码',
                                           `product_time` varchar(25) DEFAULT NULL COMMENT '生产日期',
                                           `line_class` varchar(5) DEFAULT NULL COMMENT '生产线体班别',
                                           `status` int(11) NOT NULL DEFAULT '0' COMMENT '状态(0:未生效，1：已生效)',
                                           `time_stamp` bigint(20) DEFAULT NULL COMMENT '时间戳用来排序',
                                           `create_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建用户',
                                           `update_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '更新用户',
                                           `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                           `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                           `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                           PRIMARY KEY (`id`),
                                           UNIQUE KEY `t_serial_number_marking_un` (`serial_number`,`deleted`)
) ENGINE=InnoDB AUTO_INCREMENT=41688 DEFAULT CHARSET=utf8mb4 COMMENT='序列号喷码记录';

/***治具表新增穴数、所属工序、所属机种、保养预警阈值、制作日期、图纸、量测数据字段****/
ALTER TABLE mes.t_gauge ADD cavity int(11) DEFAULT NULL COMMENT '穴数';
ALTER TABLE mes.t_gauge ADD procedure_code varchar(30) DEFAULT NULL COMMENT '所属工序编码';
ALTER TABLE mes.t_gauge ADD procedure_name varchar(200) DEFAULT NULL COMMENT '所属工序';
ALTER TABLE mes.t_gauge ADD machine_code varchar(30) DEFAULT NULL COMMENT '所属机种编码';
ALTER TABLE mes.t_gauge ADD machine_name varchar(200) DEFAULT NULL COMMENT '所属机种';
ALTER TABLE mes.t_gauge ADD maintenance_warning_threshold int(11) DEFAULT NULL COMMENT '保养预警阈值';
ALTER TABLE mes.t_gauge ADD creation_date date DEFAULT NULL COMMENT '制造日期';
ALTER TABLE mes.t_gauge ADD gauge_sheet_name varchar(60) DEFAULT NULL COMMENT '治具图纸上传名称';
ALTER TABLE mes.t_gauge ADD gauge_sheet_address varchar(200) DEFAULT NULL COMMENT '治具图纸上传地址';
ALTER TABLE mes.t_gauge ADD measurement_data_name varchar(60) DEFAULT NULL COMMENT '量测数据上传名称';
ALTER TABLE mes.t_gauge ADD measurement_data_address varchar(200) DEFAULT NULL COMMENT '量测数据上传地址';
ALTER TABLE mes.t_gauge ADD maintenance_start_time datetime DEFAULT NULL COMMENT '开始维修日期';
ALTER TABLE mes.t_gauge ADD accept_time date DEFAULT NULL COMMENT '验收时间';
ALTER TABLE mes.t_gauge ADD accept_name varchar(200) DEFAULT NULL COMMENT '验收人';
ALTER TABLE mes.t_gauge ADD sheet_code varchar(30) DEFAULT NULL COMMENT '图纸流水号';

/***治具保养表增加治具保养内容****/
ALTER TABLE mes.t_gauge_upkeep ADD upkeep_content varchar(200) DEFAULT NULL COMMENT '保养项内容';
/***mes.t_gauge_upkeep_items definition****/
CREATE TABLE `t_gauge_upkeep_items` (
                                        `id` int(11) NOT NULL AUTO_INCREMENT,
                                        `content` varchar(200) NOT NULL COMMENT '保养项内容',
                                        `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
                                        `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '修改人',
                                        `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                        `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                        `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                        PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COMMENT='治具保养项';

/***mes.t_gauge_spot_check_items definition****/
CREATE TABLE `t_gauge_spot_check_items` (
                                            `id` int(11) NOT NULL AUTO_INCREMENT,
                                            `spot_check_type` int(11) NOT NULL COMMENT '点检类别(1,日点检；2，月点检)',
                                            `content` varchar(200) NOT NULL COMMENT '点检项内容',
                                            `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
                                            `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '修改人',
                                            `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                            `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                            `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                            PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COMMENT='治具点检项';

/***mes.t_gauge_review definition****/
CREATE TABLE `t_gauge_review` (
                                  `id` int(11) NOT NULL AUTO_INCREMENT,
                                  `gauge_code` varchar(30) CHARACTER SET utf8 NOT NULL COMMENT '治具编号',
                                  `gauge_name` varchar(60) CHARACTER SET utf8 NOT NULL COMMENT '治具名称',
                                  `review_type` int(11) DEFAULT NULL COMMENT '审核类别：1、制造审核；2、品质审核；3、工程审核',
                                  `review_status` int(11) NOT NULL DEFAULT '2' COMMENT '审核状态：已审核、未审核',
                                  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '审核人',
                                  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '修改人',
                                  `create_time` datetime DEFAULT NULL COMMENT '审核时间',
                                  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=129 DEFAULT CHARSET=utf8mb4 COMMENT='治具审核表';

/***mes.t_gauge_accept definition****/
CREATE TABLE `t_gauge_accept` (
                                  `id` int(11) NOT NULL AUTO_INCREMENT,
                                  `gauge_code` varchar(30) CHARACTER SET utf8 NOT NULL COMMENT '治具编号',
                                  `gauge_name` varchar(60) CHARACTER SET utf8 NOT NULL COMMENT '治具名称',
                                  `accept_file_name` varchar(100) DEFAULT NULL COMMENT '验收文件名称',
                                  `accept_file_address` varchar(200) DEFAULT NULL COMMENT '验收文件地址',
                                  `original_file_name` varchar(30) DEFAULT NULL COMMENT '原文件名称',
                                  `accept_time` datetime DEFAULT NULL COMMENT '验收时间',
                                  `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '操作人',
                                  `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '修改人',
                                  `create_time` date DEFAULT NULL COMMENT '操作时间',
                                  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COMMENT='治具验收记录';

/***mes.t_gauge_engineer definition****/
CREATE TABLE `t_gauge_engineer` (
                                    `id` int(11) NOT NULL AUTO_INCREMENT,
                                    `gauge_code` varchar(30) CHARACTER SET utf8 NOT NULL COMMENT '治具编号',
                                    `gauge_name` varchar(60) CHARACTER SET utf8 NOT NULL COMMENT '治具名称',
                                    `engineer_file_name` varchar(100) DEFAULT NULL COMMENT '工程试做文件名称',
                                    `engineer_file_address` varchar(200) DEFAULT NULL COMMENT '工程试做文件地址',
                                    `original_file_name` varchar(30) DEFAULT NULL COMMENT '原文件名称',
                                    `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '操作人',
                                    `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '修改人',
                                    `create_time` datetime DEFAULT NULL COMMENT '操作时间',
                                    `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                    PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COMMENT='工程试做记录表';

/***mes.t_gauge_spot_check_records definition****/
CREATE TABLE `t_gauge_spot_check_records` (
                                              `id` int(11) NOT NULL AUTO_INCREMENT,
                                              `gauge_code` varchar(30) NOT NULL COMMENT '治具编码',
                                              `gauge_name` varchar(60) NOT NULL,
                                              `spot_check_type` int(11) NOT NULL COMMENT '点检类别(1,日点检；2，月点检)',
                                              `spot_check_result` int(11) NOT NULL COMMENT '点检结果（1-OK；0-NG）',
                                              `work_procedure_code` varchar(30) CHARACTER SET utf8 NOT NULL COMMENT '工序编码',
                                              `work_procedure_name` varchar(200) CHARACTER SET utf8 DEFAULT NULL COMMENT '工序名称',
                                              `machine_type_id` varchar(30) CHARACTER SET utf8 NOT NULL COMMENT '机种编码',
                                              `machine_type_name` varchar(200) CHARACTER SET utf8 DEFAULT NULL COMMENT '机种名称',
                                              `reason` varchar(200) NOT NULL COMMENT '原因',
                                              `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
                                              `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '修改人',
                                              `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                              `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                              `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                              PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COMMENT='点检记录表';

/***mes.t_gauge_upkeep_warning definition****/
CREATE TABLE `t_gauge_upkeep_warning` (
                                          `id` int(11) NOT NULL AUTO_INCREMENT,
                                          `gauge_code` varchar(50) CHARACTER SET utf8 NOT NULL COMMENT '冶具编码',
                                          `gauge_name` varchar(50) CHARACTER SET utf8 NOT NULL COMMENT '冶具名称',
                                          `warning_threshold` int(11) DEFAULT NULL COMMENT '预警阈值',
                                          `current_threshold` int(11) DEFAULT NULL COMMENT '当前阈值',
                                          `status` varchar(11) DEFAULT NULL COMMENT '预警状态（1-已保养；0-预警中）',
                                          `warning_time` datetime DEFAULT NULL COMMENT '预警时间',
                                          PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COMMENT='治具保养预警表';

/***mes.t_gauge_maintenance_warning definition****/
CREATE TABLE `t_gauge_maintenance_warning` (
                                               `id` int(11) NOT NULL AUTO_INCREMENT,
                                               `gauge_code` varchar(50) CHARACTER SET utf8 NOT NULL COMMENT '冶具编码',
                                               `gauge_name` varchar(50) CHARACTER SET utf8 NOT NULL COMMENT '冶具名称',
                                               `maintenance_start_time` datetime DEFAULT NULL COMMENT '开始维修时间',
                                               `timeout_duration` int(11) NOT NULL COMMENT '超时时长',
                                               `status` varchar(11) DEFAULT NULL COMMENT '预警状态（1-已完成；0-预警中）',
                                               `warning_time` datetime DEFAULT NULL COMMENT '预警时间',
                                               PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COMMENT='治具维修预警表';

/***mes.t_gauge_sheet definition****/
CREATE TABLE `t_gauge_sheet` (
                                 `id` int(11) NOT NULL AUTO_INCREMENT,
                                 `sheet_code` varchar(30) CHARACTER SET utf8 NOT NULL COMMENT '图纸编号',
                                 `sheet_name` varchar(60) CHARACTER SET utf8 NOT NULL COMMENT '图纸名称',
                                 `sheet_file_address` varchar(200) DEFAULT NULL COMMENT '图纸文件地址',
                                 `original_file_name` varchar(30) DEFAULT NULL COMMENT '原文件名称',
                                 `create_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '上传人',
                                 `update_user` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '修改人',
                                 `create_time` datetime DEFAULT NULL COMMENT '上传时间',
                                 `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                 `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                 PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=32 DEFAULT CHARSET=utf8mb4 COMMENT='治具图纸';


ALTER TABLE mes.t_feeding_print_record ADD swing_count int(11) DEFAULT 0 NOT NULL COMMENT '摆放数量';
ALTER TABLE mes.t_feeding_print_record ADD ng_count int(11) DEFAULT 0 NOT NULL COMMENT 'NG数量';

-- mes.t_laser_point definition

CREATE TABLE `t_laser_point` (
                                 `id` bigint(20) NOT NULL AUTO_INCREMENT,
                                 `equipment_id` varchar(50) DEFAULT NULL COMMENT '设备id',
                                 `gauge_code` varchar(50) DEFAULT NULL COMMENT '治具编码',
                                 `material_production_code` varchar(20) NOT NULL COMMENT '物料产品编码 / 产品序列号',
                                 `point_id` varchar(32) DEFAULT NULL COMMENT '点位',
                                 `tag` varchar(10) NOT NULL DEFAULT '1' COMMENT '摆放位置',
                                 `report_count` int(11) DEFAULT NULL COMMENT '报工总次数',
                                 `create_user` varchar(32) DEFAULT NULL COMMENT '创建人',
                                 `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                 `update_user` varchar(32) DEFAULT NULL COMMENT '修改人',
                                 `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                 `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                 PRIMARY KEY (`id`),
                                 UNIQUE KEY `unique` (`material_production_code`,`point_id`,`deleted`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='3514焊接线激光焊接点位信息';

-- mes.t_ccd_report definition
CREATE TABLE `t_ccd_report` (
                                `id` int(11) NOT NULL AUTO_INCREMENT,
                                `material_production_code` varchar(20) NOT NULL COMMENT '物料产品编码 / 产品序列号',
                                `equipment_id` varchar(64) CHARACTER SET utf8 DEFAULT NULL COMMENT '设备ID',
                                `gauge_code` varchar(50) DEFAULT NULL COMMENT '治具编码',
                                `point_id` varchar(32) DEFAULT NULL COMMENT '点位',
                                `tag` varchar(10) NOT NULL COMMENT '摆放位置',
                                `result` int(11) DEFAULT NULL COMMENT '图片判断结果【1-OK;0-NG】',
                                `file_address` varchar(1024) DEFAULT NULL COMMENT '图片路径',
                                `total_point` int(11) DEFAULT NULL COMMENT '总点位数',
                                `create_user` varchar(32) DEFAULT NULL COMMENT '创建人',
                                `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                `update_user` varchar(32) DEFAULT NULL COMMENT '修改人',
                                `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COMMENT='3514CCD点位信息';

-- mes.t_solder_pad_material_point definition

CREATE TABLE `t_solder_pad_material_point` (
                                               `id` bigint(20) NOT NULL AUTO_INCREMENT,
                                               `material_production_code` varchar(20) NOT NULL COMMENT '物料产品编码 / 产品序列号',
                                               `result` tinyint(4) NOT NULL COMMENT '报工结果【1-OK;0-NG】',
                                               `operation_type` char(1) NOT NULL DEFAULT '1' COMMENT '操作类型【1-初判;2-复判】',
                                               `point_id` varchar(32) DEFAULT NULL COMMENT '点位',
                                               `extra_info` varchar(2048) DEFAULT NULL COMMENT '额外信息(点位信息、结果、图片路径)',
                                               `report_count` int(11) DEFAULT NULL COMMENT '报工总次数',
                                               `create_user` varchar(32) DEFAULT NULL COMMENT '创建人',
                                               `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                               `update_user` varchar(32) DEFAULT NULL COMMENT '修改人',
                                               `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                               `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                               PRIMARY KEY (`id`),
                                               KEY `t_solder_pad_material_point_material_production_code_IDX` (`material_production_code`,`point_id`,`operation_type`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=12655501 DEFAULT CHARSET=utf8mb4 COMMENT='焊盘校验序列号点位报工表';


ALTER TABLE mes.t_gauge_upkeep_items ADD file_address varchar(200) NULL COMMENT 'SOP文件地址';
ALTER TABLE mes.t_gauge ADD category varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '治/模具类别：1 治具、2 模具';

ALTER TABLE mes.t_gauge_upkeep_items ADD file_address varchar(200) NULL COMMENT 'SOP文件地址';
-- mes.t_warning_config definition
CREATE TABLE `t_warning_config` (
                                    `id` int(11) NOT NULL AUTO_INCREMENT,
                                    `warning_time_interval` int(11) NOT NULL COMMENT '预警时间间隔',
                                    `warning_low_limit` int(11) NOT NULL COMMENT '预警数量下限',
                                    `create_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建用户',
                                    `update_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '更新用户',
                                    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                    `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                    `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                    PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=35 DEFAULT CHARSET=utf8mb4 COMMENT='预警配置表';

-- mes.t_warning_email definition
CREATE TABLE `t_warning_email` (
                                   `id` int(11) NOT NULL AUTO_INCREMENT,
                                   `email_user` varchar(20) NOT NULL COMMENT '被通知人姓名',
                                   `email` varchar(40) NOT NULL COMMENT '邮箱',
                                   `create_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建用户',
                                   `update_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '更新用户',
                                   `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                   `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                   `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                   PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=30 DEFAULT CHARSET=utf8mb4 COMMENT='预警邮件通知人信息';

-- mes.t_warning_permissions definition
CREATE TABLE `t_warning_permissions` (
                                         `id` int(11) NOT NULL,
                                         `user_id` varchar(32) NOT NULL COMMENT '用户id',
                                         `user_name` varchar(32) NOT NULL COMMENT '用户姓名',
                                         `permissions` varchar(20) DEFAULT NULL COMMENT '权限1.模治具预警\n2.工序良率预警\n3.良率预警趋势图\n',
                                         `create_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建用户',
                                         `update_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '更新用户',
                                         `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                         `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                         `deleted` tinyint(4) DEFAULT '0' COMMENT '删除标识',
                                         PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预警权限表';

-- mes.t_warning_statistics definition
CREATE TABLE `t_warning_statistics` (
                                        `id` int(11) NOT NULL AUTO_INCREMENT,
                                        `code` varchar(64) NOT NULL COMMENT '工序编码',
                                        `name` varchar(64) CHARACTER SET utf8 NOT NULL COMMENT '工序名称',
                                        `machine_code` varchar(30) CHARACTER SET utf8 DEFAULT NULL COMMENT '机种编码',
                                        `machine_name` varchar(200) CHARACTER SET utf8 DEFAULT NULL COMMENT '机种名称',
                                        `low_limit` int(11) DEFAULT NULL COMMENT '良率预警值下限',
                                        `warning_value` int(11) DEFAULT NULL COMMENT '良率值',
                                        `ok_number` int(11) DEFAULT NULL COMMENT '良品数',
                                        `ng_number` int(11) DEFAULT NULL COMMENT '不良数',
                                        `is_warning` int(11) DEFAULT NULL COMMENT '是否预警：1. 是   2. 否',
                                        `value_period` varchar(100) DEFAULT NULL COMMENT '取值时间段',
                                        `create_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建用户',
                                        `update_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '更新用户',
                                        `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                        `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                        `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                        PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2728 DEFAULT CHARSET=utf8mb4 COMMENT='预警统计表';

/***工序表新增是否预警工序，良率下限，是否计算复判字段****/
ALTER TABLE mes.t_work_procedure ADD warning_procedure int(11) DEFAULT NULL COMMENT '预警工序：1. 是   2. 否';
ALTER TABLE mes.t_work_procedure ADD low_limit double  DEFAULT NULL COMMENT '良率下限(%)';
ALTER TABLE mes.t_work_procedure ADD calculate_re_judgment int(11) DEFAULT NULL COMMENT '是否计算复判:1. 是   2. 否';

-- mes.t_warning_day_statistics definition
CREATE TABLE `t_warning_day_statistics` (
                                            `id` int(11) NOT NULL AUTO_INCREMENT,
                                            `code` varchar(64) NOT NULL COMMENT '工序编码',
                                            `name` varchar(64) CHARACTER SET utf8 NOT NULL COMMENT '工序名称',
                                            `machine_code` varchar(30) CHARACTER SET utf8 DEFAULT NULL COMMENT '机种编码',
                                            `machine_name` varchar(200) CHARACTER SET utf8 DEFAULT NULL COMMENT '机种名称',
                                            `warning_ng_value` int(11) DEFAULT NULL COMMENT '不良率值',
                                            `ok_number` int(11) DEFAULT NULL COMMENT '良品数',
                                            `ng_number` int(11) DEFAULT NULL COMMENT '不良数',
                                            `create_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建用户',
                                            `update_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '更新用户',
                                            `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                            `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                            `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                            PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='良率预警每日统计表';

/***治具保养预警表增加模治具类别字段****/
ALTER TABLE `mes`.`t_gauge_upkeep_warning`
ADD COLUMN `category` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '治/模具类别：1 治具、2 模具' AFTER `warning_time`;

/***良率预警保留两位小数****/
ALTER TABLE `mes`.`t_warning_day_statistics`
MODIFY COLUMN `warning_ng_value` double NULL DEFAULT NULL COMMENT '不良率值' AFTER `machine_name`;
-- mes.t_cu_records definition


CREATE TABLE `t_serial_number_marking_config` (
                                                  `id` int(11) NOT NULL AUTO_INCREMENT,
                                                  `material_code` varchar(64) CHARACTER SET utf8 NOT NULL COMMENT '物料编码',
                                                  `plain_code_pre` varchar(50) DEFAULT NULL COMMENT '明码前缀',
                                                  `category` varchar(1) DEFAULT NULL COMMENT '类别：1--一行明码(固定英文+年月日)；2--两行明码(固定英文;年月日)；3--两行明码(YB+年;月日)',
                                                  `product_time` varchar(25) DEFAULT NULL COMMENT '生产日期(类型有yyMMdd、yMMdd、ywwd)',
                                                  `create_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建用户',
                                                  `update_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '更新用户',
                                                  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                                  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                                  `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                                  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COMMENT='喷码配置表';
CREATE TABLE `t_cu_records` (
                                `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
                                `order_id` varchar(32) DEFAULT NULL COMMENT '订单ID',
                                `material_code` varchar(32) DEFAULT NULL COMMENT '物料编码',
                                `device_code` varchar(32) DEFAULT NULL COMMENT '设备编码',
                                `gauge_code` varchar(32) DEFAULT NULL COMMENT '治具编码',
                                `production_line` varchar(32) DEFAULT NULL COMMENT '产线',
                                `material_label` varchar(150) DEFAULT NULL COMMENT '原料标签',
                                `raw_material_code` varchar(32) DEFAULT NULL COMMENT '原料料号',
                                `raw_material_batch` varchar(32) DEFAULT NULL COMMENT '原料批次',
                                `raw_material_number` int(11) DEFAULT NULL COMMENT '原料数量',
                                `turnover_label` varchar(150) DEFAULT NULL COMMENT '周转标签',
                                `turnover_quantity` int(11) DEFAULT NULL COMMENT '周转数量',
                                `used_number` int(11) DEFAULT NULL COMMENT '使用数量',
                                `cross_order` char(1) DEFAULT '0' COMMENT '是否允许跨订单 0-否，1-是',
                                `create_user` varchar(20) DEFAULT NULL COMMENT '创建人',
                                `update_user` varchar(20) DEFAULT NULL COMMENT '修改人',
                                `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                `shift` varchar(5) DEFAULT NULL COMMENT '班次',
                                PRIMARY KEY (`id`),
                                KEY `INDEX_ORDER_ID` (`order_id`,`raw_material_batch`)
) ENGINE=InnoDB AUTO_INCREMENT=154 DEFAULT CHARSET=utf8mb4 COMMENT='冲Cu记录表';
-- mes.t_osp definition

CREATE TABLE `t_osp` (
                         `id` int(11) NOT NULL AUTO_INCREMENT,
                         `order_id` varchar(32) CHARACTER SET utf8 NOT NULL COMMENT '订单编号',
                         `material_code` varchar(32) CHARACTER SET utf8 NOT NULL COMMENT '物料编码',
                         `equipment_id` varchar(64) CHARACTER SET utf8 NOT NULL COMMENT '设备编号',
                         `production_line` varchar(20) CHARACTER SET utf8 NOT NULL COMMENT '产线',
                         `gauge_code` varchar(30) CHARACTER SET utf8 NOT NULL COMMENT '治具编码',
                         `classes` varchar(10) DEFAULT NULL COMMENT '班次',
                         `film_application_label` varchar(100) DEFAULT NULL COMMENT '贴膜周转标签',
                         `turnover_quantity` int(11) DEFAULT NULL COMMENT '周转数量',
                         `use_count` int(11) DEFAULT '0' COMMENT '使用数量',
                         `create_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建人',
                         `update_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '修改人',
                         `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                         `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                         `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                         PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COMMENT='OSP记录表';

-- mes.t_pi_records definition

CREATE TABLE `t_pi_records` (
                                `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
                                `order_id` varchar(32) DEFAULT NULL COMMENT '订单ID',
                                `material_code` varchar(32) DEFAULT NULL COMMENT '物料编码',
                                `device_code` varchar(32) DEFAULT NULL COMMENT '设备编码',
                                `gauge_code` varchar(32) DEFAULT NULL COMMENT '治具编码',
                                `production_line` varchar(32) DEFAULT NULL COMMENT '产线',
                                `material_label` varchar(150) DEFAULT NULL COMMENT '原料标签',
                                `raw_material_code` varchar(32) DEFAULT NULL COMMENT '原料料号',
                                `raw_material_batch` varchar(32) DEFAULT NULL COMMENT '原料批次',
                                `raw_material_number` int(11) DEFAULT NULL COMMENT '原料数量',
                                `turnover_label` varchar(150) DEFAULT NULL COMMENT '周转标签',
                                `turnover_quantity` int(11) DEFAULT NULL COMMENT '周转数量',
                                `used_number` int(11) DEFAULT NULL COMMENT '使用数量',
                                `cross_order` char(1) DEFAULT '0' COMMENT '是否允许跨订单 0-否，1-是',
                                `pi_type` char(1) DEFAULT 'A' COMMENT 'pi膜类别 A-正膜，B-反膜',
                                `create_user` varchar(20) DEFAULT NULL COMMENT '创建人',
                                `update_user` varchar(20) DEFAULT NULL COMMENT '修改人',
                                `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                `shift` varchar(5) DEFAULT NULL COMMENT '班次',
                                PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=86 DEFAULT CHARSET=utf8mb4 COMMENT='冲PI记录表';

-- mes.t_film_application definition

CREATE TABLE `t_film_application` (
                                      `id` int(11) NOT NULL AUTO_INCREMENT,
                                      `order_id` varchar(32) CHARACTER SET utf8 NOT NULL COMMENT '订单编号',
                                      `material_code` varchar(32) CHARACTER SET utf8 NOT NULL COMMENT '物料编码',
                                      `equipment_id` varchar(64) CHARACTER SET utf8 NOT NULL COMMENT '设备编号',
                                      `production_line` varchar(20) CHARACTER SET utf8 NOT NULL COMMENT '产线',
                                      `gauge_code` varchar(30) CHARACTER SET utf8 NOT NULL COMMENT '治具编码',
                                      `classes` varchar(10) DEFAULT NULL COMMENT '班次',
                                      `cu_label` varchar(100) DEFAULT NULL COMMENT 'Cu标签',
                                      `pi_positive_label` varchar(100) DEFAULT NULL COMMENT 'PI正膜标签',
                                      `pi_negative_label` varchar(100) DEFAULT NULL COMMENT 'PI反膜标签',
                                      `turnover_label` varchar(100) DEFAULT NULL COMMENT '周转标签',
                                      `turnover_quantity` int(11) DEFAULT NULL COMMENT '周转数量',
                                      `use_count` int(11) DEFAULT '0' COMMENT '使用数量',
                                      `create_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建人',
                                      `update_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '修改人',
                                      `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                      `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                      `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                      PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=149 DEFAULT CHARSET=utf8mb4 COMMENT='贴膜记录表';

-- mes.t_hot_pressing definition

CREATE TABLE `t_hot_pressing` (
                                  `id` int(11) NOT NULL AUTO_INCREMENT,
                                  `order_id` varchar(32) CHARACTER SET utf8 NOT NULL COMMENT '订单编号',
                                  `material_code` varchar(32) CHARACTER SET utf8 NOT NULL COMMENT '物料编码',
                                  `equipment_id` varchar(64) CHARACTER SET utf8 NOT NULL COMMENT '设备编号',
                                  `production_line` varchar(20) CHARACTER SET utf8 NOT NULL COMMENT '产线',
                                  `gauge_code` varchar(30) CHARACTER SET utf8 NOT NULL COMMENT '治具编码',
                                  `classes` varchar(10) DEFAULT NULL COMMENT '班次',
                                  `film_application_label` varchar(100) DEFAULT NULL COMMENT '贴膜周转标签',
                                  `turnover_quantity` int(11) DEFAULT NULL COMMENT '周转数量',
                                  `use_count` int(11) DEFAULT '0' COMMENT '使用数量',
                                  `create_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建人',
                                  `update_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '修改人',
                                  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                  `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=28 DEFAULT CHARSET=utf8mb4 COMMENT='热压记录表';

-- mes.t_punch_shape definition

CREATE TABLE `t_punch_shape` (
                                 `id` int(11) NOT NULL AUTO_INCREMENT,
                                 `order_id` varchar(32) CHARACTER SET utf8 NOT NULL COMMENT '订单编号',
                                 `material_code` varchar(32) CHARACTER SET utf8 NOT NULL COMMENT '物料编码',
                                 `equipment_id` varchar(64) CHARACTER SET utf8 NOT NULL COMMENT '设备编号',
                                 `production_line` varchar(20) CHARACTER SET utf8 NOT NULL COMMENT '产线',
                                 `gauge_code` varchar(30) CHARACTER SET utf8 NOT NULL COMMENT '治具编码',
                                 `classes` varchar(10) DEFAULT NULL COMMENT '班次',
                                 `film_application_label` varchar(100) DEFAULT NULL COMMENT '贴膜周转标签',
                                 `turnover_quantity` int(11) DEFAULT NULL COMMENT '周转数量',
                                 `use_count` int(11) DEFAULT '0' COMMENT '使用数量',
                                 `create_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建人',
                                 `update_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '修改人',
                                 `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                 `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                 `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                 PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COMMENT='冲外形记录表';

-- mes.t_material_gauge definition

CREATE TABLE `t_material_gauge` (
                                    `id` int(11) NOT NULL AUTO_INCREMENT,
                                    `material_code` varchar(64) NOT NULL COMMENT '物料编码',
                                    `material_name` varchar(255) DEFAULT NULL COMMENT '物料名称',
                                    `gauge_code` varchar(30) NOT NULL COMMENT '治具编号',
                                    `gauge_name` varchar(60) DEFAULT NULL COMMENT '治具名称',
                                    `create_user` varchar(20) DEFAULT NULL COMMENT '创建用户',
                                    `update_user` varchar(20) DEFAULT NULL COMMENT '更新用户',
                                    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                    `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                    `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                    PRIMARY KEY (`id`),
                                    UNIQUE KEY `material_gauge` (`material_code`,`gauge_code`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=8398 DEFAULT CHARSET=utf8 COMMENT='料号与磨具关系表';

CREATE TABLE `t_appearance_check` (
                                      `id` int(11) NOT NULL AUTO_INCREMENT,
                                      `order_id` varchar(32) NOT NULL COMMENT '订单ID',
                                      `material_code` varchar(32) NOT NULL COMMENT '物料编码 / 料号',
                                      `equipment_id` varchar(64) NOT NULL COMMENT '设备ID',
                                      `equipment_name` varchar(32) DEFAULT NULL COMMENT '设备名称',
                                      `production_line_id` varchar(32) DEFAULT NULL COMMENT '产线ID',
                                      `gauge_code` varchar(30) NOT NULL COMMENT '治具编号',
                                      `gauge_name` varchar(60) DEFAULT NULL COMMENT '治具名称',
                                      `shift` varchar(8) DEFAULT NULL COMMENT '班次：白，夜',
                                      `film_turnover_label` varchar(100) DEFAULT NULL COMMENT '贴膜周转标签',
                                      `turnover_label` varchar(100) DEFAULT NULL COMMENT '周转标签',
                                      `turnover_num` int(6) unsigned DEFAULT NULL COMMENT '周转数量',
                                      `use_num` int(6) unsigned DEFAULT NULL COMMENT '使用数量',
                                      `cu` int(2) unsigned DEFAULT NULL COMMENT 'cu',
                                      `create_user` varchar(20) DEFAULT NULL COMMENT '创建用户',
                                      `update_user` varchar(20) DEFAULT NULL COMMENT '更新用户',
                                      `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                      `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                      `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                      PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8516 DEFAULT CHARSET=utf8 COMMENT='外形校验记录表';

-- mes.t_cu_label definition

CREATE TABLE `t_cu_label` (
                              `id` bigint(20) NOT NULL AUTO_INCREMENT,
                              `material_production_code` varchar(20) NOT NULL COMMENT '物料产品编码 / 产品序列号',
                              `cu1` varchar(100) DEFAULT NULL COMMENT 'cu1标签',
                              `cu2` varchar(100) DEFAULT NULL COMMENT 'cu2标签',
                              `cu3` varchar(100) DEFAULT NULL COMMENT 'cu3标签',
                              `cu4` varchar(100) DEFAULT NULL COMMENT 'cu4标签',
                              `cu5` varchar(100) DEFAULT NULL COMMENT 'cu5标签',
                              `cu6` varchar(100) DEFAULT NULL COMMENT 'cu6标签',
                              `cu7` varchar(100) DEFAULT NULL COMMENT 'cu7标签',
                              `create_user` varchar(20) DEFAULT NULL COMMENT '创建人',
                              `update_user` varchar(20) DEFAULT NULL COMMENT '修改人',
                              `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                              `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                              `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                              PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COMMENT='cu标签';

ALTER TABLE mes.t_production_order ADD order_type varchar(10) DEFAULT 2 NOT NULL COMMENT '订单类别(1-NPI；2-量产)';
ALTER TABLE mes.t_production_order ADD relaxation_quantity INTEGER NULL COMMENT '放宽量';

CREATE TABLE `t_custom_switch` (
                                   `id` int(11) NOT NULL AUTO_INCREMENT,
                                   `category` varchar(25) DEFAULT NULL COMMENT '自定义类型',
                                   `status` varchar(100) DEFAULT NULL COMMENT '自定义状态',
                                   `description` varchar(100) DEFAULT NULL COMMENT '自定义说明',
                                   `create_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建用户',
                                   `update_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '更新用户',
                                   `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                   `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                   `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                   PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COMMENT='自定义状态说明表';

-- mes.t_equipment_warning definition
CREATE TABLE `t_equipment_warning` (
                                       `id` int(11) NOT NULL AUTO_INCREMENT,
                                       `equipment_id` varchar(64) CHARACTER SET utf8 NOT NULL COMMENT '设备编号',
                                       `equipment_name` varchar(50) CHARACTER SET utf8 NOT NULL COMMENT '设备名称',
                                       `warning_type` int(11) DEFAULT NULL COMMENT '异常类型（0-PLC、1-上位机、2-MES、3-人工上报、4-其他\r\n）',
                                       `warning_code` varchar(20) DEFAULT NULL COMMENT '异常编码',
                                       `warning_appearance` varchar(200) DEFAULT NULL COMMENT '异常现象',
                                       `warning_reason` varchar(200) DEFAULT NULL COMMENT '异常原因',
                                       `warning_solution` varchar(200) DEFAULT NULL COMMENT '解决方式',
                                       `request_data` text CHARACTER SET utf8 COMMENT '请求参数',
                                       `response_data` text CHARACTER SET utf8 COMMENT '返回结果',
                                       `error_message` varchar(2048) CHARACTER SET utf8 DEFAULT NULL COMMENT '异常描述',
                                       `update_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '修改人',
                                       `create_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建人',
                                       `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                       `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                       `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                       PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COMMENT='设备异常记录表';
-- mes.exam
CREATE TABLE `t_examination_scope` (
                                       `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                       `scope_id` varchar(8) NOT NULL COMMENT '范围编码',
                                       `scope_name` varchar(255) NOT NULL COMMENT '范围名称',
                                       `create_user` varchar(20) DEFAULT NULL COMMENT '创建用户',
                                       `update_user` varchar(20) DEFAULT NULL COMMENT '更新用户',
                                       `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                       `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                       `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                       PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='考察范围表';

CREATE TABLE `t_exam_question_bank` (
                                        `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                        `question_id` varchar(20) NOT NULL COMMENT '试题唯一标识',
                                        `question_type` varchar(1) NOT NULL COMMENT '试题类型(1图片题，2选择题，3判断题)',
                                        `scope_id` varchar(8) DEFAULT NULL COMMENT '考察范围编码',
                                        `question_content` text NOT NULL COMMENT '试题内容',
                                        `question_option` varchar(50) DEFAULT NULL COMMENT '试题选项',
                                        `is_multiple` varchar(1) DEFAULT NULL COMMENT '试题是否多选（1是0否）',
                                        `question_result` varchar(50) NOT NULL COMMENT '试题答案',
                                        `create_user` varchar(20) DEFAULT NULL COMMENT '创建用户',
                                        `update_user` varchar(20) DEFAULT NULL COMMENT '更新用户',
                                        `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                        `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                        `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                        PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='考试题库表';

CREATE TABLE `t_exam_paper` (
                                `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                `paper_id` varchar(15) NOT NULL COMMENT '试卷编码',
                                `paper_name` varchar(255) NOT NULL COMMENT '试卷名称',
                                `paper_config` json NOT NULL COMMENT '试卷配置',
                                `question_count` int(11) NOT NULL COMMENT '试题数量',
                                `exam_duration` int(11) NOT NULL COMMENT '答题时长（分钟）',
                                `status` varchar(1) DEFAULT '1' COMMENT '试卷状态(1-已创建，2-已发卷，3-已收卷)',
                                `user_count` int(11) DEFAULT '0' COMMENT '选择人数',
                                `pending_user_ids` text COMMENT '待分发的员工ID列表，逗号分隔',
                                `create_user` varchar(20) DEFAULT NULL COMMENT '创建用户',
                                `update_user` varchar(20) DEFAULT NULL COMMENT '更新用户',
                                `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='试卷表';

CREATE TABLE `t_exam_paper_question` (
                                         `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                         `paper_id` varchar(15) NOT NULL COMMENT '试卷编码',
                                         `question_id` varchar(20) NOT NULL COMMENT '试题唯一标识',
                                         `question_score` double(5,2) DEFAULT NULL COMMENT '试题分数',
  `create_user` varchar(20) DEFAULT NULL COMMENT '创建用户',
  `update_user` varchar(20) DEFAULT NULL COMMENT '更新用户',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '修改时间',
  `deleted` datetime DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='试卷题目关联表';

CREATE TABLE `t_exam_user` (
                               `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                               `user_id` varchar(255) NOT NULL COMMENT '用户ID',
                               `paper_id` varchar(15) DEFAULT NULL COMMENT '试卷编码',
                               `paper_name` varchar(255) NOT NULL COMMENT '试卷名称',
                               `question_count` int(11) NOT NULL COMMENT '试题数量',
                               `exam_duration` int(11) NOT NULL COMMENT '答题时长（分钟）',
                               `paper_status` varchar(1) NOT NULL DEFAULT '2' COMMENT '试卷状态(1-已创建，2-已发卷，3-已收卷)',
                               `exam_status` varchar(50) NOT NULL COMMENT '考试状态(1-未开始，2-进行中，3-已交卷)',
                               `start_time` datetime DEFAULT NULL COMMENT '考试开始时间',
                               `end_time` datetime DEFAULT NULL COMMENT '考试结束时间',
                               `create_user` varchar(20) DEFAULT NULL COMMENT '创建用户',
                               `update_user` varchar(20) DEFAULT NULL COMMENT '更新用户',
                               `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                               `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                               `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                               PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='个人试卷表';

CREATE TABLE `t_exam_user_score` (
                                     `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                     `user_id` varchar(50) NOT NULL COMMENT '员工ID',
                                     `user_name` varchar(50) DEFAULT NULL COMMENT '员工姓名',
                                     `phone` varchar(11) NOT NULL COMMENT '手机号',
                                     `paper_id` varchar(15) NOT NULL COMMENT '试卷编码',
                                     `paper_name` varchar(255) NOT NULL COMMENT '试卷名称',
                                     `score` decimal(5,2) NOT NULL COMMENT '得分',
                                     `exam_time` datetime NOT NULL COMMENT '考试完成时间',
                                     `create_user` varchar(20) DEFAULT NULL COMMENT '创建用户',
                                     `update_user` varchar(20) DEFAULT NULL COMMENT '更新用户',
                                     `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                     `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                     `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                     PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='员工成绩表';

CREATE TABLE `t_exam_answer` (
                                 `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                 `user_id` varchar(255) NOT NULL COMMENT '员工ID',
                                 `paper_id` varchar(15) NOT NULL COMMENT '试卷编码',
                                 `question_id` varchar(20) NOT NULL COMMENT '试题ID',
                                 `answer_content` text NOT NULL COMMENT '员工答案',
                                 `create_user` varchar(20) DEFAULT NULL COMMENT '创建用户',
                                 `update_user` varchar(20) DEFAULT NULL COMMENT '更新用户',
                                 `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                 `update_time` datetime DEFAULT NULL COMMENT '修改时间',
                                 `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                 PRIMARY KEY (`id`),
                                 KEY `idx_user_paper_question` (`user_id`,`paper_id`,`question_id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='员工答题表';

ALTER TABLE `mes`.`t_equipment_warning`
    ADD COLUMN `warning_time` datetime(0) NULL DEFAULT NULL COMMENT '异常时间' AFTER `error_message`;

CREATE TABLE `t_tco_resistance` (
                                    `id` int(11) NOT NULL AUTO_INCREMENT,
                                    `equipment_id` varchar(64) CHARACTER SET utf8 NOT NULL COMMENT '设备编号',
                                    `equipment_name` varchar(50) CHARACTER SET utf8 NOT NULL COMMENT '设备名称',
                                    `production_line_id` varchar(20) CHARACTER SET utf8 NOT NULL COMMENT '产线编号',
                                    `production_line_name` varchar(50) CHARACTER SET utf8 NOT NULL COMMENT '产线名称',
                                    `machine_type_id` varchar(20) CHARACTER SET utf8 NOT NULL COMMENT '机种id',
                                    `machine_type_name` varchar(50) CHARACTER SET utf8 NOT NULL COMMENT '机种名称',
                                    `resistance_upper_limit` double(5,2) NOT NULL COMMENT '电阻上限',
  `resistance_lower_limit` double(5,2) NOT NULL COMMENT '电阻下限',
  `create_user` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '更新人',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='TCO电测阻值规则';

CREATE TABLE `t_electrical_measurement` (
                                            `id` int(11) NOT NULL AUTO_INCREMENT,
                                            `equipment_id` varchar(64) CHARACTER SET utf8 NOT NULL COMMENT '设备编号',
                                            `equipment_name` varchar(50) CHARACTER SET utf8 NOT NULL COMMENT '设备名称',
                                            `production_line_id` varchar(20) CHARACTER SET utf8 NOT NULL COMMENT '产线编号',
                                            `production_line_name` varchar(50) CHARACTER SET utf8 NOT NULL COMMENT '产线名称',
                                            `machine_type_id` varchar(20) CHARACTER SET utf8 NOT NULL COMMENT '机种id',
                                            `machine_type_name` varchar(50) CHARACTER SET utf8 NOT NULL COMMENT '机种名称',
                                            `resistance_upper_limit` double(5,2) NOT NULL COMMENT '电阻上限',
  `resistance_lower_limit` double(5,2) NOT NULL COMMENT '电阻下限',
  `resistance_value` double(5,2) NOT NULL COMMENT '电阻值',
  `classes` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '班次',
  `result` tinyint(4) NOT NULL COMMENT '结果【1-OK;0-NG】',
  `create_user` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建人',
  `update_user` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '更新人',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` datetime DEFAULT NULL COMMENT '删除标识',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='TCO电测数据表';

CREATE TABLE `t_tco_gauge_machine` (
                                       `id` int(11) NOT NULL AUTO_INCREMENT,
                                       `gauge_code` varchar(30) CHARACTER SET utf8 NOT NULL COMMENT '治具编号',
                                       `gauge_name` varchar(60) CHARACTER SET utf8 NOT NULL COMMENT '治具名称',
                                       `machine_type_name` varchar(50) CHARACTER SET utf8 NOT NULL COMMENT '机种名称',
                                       `create_user` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建人',
                                       `update_user` varchar(50) CHARACTER SET utf8 DEFAULT NULL COMMENT '更新人',
                                       `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                       `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                       `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                       PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='TCO治具与机种关联表';

ALTER TABLE mes.t_examination_scope ADD machine_type_name varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '机种名称';
ALTER TABLE mes.t_exam_question_bank ADD machine_type_name varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '机种名称';
ALTER TABLE mes.t_shifts ADD material_code varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '料号';

CREATE TABLE `t_report_lock` (
                                 `id` bigint(20) NOT NULL AUTO_INCREMENT,
                                 `material_production_code` varchar(20) NOT NULL COMMENT '序列号',
                                 `create_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '创建人',
                                 `update_user` varchar(20) CHARACTER SET utf8 DEFAULT NULL COMMENT '修改人',
                                 `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                 `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                 `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                 PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='报工锁定表';

ALTER TABLE mes.t_scan_code_report ADD order_id varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '工单号';
ALTER TABLE mes.t_scan_code_report ADD package_number varchar(25) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '箱号流水';
ALTER TABLE mes.t_scan_code_report ADD unbind_sign tinyint(1) DEFAULT 0 NULL COMMENT '解绑标识，1 解绑 0 正常';
ALTER TABLE mes.t_scan_package_records ADD package_number varchar(25) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '箱号流水';

CREATE TABLE `t_pre_process_order_relation` (
                                                `id` int(11) NOT NULL AUTO_INCREMENT,
                                                `order_id` varchar(32) CHARACTER SET utf8 DEFAULT NULL COMMENT '生产订单ID',
                                                `pre_process_order_id` varchar(32) DEFAULT NULL COMMENT '前制程订单ID',
                                                `cu1` varchar(100) DEFAULT NULL COMMENT 'cu1标签',
                                                `cu2` varchar(100) DEFAULT NULL COMMENT 'cu2标签',
                                                `cu3` varchar(100) DEFAULT NULL COMMENT 'cu3标签',
                                                `cu4` varchar(100) DEFAULT NULL COMMENT 'cu4标签',
                                                `cu5` varchar(100) DEFAULT NULL COMMENT 'cu5标签',
                                                `cu6` varchar(100) DEFAULT NULL COMMENT 'cu6标签',
                                                `cu7` varchar(100) DEFAULT NULL COMMENT 'cu7标签',
                                                `create_user` varchar(20) DEFAULT NULL COMMENT '创建人',
                                                `update_user` varchar(20) DEFAULT NULL COMMENT '修改人',
                                                `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                                `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                                `deleted` datetime DEFAULT NULL COMMENT '删除标识',
                                                PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COMMENT='后制程订单关联表';


ALTER TABLE t_sys_user ADD COLUMN (
  email VARCHAR(255) NOT NULL COMMENT '用户邮箱',
  locked TINYINT(1) DEFAULT 0 COMMENT '锁定状态',
  login_attempts INT DEFAULT 0 COMMENT '登录错误次数'
);