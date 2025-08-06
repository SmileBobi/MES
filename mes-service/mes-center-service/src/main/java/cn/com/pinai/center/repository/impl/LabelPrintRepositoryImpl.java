package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.LabelPrintDO;
import cn.com.pinai.center.bean.entity.LabelPrintEntity;
import cn.com.pinai.center.bean.entity.LabelPrintQueryEntity;
import cn.com.pinai.center.converter.LabelPrintConverter;
import cn.com.pinai.center.converter.ProductionLineConverter;
import cn.com.pinai.center.mapper.LabelPrintMapper;
import cn.com.pinai.center.repository.LabelPrintRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Repository
public class LabelPrintRepositoryImpl extends ServiceImpl<LabelPrintMapper, LabelPrintDO> implements LabelPrintRepository {
    @Resource
    private LabelPrintConverter labelPrintConverter;

    @Resource
    private ProductionLineConverter productionLineConverter;

    @Override
    public void add(List<LabelPrintEntity> labelPrintList) {
        super.saveBatch(labelPrintConverter.entitiesToDos(labelPrintList));
    }

    @Override
    public void edit(LabelPrintEntity labelPrintEntity) {
        LambdaUpdateWrapper<LabelPrintDO> updateWrapper = Wrappers.lambdaUpdate();
        LabelPrintDO labelPrintDO = labelPrintConverter.entityToDo(labelPrintEntity);
        updateWrapper.eq(LabelPrintDO::getBatchCode, labelPrintDO.getBatchCode());
        updateWrapper.eq(LabelPrintDO::getMaterialCode, labelPrintDO.getMaterialCode());
        super.update(updateWrapper);
    }

    @Override
    public boolean delete(String batchCode) {
        LambdaQueryWrapper<LabelPrintDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(LabelPrintDO::getBatchCode, batchCode);
        return super.remove(wrapper);
    }

    @Override
    public PageResult<LabelPrintEntity> pageQuery(LabelPrintQueryEntity labelPrintQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<LabelPrintDO> wrapper = MybatisQueryHelper.buildQueryWrapper(labelPrintQueryEntity);
        wrapper.orderByDesc(LabelPrintDO::getCreateTime);
        wrapper.orderByDesc(LabelPrintDO::getBatchCode);
        Page<LabelPrintDO> page = new Page(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return labelPrintConverter.pageDoToPageEntity(super.page(page, wrapper));
    }

    @Override
    public List<LabelPrintEntity> allLabelPrint() {
        LambdaQueryWrapper<LabelPrintDO> wrapper = Wrappers.lambdaQuery();
        return labelPrintConverter.dosToEntities(super.list(wrapper));
    }

    @Override
    public LabelPrintEntity getEntityByBatchCode(String batchCode) {
        LambdaQueryWrapper<LabelPrintDO> queryWrapper = Wrappers.lambdaQuery(LabelPrintDO.class);
        return labelPrintConverter.doToEntity(super.getOne(queryWrapper.eq(LabelPrintDO::getBatchCode, batchCode)));
    }

    /**
     * 编码规则：当前时间+投料时间+流水号
     *
     * @param feedingTime
     * @param printNum
     * @return
     */
    @Override
    public List<String> getBatchCodeByFeedingTime(Date feedingTime, Integer printNum) {
        List<String> batchCodes = new ArrayList<String>();
        // 投料时间
        String timeCode = DateUtil.format(feedingTime, "yyMMdd");
        // 厂内批次编码流水号
        String serialNumber = DateUtil.format(new Date(), "yyMMdd") + timeCode + String.format("%04d", 1);

        LambdaQueryWrapper<LabelPrintDO> queryWrapper = Wrappers.lambdaQuery(LabelPrintDO.class);
        queryWrapper.orderByDesc(LabelPrintDO::getCreateTime);
        queryWrapper.orderByDesc(LabelPrintDO::getBatchCode);
        queryWrapper.last(" limit 1");

        // 取最新的一条数据
        LabelPrintDO labelPrintDO = super.getOne(queryWrapper);
        if (labelPrintDO != null && labelPrintDO.getMaterialCode().length() > 0) {
            // 例如：厂内批次编码（2206272206270001），前六位是当前时间，中间六位是投料时间，最后四位是流水号
            // 批次编码规则比较:投料时间timeCode与厂内批次编码中间六位相比较，若一致，流水号自动+1；若不一致流水号从0001开始
            String preTimeCode = labelPrintDO.getBatchCode().substring(6, 12);
            if (timeCode.equals(preTimeCode)) {
                // 流水号后四位+1
                Integer batchCode = Integer.valueOf(labelPrintDO.getBatchCode().substring(labelPrintDO.getBatchCode().length() - 4, labelPrintDO.getBatchCode().length())) + 1;
                serialNumber = DateUtil.format(new Date(), "yyMMdd") + timeCode + String.format("%04d", batchCode);
            }
        }
        batchCodes.add(serialNumber);
        if (printNum > 1) {
            for (int i = 1; i <= printNum - 1; i++) {
                Integer newBatchCode = Integer.valueOf(serialNumber.substring(serialNumber.length() - 4, serialNumber.length())) + i;
                String newSerialNumber = DateUtil.format(new Date(), "yyMMdd") + timeCode + String.format("%04d", newBatchCode);
                batchCodes.add(newSerialNumber);
            }
        }
        return batchCodes;
    }

    @Override
    public List<LabelPrintEntity> list(LabelPrintQueryEntity labelPrintQueryEntity) {
        LambdaQueryWrapper<LabelPrintDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(labelPrintQueryEntity);
        return labelPrintConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public LabelPrintEntity getLatestInfo() {
        LambdaQueryWrapper<LabelPrintDO> queryWrapper = Wrappers.lambdaQuery(LabelPrintDO.class);
        queryWrapper.orderByDesc(LabelPrintDO::getCreateTime);
        queryWrapper.last(" limit 1");
        return labelPrintConverter.doToEntity(super.getOne(queryWrapper));
    }

}
