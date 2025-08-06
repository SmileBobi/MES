package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.bean.entity.MachineTypeOutputEntity;
import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "机种产量编辑入参")
public class ModelOutputHandleReq extends CommonRequest {


    @ApiModelProperty("机种产量")
    private List<MachineTypeOutputEntity> machineTypes;


}