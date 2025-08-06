
package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.ExamPaperEntity;
import cn.com.pinai.center.bean.entity.ExamPaperQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
 * @author ljz
 * @date 2024/10/11
 * @description 试卷respository接口
 */

public interface ExamPaperRepository {

    boolean add(ExamPaperEntity entity);

    boolean edit(ExamPaperEntity entity);

    boolean delete(String id);

    PageResult<ExamPaperEntity> pageQuery(ExamPaperQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

    ExamPaperEntity getOneByPaperName(String paperName);

    ExamPaperEntity getOneByPaperId(String paperId);

    ExamPaperEntity getOneByPaperNameExcludePaperId(String paperName, String paperId);

    ExamPaperEntity getOneById(String id);

    boolean savePendingUserIds(String paperId, String pendingUserIds, Integer userCount);

    boolean updatePaperStatus(String paperId, String status);
}
