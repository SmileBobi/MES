package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import lombok.Data;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2023/2/9 15:51
 */
@Data
public class YieldDetailReq extends PageQueryRequest {
    private String warnId;
}
