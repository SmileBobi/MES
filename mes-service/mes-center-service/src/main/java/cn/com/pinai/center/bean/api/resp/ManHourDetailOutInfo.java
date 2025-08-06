package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.center.bean.entity.ManHourDetailDTO;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;

/**
 * 工时详情
 */
@Data
public class ManHourDetailOutInfo {
    @ApiModelProperty(name = "version" , value = "版本号")
    private String version;

    /** 状态 1-未审核 2-送审中 3-已审核 4-已作废 */
    @ApiModelProperty(name = "status" , value = "状态 1-未审核 2-送审中 3-已审核 4-已作废")
    private Long status;

    /** 物料编码 */
    @ApiModelProperty(name = "materialCode" , value = "物料编码")
    private String materialCode;

    /** 创建时间 */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @ApiModelProperty(name = "createTime" , value = "创建时间")
    private Date createTime;

    /** 创建时间 */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @ApiModelProperty(name = "auditTime" , value = "审核时间")
    private Date auditTime;

    @ApiModelProperty(name = "createUser" , value = "创建用户")
    private String createUser;

    @ApiModelProperty(name = "auditUser" , value = "审核人")
    private String auditUser;

    @ApiModelProperty(name = "manHourDetail" , value = "工时工序明细")
    private List<ManHourDetailDTO> manHourDetail;

    @ApiModelProperty(name = "bottleneckProcess" , value = "瓶颈工站")
    private String bottleneckProcess;
}
