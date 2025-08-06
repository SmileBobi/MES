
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
 * @description 员工成绩表
 */
@TableName(value = "t_exam_user_score", autoResultMap = true)
@Data
public class ExamUserScoreDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 员工ID */
    private String userId;

    /** 员工ID */
    private String userName;

    /** 手机号 */
    private String phone;

    /** 试卷编码 */
    private String paperId;

    /** 试卷名称 */
    private String paperName;

    /** 得分 */
    private Double score;

    /** 考试完成时间 */
    private Date examTime;

}
