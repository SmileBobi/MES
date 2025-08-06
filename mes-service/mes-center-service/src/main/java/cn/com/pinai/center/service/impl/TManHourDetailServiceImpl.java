package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.TManHourDetail;
import cn.com.pinai.center.mapper.TManHourDetailMapper;
import cn.com.pinai.center.service.ITManHourDetailService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
/**
 * 工时工序明细Service业务层处理
 * 
 * @author pinai
 * @date 2024-08-22
 */
@Service
public class TManHourDetailServiceImpl extends ServiceImpl<TManHourDetailMapper, TManHourDetail> implements ITManHourDetailService
{
    @Resource
    private TManHourDetailMapper tManHourDetailMapper;

    /**
     * 查询工时工序明细列表
     * 
     * @param tManHourDetail 工时工序明细
     * @return 工时工序明细
     */
    @Override
    public List<TManHourDetail> selectTManHourDetailList(TManHourDetail tManHourDetail)
    {
        return tManHourDetailMapper.selectTManHourDetailList(tManHourDetail);
    }
}
