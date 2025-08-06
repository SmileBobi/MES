
package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.ExamPaperUserPreviewEntity;
import cn.com.pinai.center.bean.entity.ExamUserScoreEntity;
import cn.com.pinai.center.bean.entity.ExamUserScoreQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 员工成绩service接口
 */

public interface ExamUserScoreService {

    boolean add(ExamUserScoreEntity entity);

    boolean edit(ExamUserScoreEntity entity);

    boolean delete(String id);

    PageResult<ExamUserScoreEntity> pageQuery(ExamUserScoreQueryEntity queryEntity, PageQueryEntity pageQuery);

    ExamPaperUserPreviewEntity viewPaper(String userId, String paperId);
}
