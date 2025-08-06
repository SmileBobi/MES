package cn.com.pinai.center.bean.api.resp;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.io.Serializable;

@Data
public class ProductionLineTimeOutput implements Serializable {

    private String shift;

    private String startTime;

    private String endTime;

}
