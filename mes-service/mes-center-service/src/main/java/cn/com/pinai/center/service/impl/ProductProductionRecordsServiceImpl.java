package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.service.ProductProductionRecordsService;
import cn.com.pinai.center.bean.entity.ProductProductionRecordsEntity;
import cn.com.pinai.center.bean.entity.ProductProductionRecordsQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import org.springframework.stereotype.Service;
import cn.com.pinai.center.repository.ProductProductionRecordsRepository;
import javax.annotation.Resource;
import java.util.List;

/**
* <p>
* 产品生产记录表 服务实现类
* </p>
*
* @author qek
* @since 2022-03-15 14:23:26
*/
@Service
public class ProductProductionRecordsServiceImpl implements ProductProductionRecordsService {

    @Resource
    private ProductProductionRecordsRepository productProductionRecordsRepository;

    @Override
    public void add(ProductProductionRecordsEntity productProductionRecordsEntity) {
        // TODO:校验重复、生成序列号
        productProductionRecordsRepository.add(productProductionRecordsEntity);
    }

    @Override
    public void edit(ProductProductionRecordsEntity productProductionRecordsEntity) {
        productProductionRecordsRepository.edit(productProductionRecordsEntity);
    }

    @Override
    public PageResult<ProductProductionRecordsEntity> pageQuery(ProductProductionRecordsQueryEntity productProductionRecordsQueryEntity, PageQueryEntity
    pageQueryEntity) {
        return productProductionRecordsRepository.pageQuery(productProductionRecordsQueryEntity, pageQueryEntity);
    }

    @Override
    public Long count(ProductProductionRecordsQueryEntity productProductionRecordsQueryEntity) {
        return productProductionRecordsRepository.count(productProductionRecordsQueryEntity);
    }

    @Override
    public boolean updateUnbindSign(String materialProductionCode) {
        return productProductionRecordsRepository.updateUnbindSign(materialProductionCode);
    }

    @Override
    public boolean updateUnbindSignBatch(List<String> collect) {
        return productProductionRecordsRepository.updateUnbindSignBatch(collect);
    }
}