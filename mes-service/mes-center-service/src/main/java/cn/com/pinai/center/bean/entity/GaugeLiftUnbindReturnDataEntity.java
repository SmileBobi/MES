package cn.com.pinai.center.bean.entity;

import lombok.Data;

/**
 * @author junhe
 * @date 2024/4/18 15:08
 */
@Data
public class GaugeLiftUnbindReturnDataEntity {

    /**
     * 上、下、左、右说明
     */
    private String tag;

    private MaterialProduceReportEntity materialProduceReportEntity;

}

