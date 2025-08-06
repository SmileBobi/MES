package cn.com.pinai.user.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "工序基本信息")
public class WorkProcedureOutInfo extends CommonOutput {
    /**
     * id自增
     */
    private Long id;

    /**
     * 单据编号
     */
    private String code;

    /**
     * 工厂名称
     */
    private String name;

    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer status;

    /**
     * 预警工序：1. 是   2. 否
     */
    private Integer warningProcedure;

    /**
     * 良率下限
     */
    private Double lowLimit;

    /**
     * 是否计算复判:1. 是   2. 否
     */
    private Integer calculateReJudgment;

    /**
     * 创建用户
     */
    protected String createUser;

    /**
     * 修改用户
     */
    protected String updateUser;

    /**
     * 审核用户
     */
    protected String checkUser;

    /**
     * 审核时间
     */
    private Date checkTime;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;
}
