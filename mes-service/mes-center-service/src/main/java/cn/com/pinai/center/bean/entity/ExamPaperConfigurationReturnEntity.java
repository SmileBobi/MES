
package cn.com.pinai.center.bean.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 试卷配置列表返回
 *
 * @author ljz
 * @date 2024/10/11
 * @description 试卷配置返回实体
 */

@Data
public class ExamPaperConfigurationReturnEntity extends ExamPaperConfigurationEntity {

    @ApiModelProperty(value = "总题数")
    private Integer questionAllCount;

}
