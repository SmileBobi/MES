package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.entity.ResistanceDataEntity;
import cn.com.pinai.center.bean.entity.ResistanceReceiveDataEntity;
import cn.com.pinai.center.bean.entity.ResistanceReportEntity;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.ext.ReportExtPnt;
import cn.com.pinai.center.service.ResistanceReportService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.extension.ExtensionExecutor;
import cn.com.pinai.core.extension.dto.BizScenario;
import com.alibaba.fastjson.JSON;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author linpl
 * @since 2022-01-15 10:50:23
 */
@Service
public class ResistanceReportServiceImpl implements ResistanceReportService {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;

    @Resource
    private ExtensionExecutor extensionExecutor;

    @Override
    public Response resistanceReport(ResistanceReceiveDataEntity entity) {
        ResistanceReportEntity reportEntity = materialProduceReportConverter.resistanceDataEnityToReportEntity(entity);
        List<ResistanceDataEntity> resistanceList = entity.getResistanceList();
        reportEntity.setExtraInfo(JSON.toJSONString(resistanceList));
        reportEntity.setReportType(ReportTypeEnum.RESISTOR.getType());
        extensionExecutor.execute(ReportExtPnt.class, BizScenario.valueOf(reportEntity.getReportType()), ext -> ext.report(reportEntity));
        return Response.OK_VOID;
    }
}