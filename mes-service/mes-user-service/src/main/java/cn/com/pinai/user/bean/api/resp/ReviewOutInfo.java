package cn.com.pinai.user.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@ApiModel(value = "审核输出信息")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReviewOutInfo extends CommonOutput {

    private String businessId;

    private Boolean message;
}
