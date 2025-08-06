package cn.com.pinai.center.erp;

import io.swagger.annotations.ApiModel;
import lombok.Data;

@Data
@ApiModel("物料请求参数Vo")
public class ItemMasterReq {
    private ItemMaster itemMaster;
}
