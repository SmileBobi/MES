package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.dataobject.FactoryCustomLabelCompareDO;
import cn.com.pinai.center.bean.entity.FactoryCustomLabelCompareEntity;
import cn.com.pinai.center.bean.entity.UserEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;


public interface FactoryCustomLabelCompareMapper extends BaseMapper<FactoryCustomLabelCompareDO> {

    /**
     * 获取tco追溯信息
     *
     * @param batchCode 厂内批次编码
     * @return {@link FactoryCustomLabelCompareEntity}
     */
    List<FactoryCustomLabelCompareEntity> getTcoRetrospectResults(String batchCode);

    /**
     * 根据用户id获取用户信息
     * @param userId
     * @return
     */
    UserEntity getUserInfoByUserId(String userId);
}
