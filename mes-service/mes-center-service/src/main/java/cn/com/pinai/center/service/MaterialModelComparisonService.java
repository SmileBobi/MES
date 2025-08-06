package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.MaterialModelComparisonHandleReq;
import cn.com.pinai.center.bean.api.req.MaterialModelComparisonQueryReq;
import cn.com.pinai.center.bean.entity.MaterialModelComparisonEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;
import cn.com.pinai.center.bean.api.resp.MaterialModelComparisonOutInfo;

import java.util.List;

/**
 * @date 2021/12/20 16:32
 */
public interface MaterialModelComparisonService {

    /**
     * 物料列表查询
     * @param materialQueryReq
     * @return
     */
    PageResult<MaterialModelComparisonOutInfo> materialModelComparisonQuery(MaterialModelComparisonQueryReq materialQueryReq);

    /**
     * 单个物料删除
     * @param code
     * @return
     */
    Boolean delete(String code);

    /**
     * 处理
     * @param handleReq
     * @return
     */
    HandleResultOutInfo handleMaterial(MaterialModelComparisonHandleReq handleReq);

    /**
     * 查询所有物料
     * @return
     */
    List<MaterialModelComparisonOutInfo> MaterialModelComparisonQueryAll();

    MaterialModelComparisonEntity detail(String materialCode);

    MaterialModelComparisonEntity getOne(String model, String code);

    Boolean add(MaterialModelComparisonEntity entity);

    Boolean edit(MaterialModelComparisonEntity entity);
}
