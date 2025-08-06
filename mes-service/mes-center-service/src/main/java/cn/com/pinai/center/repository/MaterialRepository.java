package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.dataobject.MaterialDo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.resp.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface MaterialRepository extends IService<MaterialDo> {

    PageResult<MaterialEntity> materialPageQuery(MaterialQueryEntity materialQueryEntity);

    MaterialEntity getMaterialByMaterialCode(String materialId);

    MaterialEntity getById(Long id);

    boolean updateMaterial(MaterialEntity materialEntity);

    boolean editMaterial(MaterialEntity materialEntit);

    boolean delMaterial(Long id);

    boolean delete(String materialCode);

    boolean edit(MaterialImportEntity entity);

    boolean add(MaterialImportEntity entity);

    MaterialEntity getByName(String materialName);

    MaterialEntity getByCode(String code);

    List<MaterialEntity> queryAll();

    List<MaterialEntity> listMaterialByMaterialCode(String materialCode);

    List<MaterialEntity> list(MaterialQueryEntity materialQueryEntity);

    List<MaterialEntity> queryAllByCode(String materialCode);
}
