
package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @author ljz
 * @date 2024/10/11
 * @description 试卷数据对象
 */

@TableName(value = "t_exam_paper", autoResultMap = true)
@Data
public class ExamPaperDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 试卷编码 */
    private String paperId;

    /** 试卷名称 */
    private String paperName;

    /**
     * 试卷配置
     */
    private String paperConfig;

    /** 试题数量 */
    private Integer questionCount;

    /** 答题时长（分钟） */
    private Integer examDuration;

    /** 试卷状态 */
    private String status;

    /** 选择人数 */
    private Integer userCount;

    /**
     * 待分发的员工 ID
     */
    private String pendingUserIds;
}
