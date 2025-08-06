package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.QualitySizeReq;
import cn.com.pinai.center.bean.api.req.TorsionTestDataAddReq;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;

import java.util.List;

public interface TorsionTestDataService {

    /**
     * excel导入数据处理
     * @param entities
     * @return
     */
    Response importSave(List<TorsionTestDataImportEntity> entities, Integer importType);

    boolean add(TorsionTestDataEntity torsionTestDataEntity);

    boolean addBatch(List<TorsionTestDataEntity> entityList);

    PageResult<TorsionTestDataEntity> pageQuery(TorsionTestDataQueryEntity torsionTestDataQueryEntity, PageQueryEntity pageQuery);

    boolean delete(String id);

    boolean edit(TorsionTestDataEntity torsionTestDataEntity);

    Boolean checkRepeatData(TorsionTestDataAddReq torsionTestDataAddReq);

    TestDataPreviewReturnEntity torsionPreview(QualitySizeReq qualitySize);
}
