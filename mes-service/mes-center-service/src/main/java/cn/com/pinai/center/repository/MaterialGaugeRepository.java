package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.MaterialGaugeEntity;
import cn.com.pinai.center.bean.entity.MaterialGaugeQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 料号与磨具关系表 数据操作层
* </p>
*
* @author pinai
* @since 2024-06-21 10:07:38
*/
public interface MaterialGaugeRepository {

    boolean add(MaterialGaugeEntity materialGaugeEntity);

    boolean edit(MaterialGaugeEntity materialGaugeEntity);

    PageResult<MaterialGaugeEntity> pageQuery(MaterialGaugeQueryEntity materialGaugeQueryEntity, PageQueryEntity pageQueryEntity);

    List<MaterialGaugeEntity> list(MaterialGaugeQueryEntity materialGaugeQueryEntity);

    Boolean deleteById(Long id);

    MaterialGaugeEntity getEntityByMaterialCodeAndGaugeCode(String materialCode, String gaugeCode);

    List<MaterialGaugeEntity> getListByMaterialCode(String materialCode,String gaugeCode);
}