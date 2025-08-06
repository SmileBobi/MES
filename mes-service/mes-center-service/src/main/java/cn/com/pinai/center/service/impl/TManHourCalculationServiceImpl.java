package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.ManHourCalculationReq;
import cn.com.pinai.center.bean.dataobject.TManHourCalculation;
import cn.com.pinai.center.mapper.TManHourCalculationMapper;
import cn.com.pinai.center.service.ITManHourCalculationService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
/**
 * 工时人力计算Service业务层处理
 * 
 * @author pinai
 * @date 2024-08-27
 */
@Service
public class TManHourCalculationServiceImpl extends ServiceImpl<TManHourCalculationMapper, TManHourCalculation> implements ITManHourCalculationService
{
    @Resource
    private TManHourCalculationMapper tManHourCalculationMapper;

    /**
     * 查询工时人力计算列表
     * 
     * @param tManHourCalculation 工时人力计算
     * @return 工时人力计算
     */
    @Override
    public List<TManHourCalculation> selectTManHourCalculationList(TManHourCalculation tManHourCalculation)
    {
        return tManHourCalculationMapper.selectTManHourCalculationList(tManHourCalculation);
    }

    @Override
    public PageResult<TManHourCalculation> pageQuery(ManHourCalculationReq manHourCalculationReq, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<TManHourCalculation> queryWrapper =  MybatisQueryHelper.buildQueryWrapper(manHourCalculationReq);
        queryWrapper.orderByDesc(TManHourCalculation::getCreateTime);
        Page<TManHourCalculation> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<TManHourCalculation> pageResult = super.page(page, queryWrapper);
        PageResult<TManHourCalculation> result = new PageResult<>();
        result.setPageIndex(pageResult.getCurrent());
        result.setPageSize(pageResult.getSize());
        result.setTotal(pageResult.getTotal());
        result.setData(pageResult.getRecords());
        return result;
    }
}
