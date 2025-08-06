package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.CheckReportDataEntity;
import cn.com.pinai.center.bean.entity.NTCReceiveDataEntity;
import cn.com.pinai.center.bean.entity.NTCReportEntity;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.ext.ReportExtPnt;
import cn.com.pinai.center.service.NTCReportService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.extension.ExtensionExecutor;
import cn.com.pinai.core.extension.dto.BizScenario;
import com.alibaba.fastjson.JSON;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author linpl
 * @since 2022-01-15 10:50:23
 */
@Service
public class NTCReportServiceImpl implements NTCReportService {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;

    @Resource
    private ExtensionExecutor extensionExecutor;

    @Override
    public Response NTCReport(NTCReceiveDataEntity entity) {
        NTCReportEntity reportEntity = materialProduceReportConverter.NTCDataEnityToReportEntity(entity);
        reportEntity.setExtraInfo(JSON.toJSONString(entity.getImgList()));
        reportEntity.setReportType(ReportTypeEnum.NTC.getType());
        extensionExecutor.execute(ReportExtPnt.class, BizScenario.valueOf(reportEntity.getReportType()), ext -> ext.report(reportEntity));
        return Response.OK_VOID;
    }

    @Override
    public Response checkReport(CheckReportDataEntity entity) {
        NTCReportEntity ccdReportEntity = materialProduceReportConverter.ReportDataEnityToNTCReportEntity(entity);
        return extensionExecutor.execute(ReportExtPnt.class,
                BizScenario.valueOf(ccdReportEntity.getReportType()),
                ext -> ext.checkReport(ccdReportEntity));
    }
}