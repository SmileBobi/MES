package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.QualitySizeReq;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;

import java.util.List;

public interface PullTestDataService {

    /**
     * excel导入数据处理
     * @param entities
     * @return
     */
    Response importSave(List<PullTestDataImportEntity> entities, Integer importType);

    boolean add(PullTestDataEntity pullTestDataEntity);

    boolean addBatch(List<PullTestDataEntity> entityList);

    PageResult<PullTestDataEntity> pageQuery(PullTestDataQueryEntity pullTestDataQueryEntity, PageQueryEntity pageQuery);

    boolean delete(String id);

    boolean edit(PullTestDataEntity pullTestDataEntity);

    TestDataPreviewReturnEntity pullPreview(QualitySizeReq qualitySize);

    List<PullTestDataEntity> groupByCreateTime(String materialCode, String produceCode, String standardName);
}
