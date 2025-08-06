package cn.com.pinai.core.bean.entity;

import cn.com.pinai.core.constant.HandleResultType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HandleEntity {

    private String serialNumber;

    private String result = HandleResultType.FAIL;

    private String message;

    /**
     * 操作
     */
    private String operation;

    public HandleEntity(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public HandleEntity(String serialNumber, String result) {
        this.serialNumber = serialNumber;
        this.result = result;
    }
}