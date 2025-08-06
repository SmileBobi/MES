package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * excel导入固定资产数据
 *
 * @author sw
 * @date 2023/8/29
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportFixedAsset extends ImportRequest {

    @ExcelProperty(value = "启用日期")
    @DateTimeFormat("yyyy-MM-dd")
    private String enableDate;

    @ExcelProperty(value = "资产类别")
    private String type;

    @ExcelProperty(value = "资产名称")
    private String name;

    @ExcelProperty(value = "管理部门")
    private String department;

    @ExcelProperty(value = "资产卡片实物管理信息.资产标签号")
    private String tagNum;

    @ExcelProperty(value = "资产描述")
    private String description;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.nonNull(enableDate, "启用日期字段必传");
        ParamHelper.notBlank(type, "资产类别字段必传");
        ParamHelper.notBlank(name, "资产名称字段必传");
        ParamHelper.notBlank(department, "管理部门字段必传");
        ParamHelper.notBlank(tagNum, "资产标签号字段必传");
    }
}
