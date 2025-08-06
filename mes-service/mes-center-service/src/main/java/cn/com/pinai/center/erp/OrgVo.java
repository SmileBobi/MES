package cn.com.pinai.center.erp;

import io.swagger.annotations.ApiModel;
import lombok.Data;

/**
 * @author zhxk
 */
@Data
@ApiModel("组织信息Vo")
public class OrgVo {
    private String ID;
    private String OrgCode;
}
