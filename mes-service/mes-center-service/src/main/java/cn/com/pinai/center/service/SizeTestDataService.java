package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.QualitySizeReq;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;

import java.util.List;

public interface SizeTestDataService {

    /**
     * excel导入数据处理
     * @param entities
     * @return
     */
    Response<String> importSave(List<SizeTestDataImportEntity> entities, Integer importType);

    boolean add(SizeTestDataEntity sizeTestDataEntity);

    boolean addBatch(List<SizeTestDataEntity> entityList);

    PageResult<SizeTestDataEntity> pageQuery(SizeTestDataQueryEntity sizeTestDataQueryEntity, PageQueryEntity pageQuery);

    boolean delete(String id);

    boolean edit(SizeTestDataEntity sizeTestDataEntity);

    /**
     * 尺寸测试数据预览
     */
    TestDataPreviewReturnEntity sizePreview(QualitySizeReq qualitySize);

    /**
     * 根据联合主键查询记录（物料编码+制造站别+尺寸标准为联合主键）
     * @param materialCode
     * @param produceCode
     * @param standard
     * @return
     */
    List<SizeTestDataEntity> groupByCreateTime(String materialCode, String produceCode, String standard);
}
