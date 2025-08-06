package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.MaterialHandleReq;
import cn.com.pinai.center.bean.api.resp.MaterialBillQueryOutput;
import cn.com.pinai.center.bean.entity.MaterialBillEntity;
import cn.com.pinai.center.bean.entity.MaterialBillQueryEntity;
import cn.com.pinai.center.bean.entity.MaterialEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;

import java.util.List;

/**
* <p>
* 物料清单表 服务类
* </p>
*
* @author pinai
* @since 2023-05-30 09:23:14
*/
public interface MaterialBillService {
    void add(MaterialBillEntity materialBillEntity);

    void edit(MaterialBillEntity materialBillEntity);

    PageResult<MaterialBillEntity> pageQuery(MaterialBillQueryEntity materialBillQueryEntity, PageQueryEntity
            pageQueryEntity);

    HandleResultOutInfo handleMaterial(MaterialHandleReq materialHandleReq);

    List<MaterialBillQueryOutput> getByMaterialCode(String materialCode);

    MaterialBillEntity getByEntity(MaterialBillEntity materialBillEntity);
}
