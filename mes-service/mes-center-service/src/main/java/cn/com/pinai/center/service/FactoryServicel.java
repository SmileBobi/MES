package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.FactoryAddReq;
import cn.com.pinai.center.bean.api.req.FactoryHandleReq;
import cn.com.pinai.center.bean.api.req.FactoryQueryReq;
import cn.com.pinai.center.bean.api.req.FactoryUpdateReq;
import cn.com.pinai.center.bean.entity.FactoryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.user.api.resp.FactoryOutInfo;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;

import java.util.List;

/**
 * @author sw
 * @date 2021/12/24 9:34
 */
public interface FactoryServicel{

    /**
     * 工厂分页查询
     * @param factoryQueryReq
     * @return
     */
    PageResult<FactoryOutInfo> factoryQuery(FactoryQueryReq factoryQueryReq);

    /**
     * 查询所有工厂
     * @return
     */
    List<FactoryOutInfo> factoryQueryAll();

    /**
     * 工厂新增
     * @param factoryAddReq
     * @return
     */
    FactoryOutInfo addFactory(FactoryAddReq factoryAddReq);

    /**
     * 工厂编辑
     * @param factoryUpdateReq
     * @return
     */
    FactoryOutInfo updateFactory(FactoryUpdateReq factoryUpdateReq);

    /**
     * 处理
     * @param factoryHandleReq
     * @return
     */
    HandleResultOutInfo handleFactory(FactoryHandleReq factoryHandleReq);
}
