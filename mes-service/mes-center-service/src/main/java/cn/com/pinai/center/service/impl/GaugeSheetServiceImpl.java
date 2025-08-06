package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.GaugeSheetEntity;
import cn.com.pinai.center.bean.entity.GaugeSheetQueryEntity;
import cn.com.pinai.center.repository.GaugeRepository;
import cn.com.pinai.center.repository.GaugeSheetRepository;
import cn.com.pinai.center.service.GaugeSheetService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.relation.InjectRelation;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * C0015标签打印记录服务impl
 *
 * @author junhe
 */
@Service
public class GaugeSheetServiceImpl implements GaugeSheetService {

    @Resource
    private GaugeSheetRepository gaugeSheetRepository;
    @Resource
    private GaugeRepository gaugeRepository;

    @Override
    public PageResult<GaugeSheetEntity> pageQuery(GaugeSheetQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        PageResult<GaugeSheetEntity> pageResult = gaugeSheetRepository.pageQuery(queryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<GaugeSheetEntity> queryAll() {
        List<GaugeSheetEntity> data = gaugeSheetRepository.queryAll();
        return data;
    }

    @Override
    public Boolean delete(String sheetCode) {
        // 删除相关治具的图纸信息
        gaugeRepository.updateBySheetCode(sheetCode);
        // 删除图纸信息
        return gaugeSheetRepository.delete(sheetCode);
    }
}
