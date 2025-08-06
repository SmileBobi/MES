package cn.com.pinai.center.bean.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;

import static com.baomidou.mybatisplus.annotation.FieldFill.INSERT;
import static com.baomidou.mybatisplus.annotation.FieldFill.INSERT_UPDATE;
/**
 * 工时工序明细对象 t_man_hour_detail
 * @author pinai
 * @date 2024-08-22
 * @NotNull  主要用在基本数据类型上(Int，Integer，Double)
 * @NotBlank 检查约束 (字符串) 是不是Null还有被Trim的长度是否大于0,只对字符串,且会去掉前后空格.
 * @NotEmpty 检查(集合)约束元素是否为NULL或者是EMPTY
 * JsonIgnore
 */
@Data
@Accessors(chain = true)
@TableName("t_man_hour_detail")
public class TManHourDetail implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** null */
    @TableId(value = "id", type = IdType.AUTO)
    @NotNull(message = "ID不能为空")
    @ApiModelProperty(name = "id" , value = "null")
    private Long id;

    /** 所属版本 */
    @ApiModelProperty(name = "version" , value = "所属版本")
    @NotBlank(message = "所属版本不能为空")
    private String version;

    /** 工序code */
    @ApiModelProperty(name = "workProcedureCode" , value = "工序code")
    @NotBlank(message = "工序code不能为空")
    private String workProcedureCode;

    /** 工序名称 */
    @ApiModelProperty(name = "workProcedureName" , value = "工序名称")
    @NotBlank(message = "工序名称不能为空")
    private String workProcedureName;

    /** 工艺路线编号 */
    @ApiModelProperty(name = "processCode" , value = "工艺路线编号")
    @NotBlank(message = "工艺路线编号不能为空")
    private String processCode;

    /** 序号 */
    @ApiModelProperty(name = "serialNum" , value = "序号")
    @NotNull(message = "序号不能为空")
    private Integer serialNum;

    /** 非扫码报工标识 */
    @ApiModelProperty(name = "workReportNonScan" , value = "非扫码报工标识")
    private String workReportNonScan;

    /** 报工：0：bu需报工 1：需报工 */
    @ApiModelProperty(name = "workReport" , value = "报工：0：bu需报工 1：需报工")
    private Boolean workReport;

    /** 创建用户 */
    @ApiModelProperty(name = "createUser" , value = "创建用户")
    private String createUser;

    /** 更新用户 */
    @ApiModelProperty(name = "updateUser" , value = "更新用户")
    private String updateUser;

    /** 创建时间 */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @TableField(fill = INSERT)
    @ApiModelProperty(name = "createTime" , value = "创建时间",hidden=true)
    private Date createTime;

    /** 修改时间 */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @TableField(fill = INSERT_UPDATE)
    @ApiModelProperty(name = "updateTime" , value = "修改时间",hidden=true)
    private Date updateTime;

    /** 删除标识 */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @ApiModelProperty(name = "deleted" , value = "删除标识")
    private Date deleted;

    /** 标准工时 */
    @ApiModelProperty(name = "manHourNum" , value = "标准工时")
    private Long manHourNum;

    /** 标准产能 */
    @ApiModelProperty(name = "capacityNum" , value = "标准产能")
    private Long capacityNum;

    @ApiModelProperty(name = "materialCode" , value = "物料编码")
    private String materialCode;


}
