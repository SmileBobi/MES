package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.FixedAssetEntity;
import cn.com.pinai.center.bean.entity.FixedAssetQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 固定资产表 数据操作层
* </p>
*
* @author pinai
* @since 2023-12-26 16:19:01
*/
public interface FixedAssetRepository {

    boolean add(FixedAssetEntity fixedAssetEntity);

    boolean edit(FixedAssetEntity fixedAssetEntity);

    PageResult<FixedAssetEntity> pageQuery(FixedAssetQueryEntity fixedAssetQueryEntity, PageQueryEntity pageQueryEntity);

    List<FixedAssetEntity> list(FixedAssetQueryEntity fixedAssetQueryEntity);

    FixedAssetEntity getByTagNum(String tagNum);
}