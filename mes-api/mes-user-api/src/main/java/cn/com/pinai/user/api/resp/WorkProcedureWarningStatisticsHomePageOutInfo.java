package cn.com.pinai.user.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.util.Date;
import java.util.List;

@Data
@ApiModel(value = "预警首页统计信息")
public class WorkProcedureWarningStatisticsHomePageOutInfo extends CommonOutput {
    /**
     * id自增
     */
    @ApiModelProperty("id自增")
    private Long id;

    /**
     * 工序编码
     */
    @ApiModelProperty("工序编码")
    private String code;

    /**
     * 工序名称
     */
    @ApiModelProperty("工序名称")
    private String name;

    /**
     * 预警次数
     */
    @ApiModelProperty("预警次数")
    private Integer warningCounts;

    /**
     * 最新取值时间
     */
    @ApiModelProperty("最新取值时间")
    private Date latestTime;

    /**
     * 取值时间集合
     */
    @ApiModelProperty("取值时间集合")
    private List<String> valueTime;

    /**
     * 各时间预警次数
     */
    @ApiModelProperty("各时间预警次数")
    private List<Integer> warningCountList;




}
