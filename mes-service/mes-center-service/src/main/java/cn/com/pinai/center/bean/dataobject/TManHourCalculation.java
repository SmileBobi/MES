package cn.com.pinai.center.bean.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import static com.baomidou.mybatisplus.annotation.FieldFill.INSERT;
import static com.baomidou.mybatisplus.annotation.FieldFill.INSERT_UPDATE;
/**
 * 工时人力计算对象 t_man_hour_calculation
 * @author pinai
 * @date 2024-08-27
 * @NotNull  主要用在基本数据类型上(Int，Integer，Double)
 * @NotBlank 检查约束 (字符串) 是不是Null还有被Trim的长度是否大于0,只对字符串,且会去掉前后空格.
 * @NotEmpty 检查(集合)约束元素是否为NULL或者是EMPTY
 * JsonIgnore
 */
@Data
@Accessors(chain = true)
@TableName("t_man_hour_calculation")
public class TManHourCalculation implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    @TableId(value = "id", type = IdType.AUTO)
    @ApiModelProperty(name = "id" , value = "主键")
    private Long id;

    /** 版本号 */
    @ApiModelProperty(name = "version" , value = "版本号")
    private String version;

    /** 物料编码 */
    @ApiModelProperty(name = "materialCode" , value = "物料编码")
    private String materialCode;

    /** 瓶颈工站 */
    @ApiModelProperty(name = "workProcedureName" , value = "瓶颈工站")
    private String workProcedureName;

    /** 总需求量 */
    @ApiModelProperty(name = "demand" , value = "总需求量")
    private Long demand;

    /** 人力资源 */
    @ApiModelProperty(name = "humanResources" , value = "人力资源")
    private BigDecimal humanResources;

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




}
