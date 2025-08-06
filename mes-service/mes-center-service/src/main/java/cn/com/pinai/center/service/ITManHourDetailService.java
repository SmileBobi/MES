package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.TManHourDetail;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;



/**
 * 工时工序明细Service接口
 * 
 * @author pinai
 * @date 2024-08-22
 */
public interface ITManHourDetailService extends IService<TManHourDetail>
{
    /**
     * 查询工时工序明细列表
     * 
     * @param tManHourDetail 工时工序明细
     * @return 工时工序明细集合
     */
    List<TManHourDetail> selectTManHourDetailList(TManHourDetail tManHourDetail);
}
