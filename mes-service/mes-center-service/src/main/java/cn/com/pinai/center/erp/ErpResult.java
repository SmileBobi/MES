package cn.com.pinai.center.erp;

import lombok.Data;

/**
 * Erp接口返回参数
 * @author pinai
 */
@Data
public class ErpResult<T> {
    private Integer ResCode;
    private boolean Success;
    private String ResMsg;
    private T Data;
}
