package cn.com.pinai.center.wms;

import lombok.Data;

/**
 * Mes接口返回参数
 * @author pinai
 */
@Data
public class WmsResult<T> {
    private Integer ResCode;
    private boolean Success;
    private String ResMsg;
    private T Data;
}
