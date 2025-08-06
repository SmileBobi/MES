
package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.ExamUserScoreEntity;
import cn.com.pinai.center.bean.entity.ExamUserScoreQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.math.BigDecimal;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 员工成绩repository接口
 */

public interface ExamUserScoreRepository {

    boolean add(ExamUserScoreEntity entity);

    boolean edit(ExamUserScoreEntity entity);

    boolean delete(String id);

    PageResult<ExamUserScoreEntity> pageQuery(ExamUserScoreQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

    ExamUserScoreEntity getScore(String userId, String paperId);

    ExamUserScoreEntity getOneByIds(String userId, String paperId);

    boolean updateUserScore(String userId, String paperId, BigDecimal totalScore);

}
