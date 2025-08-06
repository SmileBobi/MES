package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
@ApiModel(description = "排班物料编辑入参")
public class ShiftsMaterialEditReq extends CommonRequest {

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern="yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("日期")
    @NotNull(message = "日期不能为空")
    private Date shiftDate;

    @ApiModelProperty("班次类型 ('day' 表示白班，'night' 表示夜班)")
    @NotBlank(message = "班次类型不能为空")
    private String shiftType;

}