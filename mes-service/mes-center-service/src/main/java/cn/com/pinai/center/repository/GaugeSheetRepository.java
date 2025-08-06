package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.GaugeSheetEntity;
import cn.com.pinai.center.bean.entity.GaugeSheetQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface GaugeSheetRepository {

    PageResult<GaugeSheetEntity> pageQuery(GaugeSheetQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

    List<GaugeSheetEntity> queryAll();

    GaugeSheetEntity queryBySheetCode(String sheetCode);

    Boolean delete(String sheetCode);
}
