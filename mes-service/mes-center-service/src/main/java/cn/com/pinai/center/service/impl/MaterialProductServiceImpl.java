package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.service.MaterialProductService;
import cn.com.pinai.center.bean.entity.MaterialProductEntity;
import cn.com.pinai.center.bean.entity.MaterialProductQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import org.springframework.stereotype.Service;
import cn.com.pinai.center.repository.MaterialProductRepository;
import javax.annotation.Resource;
import java.util.List;

/**
* <p>
* 物料产品表 服务实现类
* </p>
*
* @author linpl
* @since 2022-01-12 19:45:54
*/
@Service
public class MaterialProductServiceImpl implements MaterialProductService {

    @Resource
    private MaterialProductRepository materialProductRepository;

    @Override
    public void add(MaterialProductEntity materialProductEntity) {
        // TODO:校验重复、生成序列号
        materialProductRepository.add(materialProductEntity);
    }

    @Override
    public void edit(MaterialProductEntity materialProductEntity) {
        materialProductRepository.edit(materialProductEntity);
    }

    @Override
    public PageResult<MaterialProductEntity> pageQuery(MaterialProductQueryEntity materialProductQueryEntity, PageQueryEntity
    pageQueryEntity) {
        return materialProductRepository.pageQuery(materialProductQueryEntity, pageQueryEntity);
    }

    @Override
    public List<MaterialProductEntity> queryListByPackageCode(String packageCode) {
        MaterialProductQueryEntity materialProductQueryEntity = new MaterialProductQueryEntity();
        materialProductQueryEntity.setPackageType(packageCode);
        return materialProductRepository.list(materialProductQueryEntity);
    }

    @Override
    public List<String> queryMaterialCodeByPackageCode(String packageCode) {
        return materialProductRepository.queryMaterialCodeByPackageCode(packageCode);
    }

    @Override
    public Long countByPackageCode(String packageCode) {
        return materialProductRepository.countByPackageCode(packageCode);
    }

}