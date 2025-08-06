package cn.com.pinai.center.ext.impl;

import cn.com.pinai.center.bean.entity.PressFitReportEntity;
import cn.com.pinai.center.constant.ReportTypeConstant;
import cn.com.pinai.center.ext.AbstractReportExtPnt;
import cn.com.pinai.core.extension.Extension;

/**
 * 压合报告分机
 *
 * @author pinai
 * @date 2023/08/01
 */
@Extension(bizId = ReportTypeConstant.PRESS)
public class PressFitReportExtPnt extends AbstractReportExtPnt<PressFitReportEntity> {
}
