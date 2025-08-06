package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.GaugeSheetEntity;
import cn.com.pinai.center.bean.entity.GaugeSheetQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * 治具图纸记录
 *
 * @author junhe
 */
public interface GaugeSheetService {

    PageResult<GaugeSheetEntity> pageQuery(GaugeSheetQueryEntity gaugeSheetQueryEntity, PageQueryEntity pageQueryEntity);

    List<GaugeSheetEntity> queryAll();

    Boolean delete(String sheetCode);
}
