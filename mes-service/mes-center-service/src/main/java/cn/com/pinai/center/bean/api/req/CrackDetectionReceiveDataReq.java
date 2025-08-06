package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.bean.api.entity.CCDImageDataEntity;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.user.enums.CrackOperationTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

@Data
@ApiModel("开裂检测数据请求")
public class CrackDetectionReceiveDataReq extends CommonRequest {

    @ApiModelProperty(value = "序列号")
    @NotBlank(message = "序列号不能为空")
    @NotNull
    private String sequence;

    @ApiModelProperty(value = "设备编号")
    @NotBlank(message = "设备编号不能为空")
    @NotNull
    private String equipment;

    @ApiModelProperty(value = "点位")
    @NotBlank(message = "点位不能为空")
    @NotNull
    private String point;

    @ApiModelProperty(value = "操作类型【1-人工初判;2-人工复判;3-设备初判;4-设备复判】")
    @NotBlank(message = "操作类型不能为空")
    @NotNull
    private String operationType;

    @ApiModelProperty(value = "结果")
    @NotNull(message = "结果不能为空")
    private Integer result;

    @ApiModelProperty(value = "报工总次数")
    @NotNull(message = "报工总次数不能为空")
    private Integer reportCount;

    @ApiModelProperty(value = "报工时间")
    private Date operationTime;

    @ApiModelProperty(value = "操作人员")
    private String operationUser;

    @ApiModelProperty(value = "图片信息")
    private List<CCDImageDataEntity> imgList;

    private String errorCode;

    @Override
    public void checkInput() {
        super.checkInput();
        CrackOperationTypeEnum enumByType = CrackOperationTypeEnum.getEnumByType(this.operationType);
        Assert.notNull(enumByType, ReportResponseCode.OPERATION_TYPE_ERROR, this.operationType);
        OkNgEnum enumByCode = OkNgEnum.getEnumByCode(this.result);
        Assert.notNull(enumByCode,ReportResponseCode.REPORT_RESULT_TYPE_ERROR,this.result);
    }
}
