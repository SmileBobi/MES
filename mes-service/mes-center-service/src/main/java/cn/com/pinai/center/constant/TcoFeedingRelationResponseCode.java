package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TcoFeedingRelationResponseCode implements ResponseCode {

    LENGTH_LIMIT("该料号只支持 %s 位的长度，请确认！", 1),
    MATERIAL_CODE_EXIST(" %s 该TCO料号已存在！", 1),
    FEEDING_ERROR_CONFIRM("单据编号 %s 已确认", 1),
    FEEDING_ERROR_CONFIRM_NOT_DELETE("单据编号 %s 已确认无法删除", 1),
    MODEL_NOT_MATCH("成品料号对应的TCO型号与本次收料型号不一致，请核对后再提交", 0),
    MODEL_NOT_CHECK("该成品料号与本次收料型号对应的关联关系未审核，请至物料TCO型号对照页面审核", 0),
    MATERIAL_MODEL_EXIST("该物料编码已存在！", 0),
    MORE_PRINT_QUANTITY("打印数量不得超过剩余可打印数！", 0),
    MORE_ZERO("存在打印数量不允许直接修改已消耗数量", 0),
    MORE_COUNT("已消耗数量不能大于领料数", 0),
    MORE_PRINT_COUNT("已消耗数量不能大于数量", 0),
    MATERIAL_BATCH_NOT_EXIST("该成品料号对应的产品批次信息不存在！", 0),
    NEW_FEED_NOT_EXIST("未查到最新投料记录！", 0),
    FEED_NOT_EXIST("未查到投料记录！", 0),
    CLEAN_MATERIAL("该设备中上次投料记录剩余可用数量为 %s ，请确认是否停机清料", 1),
    CLEAN_MATERIAL_NOT_SAME("本次投料原材料批次号与上一笔批次号不同，如需使用当前批次物料，请先停机清料！", 1),
    CLEAN_MATERIAL_NOT_END("当前停机清料未结束，请等待停机清料结束！", 1),
    SHIPMENTITEMNO_NOT_SAME("结转成品的TCO料号与选中记录的不一致！", 1),
    DATA_IS_NOT_EXIST("未找到投料数据",0),
    PRINT_DATA_IS_NOT_EXIST("未找到投料标签打印数据",0),
    FEEDING_NUM_IS_BIG("摆放数超出MES投料数",0),
    CLEAN_MATERIAL_NOT_EXIST("未查到该设备的停机清料信息",0),;

    private int initCode = 0;

    TcoFeedingRelationResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.TcoFeeding.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
