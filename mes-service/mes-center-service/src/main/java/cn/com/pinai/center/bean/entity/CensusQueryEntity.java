package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Data
@ApiModel("设备良率统计")
public class CensusQueryEntity extends PageQueryRequest {

    private String equipmentId;

    private List<LocalDateTime> createTimeInterval;
}
