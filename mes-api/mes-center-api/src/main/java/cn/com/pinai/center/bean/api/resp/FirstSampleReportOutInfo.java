package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.center.bean.api.entity.FirstSampleCheckDataEntity;
import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.InputStream;
import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "首样报告返参")
public class FirstSampleReportOutInfo extends CommonOutput {

    @ApiModelProperty(value = "")
    private Integer id;

    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;

    @ApiModelProperty(value = "订单ID")
    private String orderId;

    @ApiModelProperty(value = "工序code")
    private String workProcedureCode;

    @ApiModelProperty(value = "工序名称")
    private String workProcedureName;

    @ApiModelProperty(value = "模穴数")
    private String modHoleNum;

    @ApiModelProperty(value = "机台号")
    private String machineCode;

    @ApiModelProperty(value = "样品数")
    private Integer sampleNum;

    @ApiModelProperty(value = "材料")
    private String material;

    @ApiModelProperty(value = "校验员")
    private String verifier;

    @ApiModelProperty(value = "检验项编码")
    private String inspectCode;

    @ApiModelProperty(value = "检验项名称")
    private String inspectName;

    @ApiModelProperty(value = "方法/仪器")
    private String method;

    @ApiModelProperty(value = "检验规格")
    private String norms;

    @ApiModelProperty(value = "实测数据1")
    private String testData1;

    @ApiModelProperty(value = "实测数据2")
    private String testData2;

    @ApiModelProperty(value = "实测数据3")
    private String testData3;

    @ApiModelProperty(value = "实测数据4")
    private String testData4;

    @ApiModelProperty(value = "实测数据5")
    private String testData5;

    @ApiModelProperty(value = "判定结果【1-OK;0-NG】")
    private Integer result;

    @ApiModelProperty(value = "最终判定结果【1-OK;0-NG】")
    private Integer finalResult;

    @ApiModelProperty(value = "图片地址")
    private String fileAddress;

    @ApiModelProperty(value = "校验日期")
    private Date createTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "校验数据")
    private List<FirstSampleCheckDataEntity> CheckDataEntities;

    @ApiModelProperty(value = "创建人昵称")
    private String createUserName;
}
