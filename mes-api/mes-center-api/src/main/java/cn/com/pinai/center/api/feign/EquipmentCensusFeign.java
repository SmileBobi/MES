package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.CensusQueryReq;
import cn.com.pinai.center.bean.api.resp.EquipmentCensusReportOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * 设备良率统计
 *
 * @author pinai
 * @date 2022/01/11
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "EquipmentCensusFeign")
public interface EquipmentCensusFeign extends FmExportApi<EquipmentCensusReportOutInfo, CensusQueryReq> {


}
