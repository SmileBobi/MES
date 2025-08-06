package cn.com.pinai.user.api.resp;

import cn.com.pinai.core.bean.resp.Output;
import io.swagger.annotations.ApiModel;
import lombok.Data;

@Data
@ApiModel("设备绑定信息")
public class EquipmentBindOutInfo extends Output {

    private String equipmentId;

    private String equipmentName;

    private String productionLineId;

    private String productionLineName;

    private String operationId;
}
