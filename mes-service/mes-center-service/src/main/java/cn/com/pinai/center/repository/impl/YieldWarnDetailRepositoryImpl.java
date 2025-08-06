package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.api.resp.YieldDetailOutput;
import cn.com.pinai.center.bean.dataobject.YieldWarnDetailDo;
import cn.com.pinai.center.bean.entity.YieldWarnDetailEntity;
import cn.com.pinai.center.converter.YieldWarnDetailConverter;
import cn.com.pinai.center.mapper.YieldWarnDetailMapper;
import cn.com.pinai.center.repository.YieldWarnDetailRepository;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2023/2/8 15:52
 */
@Repository
@Slf4j
public class YieldWarnDetailRepositoryImpl extends ServiceImpl<YieldWarnDetailMapper, YieldWarnDetailDo> implements YieldWarnDetailRepository {

    @Resource
    private YieldWarnDetailConverter converter;
    @Resource
    private YieldWarnDetailMapper mapper;

    @Override
    public void addInBatch(String warnId, List<YieldWarnDetailEntity> list){
        List<YieldWarnDetailDo> detailDoList = new ArrayList<>();
        for(YieldWarnDetailEntity entity : list){
            entity.setWarnId(warnId);
            detailDoList.add(converter.entityToDo(entity));
        }
        super.saveBatch(detailDoList);
    }

    @Override
    public List<YieldWarnDetailEntity> queryByWarnCode(String warnCode){
        LambdaQueryWrapper<YieldWarnDetailDo> queryWrapper = Wrappers.lambdaQuery(YieldWarnDetailDo.class);
        queryWrapper.eq(YieldWarnDetailDo::getWarnId,warnCode);
        return converter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<YieldDetailOutput> queryForExport(String warnId){
        LambdaQueryWrapper<YieldWarnDetailDo> queryWrapper = Wrappers.lambdaQuery(YieldWarnDetailDo.class);
        queryWrapper.eq(YieldWarnDetailDo::getWarnId,warnId);
        List<YieldWarnDetailDo> detailDoList = super.list(queryWrapper);
        List<YieldDetailOutput> outputList = new ArrayList<>();
        for(YieldWarnDetailDo item: detailDoList){
            YieldDetailOutput output = new YieldDetailOutput();
            output.setWarnId(item.getWarnId());
            output.setId(item.getId());
            output.setEquipmentId(item.getEquipmentId());
            output.setGaugeId(item.getGaugeId());
            output.setReportTime(item.getReportTime());
            output.setResult(item.getResult());
            output.setMaterialProductionCode(item.getMaterialProductionCode());
        }
        return outputList;
    }


}
