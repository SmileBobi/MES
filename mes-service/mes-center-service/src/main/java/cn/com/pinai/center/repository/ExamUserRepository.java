
package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.ExamUserEntity;
import cn.com.pinai.center.bean.entity.ExamUserQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 用户试卷repository接口
 */

public interface ExamUserRepository {

    PageResult<ExamUserEntity> pageQuery(ExamUserQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

    ExamUserEntity getOneById(Long id);

    boolean updateExamUserEntity(ExamUserEntity examUserEntity);

    boolean add(ExamUserEntity examUserEntity);

    ExamUserEntity findByUserIdAndPaperId(String userId, String paperId);

    ExamUserEntity getOneByIds(String userId, String paperId);

    boolean updateUserExamStatusByPaperId(String paperId, String status);

    List<ExamUserEntity> findByPaperIdAndStatus(String paperId, String status);

}
