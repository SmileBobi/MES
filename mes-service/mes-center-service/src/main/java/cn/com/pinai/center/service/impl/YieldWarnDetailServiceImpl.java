package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.YieldDetailReq;
import cn.com.pinai.center.bean.api.resp.YieldDetailOutput;
import cn.com.pinai.center.bean.entity.YieldWarnDetailEntity;
import cn.com.pinai.center.repository.YieldWarnDetailRepository;
import cn.com.pinai.center.service.YieldWarnDetailService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2023/2/8 15:51
 */
@Service
public class YieldWarnDetailServiceImpl implements YieldWarnDetailService {

    @Resource
    private YieldWarnDetailRepository yieldWarnDetailRepository;

    @Override
    public void addInBatch(String warnId, List<YieldWarnDetailEntity> list){
        yieldWarnDetailRepository.addInBatch(warnId,list);
    }

    @Override
    public List<YieldWarnDetailEntity> queryByWarnCode(String warnCode){
        return yieldWarnDetailRepository.queryByWarnCode(warnCode);
    }

    @Override
    public List<YieldDetailOutput> queryForExport(YieldDetailReq req){
        return yieldWarnDetailRepository.queryForExport(req.getWarnId());
    }
}
