package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.constant.HandleResultType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StatusHandleEntity {

    private String id;

    private String result = HandleResultType.FAIL;

    private String message;

    public StatusHandleEntity(String id) {
        this.id = id;
    }

    public StatusHandleEntity(String id, String result) {
        this.id = id;
        this.result = result;
    }
}