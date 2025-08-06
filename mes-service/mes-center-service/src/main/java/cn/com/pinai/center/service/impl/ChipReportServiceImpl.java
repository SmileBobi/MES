package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.ext.ReportExtPnt;
import cn.com.pinai.center.repository.MaterialProduceReportRepository;
import cn.com.pinai.center.service.CCDReportService;
import cn.com.pinai.center.service.ChipReportService;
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
 * @since 2023-10-12 10:50:23
 */
@Service
public class ChipReportServiceImpl implements ChipReportService {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;

    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;

    @Resource
    private ExtensionExecutor extensionExecutor;


    @Override
    public Response checkReport(CheckReportDataEntity entity) {
        ChipReportEntity chipReportEntity = materialProduceReportConverter.ReportDataEnityToChipReportEntity(entity);
        return extensionExecutor.execute(ReportExtPnt.class,
                BizScenario.valueOf(chipReportEntity.getReportType()),
                ext -> ext.checkReport(chipReportEntity));
    }

    @Override
    public Response ChipReport(ChipReceiveDataEntity entity) {
        ChipReportEntity reportEntity = materialProduceReportConverter.ChipDataEnityToReportEntity(entity);
        reportEntity.setExtraInfo(JSON.toJSONString(entity.getImgList()));
        reportEntity.setReportType(ReportTypeEnum.CHIP.getType());
        extensionExecutor.execute(ReportExtPnt.class, BizScenario.valueOf(reportEntity.getReportType()), ext -> ext.report(reportEntity));
        return Response.OK_VOID;
    }
}