package cn.com.pinai.core.constant;

import lombok.Getter;

/**
 * 批处理响应代码
 *
 * @author pinai
 * @date 2022/01/05
 */
@Getter
public enum BatchHandleResponseCode implements ResponseCode {
    GET_SERVICE_IMPL_IS_NULL("获取业务%实现异常!", 1),
    INFO_IS_NULL("单据信息 %s 为空", 1),
    RESET_PASSWORD_SUCCESS("单据编号为%s，重置密码成功！", 1),
    RESET_PASSWORD_ERROR("单据编号为%s，重置密码失败！", 1),
    REVIEW_SUCCESS("单据编号为%s，审核成功！", 1),
    REVIEW_ALREADY_SUCCESS("单据编号%s已审核，无需再次审核！", 1),
    REVIEW_ERROR("单据编号为%s因未知原因审核失败，请知悉！", 1),
    AGAINST_REVIEW_SUCCESS("单据编号为%s，反审核成功！", 1),
    AGAINST_REVIEW_ALREADY_SUCCESS("单据编号%s状态为未审核，无需再次反审核！", 1),
    AGAINST_REVIEW_RELEVANCE("单据编号为%s，已被关联，不可反审核！", 1),
    AGAINST_REVIEW_ALREADY_REPORT("单据编号为%s，已报工，不可反审核！", 1),
    AGAINST_REVIEW_ERROR("单据编号为%s因未知原因反审核失败，请知悉！", 1),
    DELETE_SUCCESS("单据编号为%s，删除成功！", 1),
    DELETE_REVIEW("单据编号为%s，单据状态为未审核时才允许删除！", 1),
    DELETE_ASSOCIATED("单据编号为%s，已被关联，不可删除！", 1),
    DELETE_ERROR("单据编号为%s因未知原因删除失败，请知悉！", 1),
    ORDER_CLOSE_SUCCESS("单据编号为%s手动结案成功", 1),
    ORDER_CLOSE_ERROR("单据编号为%s手动结案失败", 1),
    ORDER_CLOSE_ALREADY_MANUAL("单据编号为%s已经手动结案！", 1),
    STATUS_EQUAL_SUCCESS_CAN_AGAINST_REVIEW("治具状态为正常时，才可以反审核！", 1),
    GAUGE_USE_COUNT_MAINTENANCE_FAIL("只有治具类别为非报工且治具状态为正常的才可以维护使用次数！", 1),
    GAUGE_USE_COUNT_MAINTENANCE_SUCCESS("单据编号为%维护使用次数成功", 1),
    USER_NO_PERMISSION("当前用户 %s 无审批权限", 1),
    USER_IS_REVIEW("当前用户 %s 当前用户所在部门已经审批通过，无需重复审批", 1),
    UPLOAD_REVIEW_SUCCESS("物料%s已审核，不支持追加文件！", 1),
    ;

    BatchHandleResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.BATCH.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
