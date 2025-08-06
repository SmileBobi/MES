package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@TableName(value = "t_exam_question_bank", autoResultMap = true)
@Data
public class ExamQuestionBankDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 试题唯一标识
     */
    private String questionId;

    /**
     * 试题类型
     */
    private String questionType;

    /**
     * 范围名称
     */
    private String machineTypeName;

    /**
     * 考察范围编码
     */
    private String scopeId;

    /**
     * 试题内容
     */
    private String questionContent;

    /**
     * 试题选项
     */
    private String questionOption;

    /**
     * 是否多选
     */
    private String isMultiple;

    /**
     * 试题答案
     */
    private String questionResult;

}
