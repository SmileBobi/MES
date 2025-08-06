package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.core.exception.IllegalArgumentException;
import cn.com.pinai.core.helper.Assert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(value = "包装报工入参")
public class PackageReportReq extends BaseMaterialProduceReportReq {
    @ApiModelProperty(value = "包装箱类型", required = true)
    @NotBlank(message = "箱号不能为空")
    private String packageType;

    @ApiModelProperty(value = "报工结果", required = true)
    @NotNull(message = "报工结果不能为空")
    private Integer result = OkNgEnum.OK.getCode();

    @ApiModelProperty(value = "报工类型", required = true)
    @NotBlank(message = "报工类型不能为空")
    private String reportType = ReportTypeEnum.PACK.getType();

    @ApiModelProperty(value = "指定包装报工物料编码")
    @NotBlank(message = "物料编码不能为空")
    @NotNull(message = "物料编号不能为空")
    private String materialCode;

    @ApiModelProperty(value = "包装箱号")
    private String packageCode;

    @ApiModelProperty(value = "包装容量")
    private Integer packageCapacity;

    @Override
    public void checkInput() {
        super.checkInput();
        if (StrUtil.isBlank(packageCode)) {
            Assert.isFalse(ObjectUtil.isNull(packageCapacity) || packageCapacity < 1, () -> new IllegalArgumentException("包装容量不能为空或小于0"));
        }
    }
}
