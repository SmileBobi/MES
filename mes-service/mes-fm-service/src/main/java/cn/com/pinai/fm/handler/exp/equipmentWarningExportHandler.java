package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.EquipmentWarningFeign;
import cn.com.pinai.center.bean.api.req.EquipmentWarningPageQueryReq;
import cn.com.pinai.center.bean.api.resp.EquipmentWarningOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.EQUIPMENT_WARNING_EXPORT)
public class equipmentWarningExportHandler implements ExcelExportHandler<EquipmentWarningOutput, EquipmentWarningPageQueryReq> {

    @Resource
    private EquipmentWarningFeign equipmentWarningFeign;

    @Override
    public Class<EquipmentWarningOutput> getHeadClass() {
        return EquipmentWarningOutput.class;
    }

    @Override
    public Class<EquipmentWarningPageQueryReq> getParamClass() {
        return EquipmentWarningPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "设备良率统计列表";
    }

    @Override
    public FmExportApi<EquipmentWarningOutput, EquipmentWarningPageQueryReq> getExportApi() {
        return equipmentWarningFeign;
    }
}
