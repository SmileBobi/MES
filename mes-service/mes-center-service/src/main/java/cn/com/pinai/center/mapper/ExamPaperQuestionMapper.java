
package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.dataobject.ExamPaperQuestionDO;
import cn.com.pinai.center.bean.entity.ExamPaperAnsweredQuestionDetailEntity;
import cn.com.pinai.center.bean.entity.ExamPaperQuestionDetailEntity;
import cn.com.pinai.center.bean.entity.ExamPaperQuestionScoreDetailEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 试卷题目Mapper接口
 */
public interface ExamPaperQuestionMapper extends BaseMapper<ExamPaperQuestionDO> {

    int deleteByPaperId(@Param("paperId") String paperId);

    List<ExamPaperQuestionDetailEntity> getQuestionDetailByPaperId(@Param("paperId") String paperId);

    List<ExamPaperQuestionScoreDetailEntity> getQuestionScoreDetailByPaperId(@Param("paperId") String paperId);

    List<ExamPaperAnsweredQuestionDetailEntity> getAnsweredQuestionDetailByPaperId(@Param("userId") String userId, @Param("paperId") String paperId);

    ExamPaperQuestionScoreDetailEntity getOneByQuestionIdAndPaperId(@Param("questionId") String questionId, @Param("paperId") String paperId);

    /**
     * 根据试卷id查询题目id集合
     *
     * @param paperId
     * @return
     */
    List<String> getQuestionIdsByPaperId(@Param("paperId") String paperId);
}
