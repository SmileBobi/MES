package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.PrWpEquipmentQueryEntity;
import cn.com.pinai.center.service.PrWpEquipmentService;
import cn.com.pinai.center.bean.entity.PrWpEquipmentEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import org.springframework.stereotype.Service;
import cn.com.pinai.center.repository.PrWpEquipmentRepository;

import javax.annotation.Resource;

/**
* <p>
*  服务实现类
* </p>
*
* @author 
* @since 2022-01-10 14:29:42
*/
@Service
public class PrWpEquipmentServiceImpl implements PrWpEquipmentService {

    @Resource
    private PrWpEquipmentRepository tPrWpEquipmentRepository;

    @Override
    public void add(PrWpEquipmentEntity prWpEquipmentEntity) {
        // TODO:校验重复、生成序列号
        tPrWpEquipmentRepository.add(prWpEquipmentEntity);
    }

    @Override
    public void edit(PrWpEquipmentEntity prWpEquipmentEntity) {
        tPrWpEquipmentRepository.edit(prWpEquipmentEntity);
    }

    @Override
    public PageResult<PrWpEquipmentEntity> pageQuery(PrWpEquipmentQueryEntity tPrWpEquipmentQueryEntity, PageQueryEntity
    pageQueryEntity) {
        return tPrWpEquipmentRepository.pageQuery(tPrWpEquipmentQueryEntity, pageQueryEntity);
    }

}