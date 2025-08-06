package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum GaugeResponseCode implements ResponseCode {

    GAUGE_EXISTED("单据编码 %s 重复，请重新输入单据编码", 1),
    GAUGE_PRODUCTION_REVIEW_EXISTED("单据编号为 %s 的治具已经制造审核，不可重复制造审核", 1),
    GAUGE_QUALITY_REVIEW_EXISTED("单据编号为 %s 的治具已经品质审核，不可重复品质审核", 1),
    GAUGE_ENGINEERING_REVIEW_EXISTED("单据编号为 %s 的治具已经生计/工程审核，不可重复生计/工程审核", 1),
    GAUGE__REVIEW_NOT_EXISTED("单据编号为 %s 的治具未审核", 1),
    GAUGE_NAME_EXISTED("单据名称 %s 重复，请重新输入单据名称", 1),
    GAUGE_NOT_EXISTED("治具 %s 信息不存在", 1),
    GAUGE_SPOT_NOT_EXISTED("工序或机种 %s 对应治具信息不存在", 1),
    GAUGE_UPKEEP_NOT_EXISTED("治具 %s 保养记录信息不存在", 1),
    GAUGE_NOT_UPKEEP("点检失败！治具 %s 超两月未使用，请先保养", 1),
    GAUGE_NOT_REF_PROCEDURE_AND_MACHINE("点检失败！治具 %s 不属于对应机种或工序", 1),
    GAUGE_UNDER_MAINTENANCE("单据状态为 %s 的治具，治具状态为正常/待保养时才可保养", 1),
    GAUGE_MAINTENANCE_SUCCESS("单据状态为 %s 的治具，治具状态为保养中时才可结束保养", 1),
    GAUGE_NOT_REVIEWED("单据编号为 %s 的治具，单据状态为未审核，不可保养", 1),
    GAUGE_NOT_REPAIRED("单据编号为 %s 的治具，单据状态为未审核，不可维修", 1),
    GAUGE_NOT_SCRAP("单据编号为 %s 的治具，单据状态为未审核，不可报废", 1),
    GAUGE_NOT_USE_COUNT("单据编号为 %s 的治具，单据状态为未审核，不可维护", 1),
    GAUGE_STOP_UPKEEP_NOT_REVIEWED("单据编号为 %s 的治具，单据状态为未审核，不可结束保养", 1),
    GAUGE_STATUS_REVIEW_DELETE("治具 %s 状态为已审核, 不允许删除！", 1),
    MAINTAIN_CYCLE_ERROR("保养周期不合规，需大于0！", 1),
    GAUGE_USE_INFO_NOT_EXISTED("治具 %s 不存在,请前往治具管理页面创建", 1),
    GAUGE_CONTENT_EXISTED("该维修项已存在，请勿重复！", 1),
    GAUGE_UPKEEP_CONTENT_EXISTED("该保养项已存在，请勿重复！", 1),
    GAUGE_SPOT_CHECK_CONTENT_EXISTED("该点检项已存在，请勿重复！", 1),
    GAUGE_CAN_MAINTENANCE("治具状态为正常、待维修时，才可以进行维修！", 0),
    GAUGE_CAN_NOT_SCRAP("当治具状态为保养中、维修中时不可报废！", 0),
    GAUGE_CAN_NOT_REPEAT_SCRAP("当前治具已报废！", 0),
    GAUGE_IS_SCRAP_CAN_CONTINUED_USE("当治具状态为报废状态才可以续用！", 0),
    GAUGE_MAINTENANCE_RECORD_EXIST("请先进行维修确认！", 0),
    GAUGE_MAINTENANCE_RECORD_NOT_EXIST("请先进行结束维修！", 0),
    GAUGE_ACCEPT_NOT_EXISTED("验收记录不存在", 0),
    GAUGE_ENGINEER_NOT_EXISTED("工程试做记录不存在", 0),
    MATERIAL_GAUGE_EXISTED("物料编码和治具编码绑定关系重复", 1),
    ;

    GaugeResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.GAUGE.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;
}
