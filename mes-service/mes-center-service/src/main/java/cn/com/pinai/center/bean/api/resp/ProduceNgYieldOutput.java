package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProduceNgYieldOutput extends CommonOutput {

    private Long okTotal;

    private Long ngTotal;

    private String produceName;
}
