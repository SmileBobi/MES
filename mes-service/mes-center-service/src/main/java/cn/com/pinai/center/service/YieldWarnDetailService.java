package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.YieldDetailReq;
import cn.com.pinai.center.bean.api.resp.YieldDetailOutput;
import cn.com.pinai.center.bean.entity.YieldWarnDetailEntity;

import java.util.List;

public interface YieldWarnDetailService {
    void addInBatch(String warnId, List<YieldWarnDetailEntity> list);
    List<YieldWarnDetailEntity> queryByWarnCode(String warnCode);
    List<YieldDetailOutput> queryForExport(YieldDetailReq req);
}
