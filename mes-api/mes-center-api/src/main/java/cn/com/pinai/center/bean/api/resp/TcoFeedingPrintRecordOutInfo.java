package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * TCO投料打印记录输出信息
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@Data
public class TcoFeedingPrintRecordOutInfo extends CommonOutput {

    @ApiModelProperty(value = "成品料号")
    private String finishedProductMaterialCode;

    @ApiModelProperty(value = "TCO料号")
    private String shipmentItemNo;

    @ApiModelProperty(value = "铜片类别")
    private String copperPlateModel;

    @ApiModelProperty(value = "日期")
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date printTime;

    @ApiModelProperty(value = "班次")
    private String classes;

    @ApiModelProperty(value = "数量")
    private Integer count;

    @ApiModelProperty(value = "原材料批次号")
    private String materialCode;

    @ApiModelProperty(value = "二维码")
    private String qrCode;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "创建人名称")
    private String createUser;

    @ApiModelProperty("修改用户名称")
    private String updateUser;

    @ApiModelProperty(value = "")
    private Integer id;

    @ApiModelProperty(value = "剩余数量")
    private Integer residueCount;

    @ApiModelProperty(value = "已消耗数量")
    private Integer deductionOfRemainingQuantity;

    @ApiModelProperty(value = "打印次数")
    private Integer number;

    @ApiModelProperty(value = "投料id")
    private Integer feedingId;

    @ApiModelProperty(value = "是否结转（1:是，0：否）")
    private String isForward;

    @ApiModelProperty(value = "摆放数量")
    private Integer swingCount;

    @ApiModelProperty(value = "NG数量")
    private Integer ngCount;

}
