package cn.com.pinai.user.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum UserResponseCode implements ResponseCode {

    USER_EXISTED("当前用户名已存在", 0),
    LOGIN_TYPE_ERROR("登录类型%s异常", 1),
    LOGIN_EQUIPMENT_ID_IS_NULL("产线用户设备编号为空", 0),
    LOGIN_UNBIND_EQUIPMENT("用户请先退出原登录、解绑绑定%s设备", 1),
    LOGIN_EQUIPMENT_ERROR("登录用户设备%s异常", 1),
    LOGIN_BIND_EQUIPMENT_ERROR("登录绑定设备%s", 1),
    LOGIN_PRODUCTION_ERROR("产线用户请选择机台", 0),
    USER_PHONE_EXISTED("当前手机号%s已存在", 1),
    USER_EMAIL_EXISTED("当前邮箱%s已存在", 1),
    USER_NOT_EXISTED("当前用户%s不存在", 1),
    DELETE_SAME_ID("不能删除自己账号", 0),
    USER_OLD_PASSWORD_ERROR("用户原密码错误", 0),
    USER_REVIEW_SUCCESS("当前用户%s已经审核成功、不能删除", 1),
    BATCH_UNTREATED("操作 %s 未处理", 1),
    USER_ROLE_IS_NULL("当前用户没有角色",0),
    USER_PERMISSION_IS_NULL("当前用户没有权限",0),
    USER_IS_LOCKED("当前用户已被锁定",0),
    LOGIN_CODE_ERROR("密码无效。由于多次(最多三次)尝试失败，帐户被锁定!",0),
    ;

    UserResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.USER.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
