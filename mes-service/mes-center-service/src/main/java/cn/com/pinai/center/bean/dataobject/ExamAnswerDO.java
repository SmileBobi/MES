
package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 员工答题表
 */
@TableName(value = "t_exam_answer", autoResultMap = true)
@Data
public class ExamAnswerDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 员工ID */
    private String userId;

    /** 试卷编码 */
    private String paperId;

    /** 试题ID */
    private String questionId;

    /** 员工答案 */
    private String answerContent;

}
