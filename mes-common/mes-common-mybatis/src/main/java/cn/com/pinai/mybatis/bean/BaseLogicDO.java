package cn.com.pinai.mybatis.bean;

import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class BaseLogicDO extends BaseDO {

    @TableLogic
    protected Date deleted;

}
