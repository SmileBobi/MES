package cn.com.pinai.center.bean.entity;

import lombok.Data;

/**
 * 治具绑定序列号校验详情
 *
 * @author sw
 * @date 2024/09/18
 */
@Data
public class ProductionCodeCheckDetailEntity {

    private String gaugeCode;

    private Boolean result;

    private String materialProductionCode;
}
