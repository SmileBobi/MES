package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel("治具图纸上传记录查询")
public class GaugeSheetQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "图纸编码")
    private String sheetCode;

    @ApiModelProperty(value = "图纸名称")
    private String sheetName;

    @ApiModelProperty(value = "上传地址")
    private String fileAddress;

    @ApiModelProperty(value = "上传时间")
    private Date createTime;

    @ApiModelProperty(value = "上传人")
    private String createUserName;

    @ApiModelProperty(value = "上传时间区间")
    private List<Date> createTimeInterval;


}
