package cn.com.pinai.center.erp;

import io.swagger.annotations.ApiModel;
import lombok.Data;

/**
 * @author zhxk
 */
@Data
@ApiModel("料品查询Vo")
public class ItemMasterVo {
    private String ID;
    private String OrgCode;
    private String Code;
}
