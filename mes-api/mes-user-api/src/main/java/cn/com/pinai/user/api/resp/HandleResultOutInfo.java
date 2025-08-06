package cn.com.pinai.user.api.resp;

import cn.com.pinai.core.bean.entity.HandleResultDto;
import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(value = "处理结果返回集")
public class HandleResultOutInfo extends CommonOutput {
    /**
     * 成功张数
     */
    private Integer successTotal;

    /**
     * 失败张数
     */
    private Integer failTotal;

    /**
     * 处理结果
     */
    private List<HandleResultDto> result;
}
