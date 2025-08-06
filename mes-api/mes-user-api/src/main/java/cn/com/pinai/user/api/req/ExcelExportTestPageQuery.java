package cn.com.pinai.user.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class ExcelExportTestPageQuery extends PageQueryRequest {

    private String name;

    private Long longValue;

    private List<Date> dateInterval;

}
