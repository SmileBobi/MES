package cn.com.pinai.center.bean.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ManHourDetailDTO extends TManHourDetail{
    @ApiModelProperty(name = "changeInfo" , value = "版本变更说明 1-无 2-新增 3-删除")
    private String changeInfo;
}
