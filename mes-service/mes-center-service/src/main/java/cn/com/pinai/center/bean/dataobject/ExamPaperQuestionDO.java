
package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 试卷题目关联表
 */
@TableName(value = "t_exam_paper_question", autoResultMap = true)
@Data
public class ExamPaperQuestionDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 试卷编码 */
    private String paperId;

    /** 试题唯一标识 */
    private String questionId;

    /**
     * 试题分数
     */
    private Double questionScore;
}
