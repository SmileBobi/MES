package cn.com.pinai.user.bean.api.resp;

import cn.com.pinai.core.bean.resp.Output;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 处理了信息
 *
 * @author pinai
 * @date 2021/12/31
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "处理输出结果")
public class HandleOutInfo extends Output {

    private String serialNumber;

    private Boolean result;

    private String msg;
}
