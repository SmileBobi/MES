package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.ManHourDetailAddReq;
import cn.com.pinai.center.bean.api.req.ManHourDetailAuditReq;
import cn.com.pinai.center.bean.entity.TManHour;
import cn.com.pinai.center.mapper.TManHourMapper;
import cn.com.pinai.center.service.ITManHourService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
/**
 * 工时计算Service业务层处理
 * 
 * @author pinai
 * @date 2024-08-21
 */
@Service
public class TManHourServiceImpl extends ServiceImpl<TManHourMapper, TManHour> implements ITManHourService
{
    @Resource
    private TManHourMapper tManHourMapper;

    /**
     * 查询工时计算列表
     * 
     * @param tManHour 工时计算
     * @return 工时计算
     */
    @Override
    public List<TManHour> selectTManHourList(TManHour tManHour)
    {
        return tManHourMapper.selectTManHourList(tManHour);
    }

    @Override
    public TManHour getMaxVersion(ManHourDetailAddReq manHourDetailAdd) {
        return tManHourMapper.getMaxVersion(manHourDetailAdd);
    }

}
