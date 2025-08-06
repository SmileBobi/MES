package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.ManHourCalculationReq;
import cn.com.pinai.center.bean.dataobject.TManHourCalculation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;



/**
 * 工时人力计算Service接口
 * 
 * @author pinai
 * @date 2024-08-27
 */
public interface ITManHourCalculationService extends IService<TManHourCalculation>
{
    /**
     * 查询工时人力计算列表
     * 
     * @param tManHourCalculation 工时人力计算
     * @return 工时人力计算集合
     */
    List<TManHourCalculation> selectTManHourCalculationList(TManHourCalculation tManHourCalculation);

    /**
     * 分页查询人力
     * @param manHourCalculationReq
     * @param pageQueryEntity
     * @return
     */
    PageResult<TManHourCalculation> pageQuery(ManHourCalculationReq manHourCalculationReq, PageQueryEntity pageQueryEntity);
}
