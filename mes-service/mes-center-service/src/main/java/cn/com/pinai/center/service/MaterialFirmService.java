package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.resp.MaterialFirmOutInfo;
import cn.com.pinai.center.bean.entity.MaterialFirmEntity;
import cn.com.pinai.center.bean.entity.MaterialFirmQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface MaterialFirmService {

    boolean add(MaterialFirmEntity materialFirmEntity);

    PageResult<MaterialFirmEntity> pageQuery(MaterialFirmQueryEntity materialFirmQueryEntity, PageQueryEntity pageQuery);

    boolean delete(String id);

    boolean edit(MaterialFirmEntity materialFirmEntity);

    List<MaterialFirmOutInfo> listByMaterialCode(String materialCode);

    List<MaterialFirmOutInfo> listAllFirms();
}
