package cn.com.pinai.center.erp;

import io.swagger.annotations.ApiModel;
import lombok.Data;

/**
 * @author zhxk
 */
@Data
@ApiModel("工艺路线查询Vo")
public class RoutingVo {
    private OrgVo org;
    private ItemMasterVo itemMaster;
}
