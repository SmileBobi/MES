package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.SolderPadMaterialPointEntity;
import cn.com.pinai.center.bean.entity.SolderPadMaterialPointQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * 序列号点位报工表服务
 *
 * @author ljzhong
 */
public interface SolderPadMaterialPointService {

    boolean add(SolderPadMaterialPointEntity solderPadMaterialPointEntity);

    PageResult<SolderPadMaterialPointEntity> pageQuery(SolderPadMaterialPointQueryEntity solderPadMaterialPointQueryEntity, PageQueryEntity pageQueryEntity);

    List<SolderPadMaterialPointEntity> listPointByMaterialProductionCode(String materialProductionCode, String operationType);
}
