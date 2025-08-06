package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.MaterialHandleReq;
import cn.com.pinai.center.bean.api.req.MaterialQueryReq;
import cn.com.pinai.center.bean.entity.MaterialEntity;
import cn.com.pinai.center.bean.entity.MaterialImportEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;
import cn.com.pinai.user.api.resp.MaterialOutInfo;

import java.util.List;

/**
 * @author sw
 * @date 2021/12/20 16:32
 */
public interface MaterialServicel{

    /**
     * 物料列表查询
     * @param materialQueryReq
     * @return
     */
    PageResult<MaterialOutInfo> materialQuery(MaterialQueryReq materialQueryReq);

    /**
     * 单个物料删除
     * @param materialCode
     * @return
     */
    Boolean removeMaterial(String materialCode);

    /**
     * 处理
     * @param materialHandleReq
     * @return
     */
    HandleResultOutInfo handleMaterial(MaterialHandleReq materialHandleReq);

    /**
     * excel导入数据处理
     * @param entity
     * @return
     */
    Response importSave(MaterialImportEntity entity);

    /**
     * 查询所有物料
     * @return
     */
    List<MaterialOutInfo> materialQueryAll();

    MaterialEntity detail(String materialCode);

    /**
     * 通过名称查询所有物料
     * @param materialCode
     * @return
     */
    List<MaterialOutInfo> queryAllByCode(String materialCode);

    /**
     * 单个物料修改
     * @param materialEntity
     * @return
     */
    Boolean edit(MaterialEntity materialEntity);

    List<MaterialOutInfo> listAvailable();
}
