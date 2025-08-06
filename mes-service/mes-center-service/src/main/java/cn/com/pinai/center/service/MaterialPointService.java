package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.MaterialPointEntity;
import cn.com.pinai.center.bean.entity.MaterialPointQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * 序列号点位报工表服务
 *
 * @author ljzhong
 */
public interface MaterialPointService {

    boolean add(MaterialPointEntity materialPointEntity);

    PageResult<MaterialPointEntity> pageQuery(MaterialPointQueryEntity materialPointQueryEntity, PageQueryEntity pageQueryEntity);

    List<MaterialPointEntity> listPointByMaterialProductionCode(String materialProductionCode, String operationType);
}
