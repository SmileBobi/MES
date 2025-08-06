
package cn.com.pinai.center.bean.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 试卷配置
 *
 * @author ljz
 * @date 2024/10/11
 * @description 试卷配置实体
 */

@Data
public class ExamPaperConfigurationEntity {

    @ApiModelProperty(value = "试卷题型")
    private String questionType;

    @ApiModelProperty(value = "机种名称")
    private String machineTypeName;

    @ApiModelProperty(value = "考察范围")
    private String scopeId;

    @ApiModelProperty(value = "题数")
    private Integer questionCount;

    @ApiModelProperty(value = "分值")
    private Double questionScore;

}
