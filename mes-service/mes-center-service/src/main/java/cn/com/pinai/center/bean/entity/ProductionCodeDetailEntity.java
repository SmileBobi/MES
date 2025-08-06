package cn.com.pinai.center.bean.entity;

import lombok.Data;

/**
 * 治具绑定序列号详情
 *
 * @author sw
 * @date 2024/07/18
 */
@Data
public class ProductionCodeDetailEntity {

    private String gaugeCode;

    private String position;

    private String materialProductionCode;
}
