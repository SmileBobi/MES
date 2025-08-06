package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.dataobject.FactoryDo;
import cn.com.pinai.center.bean.entity.FactoryEntity;
import cn.com.pinai.center.bean.entity.FactoryQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface FactoryRepository extends IService<FactoryDo> {

    PageResult<FactoryEntity> factoryPageQuery(FactoryQueryEntity factoryQueryEntity);

    FactoryEntity getByName(String name);

    boolean insertFactory(FactoryEntity factoryEntity);

    boolean updateFactory(FactoryEntity factoryEntity);

    List<FactoryEntity> factoryQueryAll();

    FactoryEntity getById(Long id);

    boolean delFactory(Long id);

    FactoryEntity getEntityByFactoryId(String factoryId);
}
