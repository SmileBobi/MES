package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.BaseTimeIntervalEntity;
import lombok.Data;

/**
 * @author ljz
 */
@Data
public class PdaShippingLabelQueryEntity extends BaseTimeIntervalEntity {

    private String type;

    private String customId;

}
