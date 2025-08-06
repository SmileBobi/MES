package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 基本的机器类型要求
 *
 * @author pinai
 * @date 2021/12/21
 */
@Data
@ApiModel("添加设备")
public class EquipmentAddReq extends BaseEquipmentReq {

}
