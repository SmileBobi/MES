package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.dataobject.MaterialModelComparisonDo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.resp.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface MaterialModelComparisonRepository extends IService<MaterialModelComparisonDo> {

    PageResult<MaterialModelComparisonEntity> materialModelComparisonQuery(MaterialModelComparisonQueryEntity materialQueryEntity);

    MaterialModelComparisonEntity getById(Long id);

    boolean updateMaterial(MaterialModelComparisonEntity materialEntity);

    boolean delMaterial(Long id);

    boolean delete(String code);

    boolean edit(MaterialModelComparisonEntity entity);

    boolean add(MaterialModelComparisonEntity entity);

    List<MaterialModelComparisonEntity> queryAll();

    MaterialModelComparisonEntity getByCode(String materialCode);

    MaterialModelComparisonEntity getOne(String model, String code);
}
