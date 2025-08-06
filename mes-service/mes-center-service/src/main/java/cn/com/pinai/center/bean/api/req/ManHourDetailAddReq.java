package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.bean.entity.ManHourDetailDTO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

/**
 * 工时详情
 */
@Data
public class ManHourDetailAddReq {
    @ApiModelProperty(name = "version" , value = "版本编码")
    @NotBlank(message = "版本编码不能为空")
    private String version;

    /** 状态 1-未审核 2-送审中 3-已审核 4-已作废 */
    @ApiModelProperty(name = "status" , value = "状态 1-未审核 2-送审中 3-已审核 4-已作废")
    private Long status;

    /** 物料编码 */
    @ApiModelProperty(name = "materialCode" , value = "物料编码")
    @NotBlank(message = "物料编码不能为空")
    private String materialCode;

    @ApiModelProperty(name = "bottleneckProcess" , value = "瓶颈工站")
    private String bottleneckProcess;

    @ApiModelProperty(name = "manHourDetail" , value = "工时工序明细")
    private List<ManHourDetailDTO> manHourDetail;
}
