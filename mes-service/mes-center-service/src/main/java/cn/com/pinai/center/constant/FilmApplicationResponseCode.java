package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum FilmApplicationResponseCode implements ResponseCode {

    CHANGE_CU_LABEL("请先更换Cu标签", 0),
    CHANGE_PI_LABEL("请先更换Pi膜标签", 0),
    FILM_APPLICATION_LABEL_NOT_EXIST("未查到贴膜周转标签！", 1),
    HOT_PRESSING_LABEL_NOT_EXIST("未查到热压记录！", 1),
    OSP_LABEL_NOT_EXIST("未查到OSP记录！", 1),
    LABEL_ERROR_MATERIAL_CODE("该贴膜周转标签不属于该成品的原料！", 0),
    CU_LABEL_ERROR_MATERIAL_CODE("该Cu周转标签不属于该成品Cu原料！", 0),
    PI_POSITIVE_LABEL_ERROR_MATERIAL_CODE("该Pi正膜周转标签不属于该成品Pi膜原料！", 0),
    PI_NEGATIVE_LABEL_ERROR_MATERIAL_CODE("该Pi反膜周转标签不属于该成品Pi膜原料！", 0),
    LABEL_ERROR_ORDER("该贴膜周转标签不允许跨订单使用！", 0),
    CU_LABEL_ERROR_ORDER("该Cu周转标签不允许跨订单使用！", 0),
    PI_POSITIVE_LABEL_ERROR_ORDER("该Pi正膜周转标签不允许跨订单使用！", 0),
    PI_NEGATIVE_LABEL_ERROR_ORDER("该Pi反膜周转标签不允许跨订单使用！", 0),
    LABEL_EXCEEDING_TIME("该标签已超出48H，不可使用！", 0),
    LABEL_ERROR_RULE("该周转标签不符合先进先出规则！", 0),
    TURNOVER_QUANTITY_IS_USED("该标签周转数量已用完！", 0),
    SCAN_PI_POSITIVE_LABEL("请扫描正膜标签！", 0),
    SCAN_PI_NEGATIVE_LABEL("请扫描反膜标签！", 0),
    CU_LABEL_NOT_EXIST("未查到Cu周转标签！", 0),
    CHANGE_LABEL("请更换标签！", 0),
    CU_TURNOVER_NUM_ERROR("Cu %s OK数不得大于贴膜标签周转数量  %s ", 0),
    CU_RECORDS_EXISTED("冲Cu %s 信息不存在", 1),
    PI_RECORDS_EXISTED("冲Pi %s 信息不存在", 1),
    RECORDS_YES("单据编号 %s 已允许跨订单，无需再次更新！", 1),
    RECORDS_NO("单据编号 %s 已取消跨订单，无需再次更新！", 1),
    RECORDS_CROSS_ORDER_YES("单据编号 %s 允许跨订单成功！", 1),
    RECORDS_CROSS_ORDER_NO("单据编号 %s 取消跨订单成功！", 1),
    LABEL_NOT_EXIST("不存在48小时内的周转标签！", 0),
    PUNCH_SHAPE_NOT_EXIST("未查到冲外形记录！", 1),
    ;

    FilmApplicationResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.USER.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
