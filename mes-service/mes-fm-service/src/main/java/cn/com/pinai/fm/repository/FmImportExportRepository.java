package cn.com.pinai.fm.repository;

import cn.com.pinai.fm.bean.entity.FmImportExportEntity;
import cn.com.pinai.fm.bean.entity.FmImportExportQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

public interface FmImportExportRepository {

    boolean save(FmImportExportEntity fmImportExportEntity);

    boolean executeError(String fmTaskId, String errorMsg);

    boolean taskExecute(String fmTaskId, Integer total, Boolean isUpdateExecutionTime);

    boolean taskComplete(String fmTaskId, Integer successCount, Integer failCount, String successFileName, String failFileName);

    PageResult<FmImportExportEntity> pageQuery(FmImportExportQueryEntity fmImportExportQueryEntity, PageQueryEntity pageQueryEntity);

    /**
     * 更新任务状态
     * @param fmTaskId
     * @param status
     * @return
     */
    boolean updateByFmTaskId(String fmTaskId, String status,int total,int error);
}
