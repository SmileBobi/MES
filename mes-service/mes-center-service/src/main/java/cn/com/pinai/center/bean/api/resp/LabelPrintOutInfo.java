package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.center.bean.entity.TcoFeedingEntity;
import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * TCO标签输出信息
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@Data
public class LabelPrintOutInfo extends CommonOutput {

    @ApiModelProperty("厂内批次编号")
    private String batchCode;

    @ApiModelProperty("料号")
    private String materialCode;

    @ApiModelProperty("本箱数量")
    private Integer count;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("创建用户编号")
    private String createUser;

    @ApiModelProperty("修改用户名称")
    private String updateUser;

    @ApiModelProperty("添加时间")
    private Date addTime;

    @ApiModelProperty(value = "全检")
    private String fullInspection;

    @ApiModelProperty(value = "目检")
    private String visualInspection;

    @ApiModelProperty(value = "线别")
    private String lineType;

    @ApiModelProperty(value = "班次")
    private String classes;

    @ApiModelProperty(value = "GNG")
    private String gng;

    @ApiModelProperty(value = "投料时间")
    private Date feedingTime;

    @ApiModelProperty(value = "投料总数量")
    private Integer feedingCount;

    private List<TcoFeedingEntity> feedingList;

}
