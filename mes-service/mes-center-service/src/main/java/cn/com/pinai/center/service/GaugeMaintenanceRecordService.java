package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.GaugeFileDetailsEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceRecordEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceRecordQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
public interface GaugeMaintenanceRecordService {

    boolean add(GaugeMaintenanceRecordEntity gaugeMaintenanceItemsEntity, List<Integer> contentIds);

    PageResult<GaugeMaintenanceRecordEntity> pageQuery(GaugeMaintenanceRecordQueryEntity gaugeMaintenanceRecordQueryEntity, PageQueryEntity pageQueryEntity);

    GaugeMaintenanceRecordEntity getOneByCodeAndStatus(String gaugeCode);

    GaugeFileDetailsEntity uploadFile(String fileType, MultipartFile file);

    boolean edit(GaugeMaintenanceRecordEntity recordEntity);
}
