package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.CuLabelEntity;
import cn.com.pinai.center.bean.entity.CuLabelQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* cu标签 数据操作层
* </p>
*
* @author pinai
* @since 2024-07-18 14:16:38
*/
public interface CuLabelRepository {

    boolean add(CuLabelEntity cuLabelEntity);

    boolean edit(CuLabelEntity cuLabelEntity);

    PageResult<CuLabelEntity> pageQuery(CuLabelQueryEntity cuLabelQueryEntity, PageQueryEntity pageQueryEntity);

    List<CuLabelEntity> list(CuLabelQueryEntity cuLabelQueryEntity);

    CuLabelEntity getByMaterialProductionCode(String materialProductionCode);
}