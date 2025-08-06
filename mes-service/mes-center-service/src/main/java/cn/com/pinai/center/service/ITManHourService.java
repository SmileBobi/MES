package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.ManHourDetailAddReq;
import cn.com.pinai.center.bean.api.req.ManHourDetailAuditReq;
import cn.com.pinai.center.bean.entity.TManHour;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;


/**
 * 工时计算Service接口
 * 
 * @author pinai
 * @date 2024-08-21
 */
public interface ITManHourService extends IService<TManHour>
{
    /**
     * 查询工时计算列表
     * 
     * @param tManHour 工时计算
     * @return 工时计算集合
     */
    List<TManHour> selectTManHourList(TManHour tManHour);

    /**
     * 根据物料编码
     * @param manHourDetailAdd
     * @return
     */
    TManHour getMaxVersion(ManHourDetailAddReq manHourDetailAdd);

}
