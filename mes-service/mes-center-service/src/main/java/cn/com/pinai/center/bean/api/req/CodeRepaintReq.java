package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.util.List;

/**
 * @Author:
 * @Description:
 * @Date: create in 2023/5/5 17:04
 */

@Data
@ApiModel(description = "喷码重绘参数")
public class CodeRepaintReq extends CommonRequest {

    private String materialCode;
    private List<String> workProcedureCodeList;
    private String oldProductionCode;
    private String newProductionCode;
}
