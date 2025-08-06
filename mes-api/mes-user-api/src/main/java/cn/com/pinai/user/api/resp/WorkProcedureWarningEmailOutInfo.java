package cn.com.pinai.user.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "预警邮箱基本信息")
public class WorkProcedureWarningEmailOutInfo extends CommonOutput {
    /**
     * id自增
     */
    private Long id;

    /**
     * 被通知人姓名
     */
    private String emailUser;

    /**
     * 邮箱
     */
    private String email;


    /**
     * 创建用户
     */
    protected String createUser;

    /**
     * 修改用户
     */
    protected String updateUser;


    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;
    /**
     * 预警类型1-预警 2-工时
     */
    private String type;
}
