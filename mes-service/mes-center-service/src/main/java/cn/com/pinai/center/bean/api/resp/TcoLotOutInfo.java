package cn.com.pinai.center.bean.api.resp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
@ApiModel(value = "tcoLot查询信息")
public class TcoLotOutInfo implements Serializable {
    @ApiModelProperty(value = "tcoLot")
    private String tcoLot;
}
