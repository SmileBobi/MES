package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.api.resp.YieldDetailOutput;
import cn.com.pinai.center.bean.entity.YieldWarnDetailEntity;

import java.util.List;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2023/2/8 15:51
 */
public interface YieldWarnDetailRepository {
    void addInBatch(String warnId, List<YieldWarnDetailEntity> list);
    List<YieldWarnDetailEntity> queryByWarnCode(String warnCode);
    List<YieldDetailOutput> queryForExport(String warnId);
}
