package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Data
@ApiModel("TCO厂内标签查询")
public class TcoFactoryLabelPrintQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "厂内料号")
    private String factoryMaterialCode;

    @ApiModelProperty(value = "包装箱号")
    private String packageCode;

    @ApiModelProperty(value = "打印人")
    private String createNickname;

    @ApiModelProperty(value = "创建日期区间")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "打印日期区间")
    private List<LocalDate> printTimeInterval;

    @ApiModelProperty(value = "设备编码")
    private String equipmentId;

    @ApiModelProperty(value = "DC")
    private String dc;

    @ApiModelProperty(value = "二维码")
    private String qrCode;
}
