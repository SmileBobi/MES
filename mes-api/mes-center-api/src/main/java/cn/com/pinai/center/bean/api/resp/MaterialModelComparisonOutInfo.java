package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "物料TCO型号对照基本信息")
public class MaterialModelComparisonOutInfo extends CommonOutput {

    private Long id;
    /**
     * 物料编码
     */
    private String code;
    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer billState;
    /**
     * 物料名称
     */
    private String name;
    /**
     * TCO型号
     */
    private String model;
    /**
     * 创建人
     */

    private String createUser;
    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 条码长度限制
     */
    private Integer length;

    @ApiModelProperty(value = "修改人")
    private String updateUser;
}
