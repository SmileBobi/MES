package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.bean.entity.ProductionLineScheduleEntity;
import cn.com.pinai.center.bean.entity.ProductionLineTimeEntity;
import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
@ApiModel(value = "产品产业详情")
public class ProductOutPutDetailReq extends CommonRequest {

    @ApiModelProperty(value = "产线产出明细配置")
    @NotNull
    private List<ProductionLineScheduleEntity> productionLineSchedule;

    @ApiModelProperty(value = "产线时间配置")
    @NotNull
    private List<ProductionLineTimeEntity> productionLineStatisticsTime;

    @ApiModelProperty(value = "机种编号")
    @NotBlank
    private String machineTypeId;

    @Override
    public void checkInput() {
        super.checkInput();
    }
}
