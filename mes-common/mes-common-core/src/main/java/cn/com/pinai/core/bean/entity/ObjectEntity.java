package cn.com.pinai.core.bean.entity;

import cn.com.pinai.core.annotation.Query;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

import static com.baomidou.mybatisplus.annotation.FieldFill.INSERT;
import static com.baomidou.mybatisplus.annotation.FieldFill.UPDATE;

@Getter
@Setter
public abstract class ObjectEntity implements Serializable {

    @Query
    @TableField(fill = INSERT)
    protected String createUser;

    @TableField(fill = UPDATE)
    protected String updateUser;

    @TableField(fill = INSERT)
    protected Date createTime;

    @TableField(fill = UPDATE)
    protected Date updateTime;

}
