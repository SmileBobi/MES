
package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 个人试卷表
 */
@TableName(value = "t_exam_user", autoResultMap = true)
@Data
public class ExamUserDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 用户ID */
    private String userId;

    /**
     * 试卷编码
     */
    private String paperId;

    /**
     * 试卷名称
     */
    private String paperName;
    /**
     * 试题数量
     */
    private Integer questionCount;

    /**
     * 答题时长（分钟）
     */
    private Integer examDuration;

    /**
     * 试卷状态
     */
    private String paperStatus;

    /** 考试状态 */
    private String examStatus;

    /** 考试开始时间 */
    private Date startTime;

    /** 考试结束时间 */
    private Date endTime;
}
