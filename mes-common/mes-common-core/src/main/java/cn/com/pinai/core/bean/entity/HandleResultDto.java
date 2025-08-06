package cn.com.pinai.core.bean.entity;

import lombok.Data;

import java.util.Date;

/**
 * 处理结果返回集
 */
@Data
public class HandleResultDto {

    /**
     * 操作
     */
    private String operation;
    /**
     * 状态（HandleResultType）：success：成功   fail：失败
     */
    private String result;
    /**
     * 信息
     */
    private String info;
}
