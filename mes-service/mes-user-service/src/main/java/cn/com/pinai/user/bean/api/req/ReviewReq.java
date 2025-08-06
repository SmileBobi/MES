package cn.com.pinai.user.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.constant.ReviewEnum;
import cn.com.pinai.core.helper.ParamHelper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

/**
 * 审查要求
 *
 * @author pinai
 * @date 2021/12/28
 */
@Data
@ApiModel(value = "业务审核")
public class ReviewReq extends CommonRequest {

    @NotBlank(message = "业务编号不能为空")
    @ApiModelProperty(value = "审核业务主键")
    private List<String> businessId;

    @NotBlank(message = "审核类型不能为空")
    @ApiModelProperty(value = "审核:00/反审核:10")
    private String type;

    @Override
    public void checkInput() {
        super.checkInput();
        ReviewEnum typeEnum = ReviewEnum.getEnumByType(this.getType());
        ParamHelper.nonNull(typeEnum, "非法的审核类型");
    }
}
