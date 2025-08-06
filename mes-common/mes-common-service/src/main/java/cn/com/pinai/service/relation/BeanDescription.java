package cn.com.pinai.service.relation;

import cn.hutool.core.util.StrUtil;
import lombok.Data;

import java.io.Serializable;

@Data
public class BeanDescription implements Serializable {

    public BeanDescription(Object obj) {
        this.obj = obj;
    }

    private Object obj;

    private Object relationValue;

}
