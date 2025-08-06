
package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.ExamPaperAddReq;
import cn.com.pinai.center.bean.api.req.ExamPaperEditReq;
import cn.com.pinai.center.bean.entity.ExamPaperEntity;
import cn.com.pinai.center.bean.entity.ExamPaperPreviewEntity;
import cn.com.pinai.center.bean.entity.ExamPaperQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * @author ljz
 * @date 2024/10/11
 * @description 试卷service接口
 */

public interface ExamPaperService {

    boolean add(ExamPaperAddReq req);

    boolean edit(ExamPaperEditReq req);

    boolean delete(String id);

    PageResult<ExamPaperEntity> pageQuery(ExamPaperQueryEntity queryEntity, PageQueryEntity pageQuery);

    ExamPaperPreviewEntity examPaperPreview(String paperId);

    boolean savePendingUserIds(String paperId, List<String> userIds);

    void distributePapers(String paperId);

    void collectPapers(String paperId);

    boolean checkPaperCollect(String paperId);

    ExamPaperEntity getOneByPaperId(String paperId);
}
