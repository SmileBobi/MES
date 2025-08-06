package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "新增入参")
public class SerialNumberMarkingSuccessReq extends CommonRequest {

    private List<String> serialNumberList;

}