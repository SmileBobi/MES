package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum BasicDataResponseCode implements ResponseCode {

    FACTORY_EXISTED("当前工厂名已存在", 0),
    WORK_PROCEDURE_EXISTED("当前工序名已存在", 0),
    WORK_PROCEDURE_NOT_EXISTED("当前工序不存在", 0),
    MATERIAL_IS_EXISTED("物料 %s 已存在", 1),
    MATERIAL_IS_ERROR("物料 %s 与TCO料号 %s 不可一致", 1),
    TCO_MATERIAL_IS_EXISTED("TCO料号 %s 已存在", 1),
    MATERIAL_STATUS_FAIL("物料 %s 信息为空", 1),
    TCO_MATERIAL_STATUS_FAIL("TCO料号 %s 信息为空", 1) ,
    MATERIAL_STATUS_SUCCESS("物料 %s 已审核", 1),
    MATERIAL_NOT_CHECKED("物料 %s 未审核", 1),
    WORK_PROCEDURE_IS_EXISTED("工序 %s 已存在", 1),
    WORK_PROCEDURE_STATUS_FAIL("工序 %s 信息为空", 1),
    WORK_PROCEDURE_STATUS_SUCCESS("工序 %s 已审核", 1),
    WORK_PROCEDURE_NOT_CHECKED("工序 %s 未审核", 1),
    WORK_PROCEDURE_NOT_COMPLIANCE("工序 %s 不合规", 1),
    PROCESS_ROUTE_STEP_NUM_FAIL("工艺路线 %s 工序数异常", 1),
    PROCESS_ROUTE_STATUS_SUCCESS("工艺路线 %s 已审核", 1),
    PROCESS_ROUTE_STATUS_FAIL("工艺路线 %s 信息为空", 1),
    PROCESS_ROUTE_NAME_ATYPISM("工艺路线名称不一致", 1),
    PROCESS_ROUTE_MATERIAL_CODE_ATYPISM("工艺路线物料编码不一致", 1),
    PROCESS_ROUTE_STEP_NUM_ATYPISM("工艺路线工序数不一致", 1),
    PROCESS_ROUTE_STEP_NUM_INCORRECT("工艺路线工序数不正确", 1),
    PROCESS_ROUTE_NO_PREVIOUS_PROCESS("工序 %s 没有前道工序", 1),
    PROCESS_ROUTE_COVER_FAIL("工艺路线覆盖 %s 未知异常", 1),
    PROCESS_ROUTE_IS_EXISTED("物料编码 %s 对应工艺路线已存在", 1),
    EQUIPMENT_IS_NULL("设备 %s 信息为空", 1),
    EQUIPMENT_NOT_CHECKED("设备 %s 未审核", 1),
    TARGET_YIELD_EXISTED("当前日期目标产量已存在", 0),
    MACHINE_TYPE_IS_NULL("机种 %s 信息为空", 1),
    MACHINE_TYPE_IS_NO_CHECK("机种 %s 未审核", 1),
    PRODUCTION_ERROR_EXISTED("当前生产异常原因已存在", 0),
    PRODUCTION_ERROR_NOT_EXISTED("当前生产异常不存在", 0),
    PRODUCTION_ERROR_IS_ERROR("异常原因输入错误", 0),
    GAUGE_CODE_IS_NULL("治具编号不能为空", 0),
    PRODUCTION_CODE_IS_NULL("序列号不能为空", 0),
    GAUGE_CODE_IS_ERROR("治具编号 %s 未过站", 0),
    PRODUCTION_CODE_IS_ERROR("序列号 %s 未过站", 0),
    GAUGE_CODE_IS_NOT_EXIST("治具编号 %s 不存在", 0),
    GAUGE_CODE_STATUS_NOT_SUCCESS("治具编号 %s 未审核", 1),
    OLD_PRODUCTION_CODE_IS_NOT_EXIST("原序列号 %s 信息为空", 1),
    OLD_PRODUCTION_CODE_IS_EXIST("原序列号 %s 已被使用", 1),
    NEW_PRODUCTION_CODE_IS_EXIST("新序列号 %s 已被使用", 1),
    NEW_PRODUCTION_CODE_IS_NOT_EXIST("新序列号 %s 信息为空", 1),
    BATCH_2_NAME_IS_NULL("批次2名称不能为空", 0),
    BATCH_3_NAME_IS_NULL("批次3名称不能为空", 0),
    BATCH_4_NAME_IS_NULL("批次4名称不能为空", 0),
    DOSAGE_IS_ERROR("用量需大于0",0),
    TCO_MATERIAL_IS_NULL("未查询到TCO料号信息，请前往料号清单页面维护！",0),
    MATERIAL_BATCH_IS_NULL("未查询到产品批次数信息，请前往产品批次数页面维护！",0),
    SERIAL_NUMBER_RULE_IS_EXIST("该物料规则已存在！",0),
    FILE_NOT_EXISTS("文件不存在",0),
    FILE_INCORRECT("文件格式错误，请移至导入导出列表进行下载查看！",0),
    FILE_STRUCTURE_ERROR("文件内容与选择题格式不匹配！",0),
    TAG_NUM_IS_NOT_EXISTED("固定资产标签号 %s 不存在", 1),
    TAG_NUM_IS_EXISTED("该固定资产标签号 %s 已存在", 1),
    PHONE_EXIST("手机号 %s 已存在", 1),
    USER_EXIST("用户 %s 已存在", 1),
    WELD_BEFORE_REPORT_NOT_EXIST("焊接前明细表未查到该序列号信息", 0),
    CODE_IS_ERROR("序列号不符合编码规则", 0),
    POINT_INFO_REPEAT("序列号对应点位 %s 重复报工", 0),
    POINT_DATA_IS_NULL("点位信息不存在", 0),
    CODE_IS_NULL("请维护编码规则管理页面", 0),
    EMAIL_EXIST("该预警类型邮箱 %s 已存在", 1),
    EMAIL_NO_EXIST("该邮箱不存在", 0),
    INSPECT_ITEM_NOT_EXIST("校验项 %s 不存在", 1),
    FILM_TURNOVER_LABEL_NON_COMPLIANT("贴膜周转标签不合规", 0),
    FILM_TURNOVER_LABEL_ERROR_1("该贴膜周转标签不属于该成品的原料", 0),
    FILM_TURNOVER_LABEL_ERROR_2("该贴膜周转标签不允许跨订单使用", 0),
    FILM_TURNOVER_LABEL_ERROR_3("该贴膜周转标签不属于该成品的原料", 0),
    LASER_POINT_NOT_EXIST("治具编号 %s 激光焊接未报工",1),
    CHECK_DATA_IS_NULL("校验数据不能为空", 0),
    SERIAL_NUMBER_MARKING_EFFECTUATE("更新条码状态成功", 0),
    SERIAL_NUMBER_MARKING_FAIL("更新条码状态失敗", 0),
    PRODUCTION_CODE_IS_NOT_TWO("该治具 %s 未绑定两个序列号，请检查！", 0),
    LOWER_LIMIT_NOT_GREATER_THAN_UPPER_LIMIT("下限不可以大于上限", 0),
    EMAIL_IS_NULL("收件人信息不存在，请维护", 0),
    TCO_RESISTANCE_EXIST("该机种阻值规则已存在", 0),
    TCO_RESISTANCE_RULE_IS_NULL(" %s 机种阻值规则不存在", 1),
    TCO_GAUGE_MACHINE_EXIST("该关联关系已存在,无法重复新增!", 0),
    MATERIAL_CODE_NOT_EXIST("物料编码 %s 不存在,请检查物料编码输入是否正确", 1),
    SIZE_CONTROL_NOT_EXIST("尺寸管控规则不存在,请检查制造站别、尺寸标准输入是否有误并检查尺寸管控规则中是否存在该条规则!", 0),
    PULL_CONTROL_NOT_EXIST("拉力管控规则不存在,请检查制造站别、拉力标准输入是否有误并检查拉力管控规则中是否存在该条规则!", 0),
    TORSION_CONTROL_NOT_EXIST("扭力管控规则不存在,请检查制造站别、扭力标准输入是否有误并检查扭力管控规则中是否存在该条规则!", 0),
    EXCEL_MATERIAL_CODE_NOT_EXIST("物料编码不得为空",0),
    EXCEL_PRODUCE_NOT_EXIST("制造站别不能为空",0),
    EXCEL_SIZE_STANDARD_NOT_EXIST("尺寸标准不能为空",0),
    EXCEL_PULL_STANDARD_NOT_EXIST("拉力标准不能为空",0),
    EXCEL_TORSION_STANDARD_NOT_EXIST("扭力标准不能为空",0),
    EXCEL_STANDARD_NAME_NOT_EXIST("标准名称不能为空",0),
    EXCEL_TEST_VALUE_NOT_EXIST("测试值不能为空",0),
    EXCEL_TCO_DC_NOT_EXIST("tcoDc不能为空",0),
    EXCEL_TEST_TIME_NOT_EXIST("测试时间不能为空",0),
    FILM_TURNOVER_LABEL_REPEAT("多个贴膜周转标签不可重复，请知悉！", 0);


    BasicDataResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.USER.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
