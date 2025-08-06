package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel("首样报告查询")
public class FirstSampleReportQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "厂内料号")
    private String materialCode;


    @ApiModelProperty(value = "工单号")
    private String orderId;


    @ApiModelProperty(value = "工序code")
    private String workProcedureCode;


    @ApiModelProperty(value = "工站名称")
    private String workProcedureName;

    @ApiModelProperty(value = "校验日期")
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date createTime;

    @ApiModelProperty(value = "校验员")
    private String verifier;

    @ApiModelProperty(value = "创建人昵称")
    private String createNickname;

    @ApiModelProperty(value = "判定结果【1-OK;0-NG】")
    private Integer result;

    @ApiModelProperty(value = "最终判定结果【1-OK;0-NG】")
    private Integer finalResult;

    @ApiModelProperty(value = "报工时间区间")
    private List<Date> createTimeInterval;


}
