package cn.com.pinai.core.bean.req;

import cn.com.pinai.core.constant.BatchOperationEnum;
import cn.com.pinai.core.helper.ParamHelper;
import io.swagger.annotations.ApiModelProperty;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * 批处理请求
 *
 * @author pinai
 * @date 2021/12/31
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
public class BatchRequest extends CommonRequest {

    @ApiModelProperty(value = "操作类型", required = true)
    private String operationType;

    @ApiModelProperty(value = "数据标识集合", required = true)
    private List<String> identifyingList;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notEmpty(identifyingList, "标识集合不能为空");
        ParamHelper.nonNull(operationType, "操作类型不能为空");
        ParamHelper.nonNull(BatchOperationEnum.getEnumByStatus(this.operationType), "非法操作类型");
    }
}
