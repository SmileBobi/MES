package cn.com.pinai.center.ext;

import cn.com.pinai.center.bean.entity.BaseMaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.CancelReportEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.ReportEntity;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.extension.ExtensionPointI;

public interface ReportExtPnt<T extends BaseMaterialProduceReportEntity> extends ExtensionPointI {

    ReportEntity report(T baseMaterialProduceReportEntity);

    CancelReportEntity cancelReport(MaterialProduceReportEntity materialProduceReport);

    Response checkReport(T baseMaterialProduceReportEntity);
}
