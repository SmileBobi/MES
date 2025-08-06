package cn.com.pinai.user.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "预警配置基本信息")
public class WorkProcedureWarningConfigOutInfo extends CommonOutput {
    /**
     * id自增
     */
    private Long id;

    /**
     * 预警时间间隔
     */
    private Integer warningTimeInterval;

    /**
     * 预警数量下限
     */
    private Integer warningLowLimit;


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
}
