package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.SerialNumberRuleFeign;
import cn.com.pinai.center.bean.api.req.SerialNumberRulePageQueryReq;
import cn.com.pinai.center.bean.api.resp.SerialNumberRuleOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.SERIAL_NUMBER_RULE_EXPORT)
public class SerialNumberRuleExcelExportHandler implements ExcelExportHandler<SerialNumberRuleOutput, SerialNumberRulePageQueryReq> {

    @Resource
    private SerialNumberRuleFeign serialNumberRuleFeign;

    @Override
    public Class<SerialNumberRuleOutput> getHeadClass() {
        return SerialNumberRuleOutput.class;
    }

    @Override
    public Class<SerialNumberRulePageQueryReq> getParamClass() {
        return SerialNumberRulePageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "序列号编码规则列表";
    }

    @Override
    public FmExportApi<SerialNumberRuleOutput, SerialNumberRulePageQueryReq> getExportApi() {
        return serialNumberRuleFeign;
    }
}
