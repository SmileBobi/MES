package cn.com.pinai.user.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "工厂基本信息")
public class FactoryOutInfo extends CommonOutput {
    /**
     * id自增
     */
    private Long id;

    /**
     * 单据编号
     */
    private String code;

    /**
     * 工厂名称
     */
    private String name;

    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer status;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 审核时间
     */
    private Date checkTime;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;
}
