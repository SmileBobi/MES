package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName(value = "t_package_material_check", autoResultMap = true)
public class PackageMaterialCheckDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String serialNumber;

    private String innerBoxLabel;

    private String outerBoxLabel;

    private String orderId;

    private String materialCode;

    private String customId;

    private String customMaterialCode;

    private String validationResult;

}
