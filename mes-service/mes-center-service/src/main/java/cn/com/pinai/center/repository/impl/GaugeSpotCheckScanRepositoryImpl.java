package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.GaugeSpotCheckRecordsDO;;
import cn.com.pinai.center.bean.entity.GaugeSpotCheckRecordsEntity;
import cn.com.pinai.center.converter.GaugeSpotCheckRecordsConverter;
import cn.com.pinai.center.mapper.GaugeSpotCheckRecordsMapper;
import cn.com.pinai.center.repository.GaugeSpotCheckScanRepository;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 数据操作层
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
@Repository
public class GaugeSpotCheckScanRepositoryImpl extends ServiceImpl<GaugeSpotCheckRecordsMapper, GaugeSpotCheckRecordsDO> implements GaugeSpotCheckScanRepository {

    @Resource
    private GaugeSpotCheckRecordsConverter gaugeSpotCheckRecordsConverter;



    @Override
    public boolean batchAdd(List<GaugeSpotCheckRecordsEntity> gaugeSpotCheckRecords) {
        return super.saveBatch(gaugeSpotCheckRecordsConverter.entitiesToDos(gaugeSpotCheckRecords));
    }

    @Override
    public List<GaugeSpotCheckRecordsEntity> getLastGaugeSpotCheckByGaugeCode(String gaugeCode){
        LambdaQueryWrapper<GaugeSpotCheckRecordsDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeSpotCheckRecordsDO::getGaugeCode, gaugeCode);
        queryWrapper.orderByDesc(GaugeSpotCheckRecordsDO::getCreateTime);
        return gaugeSpotCheckRecordsConverter.dosToEntities(super.list(queryWrapper));
    }

}