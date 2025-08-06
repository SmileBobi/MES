package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.constant.HandleResultType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GaugeHandleEntity {

    private String gaugeCode;

    private String result = HandleResultType.FAIL;

    private String message;

    public GaugeHandleEntity(String gaugeCode) {
        this.gaugeCode = gaugeCode;
    }

    public GaugeHandleEntity(String gaugeCode, String result) {
        this.gaugeCode = gaugeCode;
        this.result = result;
    }
}