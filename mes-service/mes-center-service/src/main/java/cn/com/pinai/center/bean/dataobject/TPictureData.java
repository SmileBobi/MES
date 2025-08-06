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

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;

import static com.baomidou.mybatisplus.annotation.FieldFill.INSERT;
import static com.baomidou.mybatisplus.annotation.FieldFill.INSERT_UPDATE;
/**
 * 【请填写功能名称】对象 t_picture_data
 * @author pinai
 * @date 2025-07-14
 * @NotNull  主要用在基本数据类型上(Int，Integer，Double)
 * @NotBlank 检查约束 (字符串) 是不是Null还有被Trim的长度是否大于0,只对字符串,且会去掉前后空格.
 * @NotEmpty 检查(集合)约束元素是否为NULL或者是EMPTY
 * JsonIgnore
 */
@Data
@Accessors(chain = true)
@TableName("t_picture_data")
public class TPictureData implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    @TableId(value = "id", type = IdType.AUTO)
    @NotNull(message = "ID不能为空")
    @ApiModelProperty(name = "id" , value = "$column.columnComment")
    private Long id;

    /** 图片地址 */
    @ApiModelProperty(name = "imageUrl" , value = "图片地址")
    private String imageUrl;

    /** 计划数量 */
    @ApiModelProperty(name = "planNum" , value = "计划数量")
    private Long planNum;

    /** 完成数量 */
    @ApiModelProperty(name = "finishNum" , value = "完成数量")
    private Long finishNum;

    /** 创建人 */
    @ApiModelProperty(name = "createUser" , value = "创建人")
    private String createUser;

    /** 创建时间 */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @TableField(fill = INSERT)
    @ApiModelProperty(name = "createTime" , value = "创建时间",hidden=true)
    private Date createTime;

    /** 修改人 */
    @ApiModelProperty(name = "updateUser" , value = "修改人")
    private String updateUser;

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

    /**
     * 额外信息
     */
    private String extraInfo;

}
