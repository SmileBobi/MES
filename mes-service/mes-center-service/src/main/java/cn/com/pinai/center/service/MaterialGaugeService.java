package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.MaterialGaugeEntity;
import cn.com.pinai.center.bean.entity.MaterialGaugeQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 料号与磨具关系表 服务类
* </p>
*
* @author pinai
* @since 2024-06-21 10:07:38
*/
public interface MaterialGaugeService {
    void add(MaterialGaugeEntity materialGaugeEntity);

    void edit(MaterialGaugeEntity materialGaugeEntity);

    PageResult<MaterialGaugeEntity> pageQuery(MaterialGaugeQueryEntity materialGaugeQueryEntity, PageQueryEntity
            pageQueryEntity);

    Boolean deleteById(Long id);

    List<MaterialGaugeEntity> getListByMaterialCode(String materialCode,String gaugeCode);
}
