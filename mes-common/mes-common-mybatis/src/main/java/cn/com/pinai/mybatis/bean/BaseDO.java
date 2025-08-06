package cn.com.pinai.mybatis.bean;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class BaseDO {

    @TableField(fill = FieldFill.INSERT)
    protected String createUser;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    protected String updateUser;

    @TableField(fill = FieldFill.INSERT)
    protected Date createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    protected Date updateTime;

}
