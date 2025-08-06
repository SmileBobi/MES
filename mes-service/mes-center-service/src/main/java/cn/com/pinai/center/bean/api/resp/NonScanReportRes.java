package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.center.bean.entity.NonScanReportEntity;
import lombok.Data;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2023/1/29 13:59
 */
@Data
public class NonScanReportRes extends NonScanReportEntity {
    private String plannedQuantity;
    private String reportUserName;
}
