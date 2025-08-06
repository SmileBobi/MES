package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.dataobject.BoxNumberManagementDO;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

public interface BoxNumberManagementMapper extends BaseMapper<BoxNumberManagementDO> {
    List<MaterialProduceReportEntity> getMaterialDate(String boxNumber);
}
