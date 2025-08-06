package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * (TWorkProcedure)实体类
 *
 * @author makejava
 * @since 2021-12-30 14:56:04
 */
@TableName("t_warning_email")
@EqualsAndHashCode(callSuper = true)
@Data
public class WorkProcedureWarningEmailDo extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 被通知人
     */
    private String emailUser;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 通知类型
     */
    private  String type;


}
