package cn.com.pinai.center.bean.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;

import static com.baomidou.mybatisplus.annotation.FieldFill.INSERT;
import static com.baomidou.mybatisplus.annotation.FieldFill.INSERT_UPDATE;

/**
 * 冲PI记录对象 t_pi_records
 * @author pinai
 * @date 2024-07-10
 * @NotNull  主要用在基本数据类型上(Int，Integer，Double)
 * @NotBlank 检查约束 (字符串) 是不是Null还有被Trim的长度是否大于0,只对字符串,且会去掉前后空格.
 * @NotEmpty 检查(集合)约束元素是否为NULL或者是EMPTY
 * JsonIgnore
 */
@Data
@Accessors(chain = true)
@TableName("t_pi_records")
public class TPiRecords implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    @TableId(value = "id", type = IdType.AUTO)
    @NotNull(message = "ID不能为空")
    @ApiModelProperty(name = "id" , value = "主键")
    private Long id;

    /** 订单ID */
    @ApiModelProperty(name = "orderId" , value = "订单ID")
    private String orderId;

    /** 物料编码 */
    @ApiModelProperty(name = "materialCode" , value = "物料编码")
    private String materialCode;

    /** 设备编码 */
    @ApiModelProperty(name = "deviceCode" , value = "设备编码")
    private String deviceCode;

    /** 治具编码 */
    @ApiModelProperty(name = "gaugeCode" , value = "治具编码")
    private String gaugeCode;

    /** 产线 */
    @ApiModelProperty(name = "productionLine" , value = "产线")
    private String productionLine;

    /** 原料标签 */
    @ApiModelProperty(name = "materialLabel" , value = "原料标签")
    private String materialLabel;

    /** 原料料号 */
    @ApiModelProperty(name = "rawMaterialCode" , value = "原料料号")
    private String rawMaterialCode;

    /** 原料批次 */
    @ApiModelProperty(name = "rawMaterialBatch" , value = "原料批次")
    private String rawMaterialBatch;

    /** 原料数量 */
    @ApiModelProperty(name = "rawMaterialNumber" , value = "原料数量")
    private Double rawMaterialNumber;

    /** 周转标签 */
    @ApiModelProperty(name = "turnoverLabel" , value = "周转标签")
    private String turnoverLabel;

    /** 周转数量 */
    @ApiModelProperty(name = "turnoverNumber" , value = "周转数量")
    private Double turnoverQuantity;

    /** 使用数量 */
    @ApiModelProperty(name = "usedNumber" , value = "使用数量")
    private Double usedNumber;

    /** 是否允许跨订单 0-否，1-是 */
    @ApiModelProperty(name = "crossOrder" , value = "是否允许跨订单 0-否，1-是")
    private String crossOrder;

    /** pi膜类别 1-正膜，2-反膜 */
    @ApiModelProperty(name = "piType" , value = "pi膜类别 1-正膜，2-反膜")
    private String piType;

    /** 创建人 */
    @ApiModelProperty(name = "createUser" , value = "创建人")
    @TableField(fill = INSERT)
    private String createUser;

    /** 修改人 */
    @ApiModelProperty(name = "updateUser" , value = "修改人")
    @TableField(fill = INSERT_UPDATE)
    private String updateUser;

    /** 创建时间 */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @TableField(fill = INSERT)
    @ApiModelProperty(name = "createTime" , value = "创建时间",hidden=true)
    private Date createTime;

    /** 更新时间 */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @TableField(fill = INSERT_UPDATE)
    @ApiModelProperty(name = "updateTime" , value = "更新时间",hidden=true)
    private Date updateTime;

    /** 删除标识 */
    @TableLogic
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @ApiModelProperty(name = "deleted" , value = "删除标识")
    private Date deleted;

    @ApiModelProperty(name = "shift" , value = "班次")
    private String shift;


}
