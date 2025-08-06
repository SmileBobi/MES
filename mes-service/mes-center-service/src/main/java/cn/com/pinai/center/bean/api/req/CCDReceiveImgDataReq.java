package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.bean.api.entity.CCDImageDataEntity;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.user.enums.CCDOperationTypeEnum;
import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.Assert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
@ApiModel("传输CCD数据请求")
public class CCDReceiveImgDataReq extends CommonRequest {

    @ApiModelProperty(value = "操作类型")
    @NotBlank(message = "操作类型不能为空")
    @NotNull
    private String operationType;

    @ApiModelProperty(value = "设备编号")
    @NotBlank(message = "设备编号不能为空")
    @NotNull
    private String equipment;

    @ApiModelProperty(value = "序列号")
    @NotBlank(message = "序列号不能为空")
    @NotNull
    private String sequence;

    @ApiModelProperty(value = "图片信息")
    private List<CCDImageDataEntity> imgList;

    @Override
    public void checkInput() {
        super.checkInput();
        CCDOperationTypeEnum enumByType = CCDOperationTypeEnum.getEnumByType(this.operationType);
        Assert.notNull(enumByType, ReportResponseCode.CCD_OPERATION_TYPE_ERROR, this.operationType);
    }
}
