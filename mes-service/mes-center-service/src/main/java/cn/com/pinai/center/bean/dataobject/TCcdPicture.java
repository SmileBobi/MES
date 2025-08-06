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
import java.util.Date;

import static com.baomidou.mybatisplus.annotation.FieldFill.INSERT;
import static com.baomidou.mybatisplus.annotation.FieldFill.INSERT_UPDATE;
/**
 * ccd图片判定对象 t_ccd_picture
 * @author pinai
 * @date 2024-08-08
 * @NotNull  主要用在基本数据类型上(Int，Integer，Double)
 * @NotBlank 检查约束 (字符串) 是不是Null还有被Trim的长度是否大于0,只对字符串,且会去掉前后空格.
 * @NotEmpty 检查(集合)约束元素是否为NULL或者是EMPTY
 * JsonIgnore
 */
@Data
@Accessors(chain = true)
@TableName("t_ccd_picture")
public class TCcdPicture implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** null */
    @TableId(value = "id", type = IdType.AUTO)
    @ApiModelProperty(name = "id" , value = "null")
    private Long id;

    /** 图片路径 */
    @ApiModelProperty(name = "path" , value = "图片路径")
    private String path;

    /** 图片名称 */
    @ApiModelProperty(name = "name" , value = "图片名称")
    private String name;

    /** 操作时间 */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @ApiModelProperty(name = "operationTime" , value = "操作时间")
    private Date operationTime;

    /** 操作人 */
    @ApiModelProperty(name = "operationUser" , value = "操作人")
    private String operationUser;

    /** 序列号 */
    @ApiModelProperty(name = "materialProductionCode" , value = "序列号")
    private String materialProductionCode;

    /** 判断结果 */
    @ApiModelProperty(name = "result" , value = "判断结果")
    private Integer result;

    /** 创建人 */
    @ApiModelProperty(name = "createUser" , value = "创建人")
    private String createUser;

    /** 修改人 */
    @ApiModelProperty(name = "updateUser" , value = "修改人")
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
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @ApiModelProperty(name = "deleted" , value = "删除标识")
    private Date deleted;


}
