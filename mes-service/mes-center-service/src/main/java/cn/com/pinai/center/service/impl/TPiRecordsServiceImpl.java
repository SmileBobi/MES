package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.StatusBatchReq;
import cn.com.pinai.center.bean.dataobject.TPiRecords;
import cn.com.pinai.center.bean.entity.PiRecordsEntity;
import cn.com.pinai.center.bean.entity.PiRecordsQueryEntity;
import cn.com.pinai.center.bean.entity.StatusBatchHandleEntity;
import cn.com.pinai.center.bean.entity.StatusHandleEntity;
import cn.com.pinai.center.constant.FilmApplicationResponseCode;
import cn.com.pinai.center.converter.PiRecordsConverter;
import cn.com.pinai.center.mapper.TPiRecordsMapper;
import cn.com.pinai.center.service.ITPiRecordsService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.HandleResultType;
import cn.com.pinai.core.constant.YesOrNotEnum;
import cn.com.pinai.core.exception.BusinessException;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.batch.BatchTypeAnnotation;
import cn.com.pinai.service.batch.BatchTypeEnum;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import io.netty.util.internal.StringUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 冲PI记录Service业务层处理
 *
 * @author pinai
 * @date 2024-07-10
 */
@Service
@BatchTypeAnnotation(BatchTypeEnum.STATUS)
public class TPiRecordsServiceImpl extends ServiceImpl<TPiRecordsMapper, TPiRecords> implements ITPiRecordsService {

    @Resource
    private TPiRecordsMapper tPiRecordsMapper;
    @Resource
    private UserFeign userFeign;
    @Resource
    private PiRecordsConverter piRecordsConverter;

    /**
     * 查询冲PI记录列表
     *
     * @param tPiRecords 冲PI记录
     * @return 冲PI记录
     */
    @Override
    public List<TPiRecords> selectTPiRecordsList(TPiRecords tPiRecords) {
        return tPiRecordsMapper.selectTPiRecordsList(tPiRecords);
    }

    @Override
    public PageResult<PiRecordsEntity> pageQuery(PiRecordsQueryEntity piRecordsQueryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(piRecordsQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), piRecordsQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                piRecordsQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<PiRecordsEntity> pageResult = this.pageQueryAll(piRecordsQueryEntity, pageQuery);
        for (PiRecordsEntity entity : pageResult.getData()) {
            String crossOrder = YesOrNotEnum.getDescByStatus(entity.getCrossOrder());
            entity.setCrossOrderDesc(crossOrder);
            if (!StringUtil.isNullOrEmpty(entity.getPiType())) {
                entity.setPiTypeDesc("A".equals(entity.getPiType()) ? "正膜" : "反膜");
            }
            /*if (!StringUtil.isNullOrEmpty(entity.getTurnoverLabel())) {
                entity.setBatchNumber(entity.getTurnoverLabel().split("/" )[4]);
                String dateString = entity.getBatchNumber();
                SimpleDateFormat originalFormat = new SimpleDateFormat("yyyyMMdd" );
                SimpleDateFormat targetFormat = new SimpleDateFormat("yyyy-MM-dd" );
                try {
                    Date date = originalFormat.parse(dateString);
                    String formattedDate = targetFormat.format(date);
                    entity.setDatestr(formattedDate);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }*/
            if (!StringUtil.isNullOrEmpty(entity.getTurnoverLabel())) {
                entity.setBatchNumber(entity.getTurnoverLabel().split("/")[4]);
            }
            SimpleDateFormat targetFormat = new SimpleDateFormat("yyyy-MM-dd");
            entity.setDatestr(targetFormat.format(entity.getCreateTime()));
        }
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    public PageResult<PiRecordsEntity> pageQueryAll(PiRecordsQueryEntity piRecordsQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<TPiRecords> queryWrapper = MybatisQueryHelper.buildQueryWrapper(piRecordsQueryEntity);
        queryWrapper.orderByDesc(TPiRecords::getCreateTime);
        Page<TPiRecords> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<TPiRecords> pageResult = super.page(page, queryWrapper);
        return piRecordsConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public List<PiRecordsEntity> listQuery(PiRecordsQueryEntity piRecordsQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(piRecordsQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), piRecordsQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                piRecordsQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        List<PiRecordsEntity> pageResult = this.queryList(piRecordsQueryEntity);
        for (PiRecordsEntity entity : pageResult) {
            String crossOrder = YesOrNotEnum.getDescByStatus(entity.getCrossOrder());
            entity.setCrossOrderDesc(crossOrder);
            if (!StringUtil.isNullOrEmpty(entity.getPiType())) {
                entity.setPiTypeDesc("A".equals(entity.getPiType()) ? "正膜" : "反膜");
            }
        }
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    private List<PiRecordsEntity> queryList(PiRecordsQueryEntity piRecordsQueryEntity) {
        LambdaQueryWrapper<TPiRecords> queryWrapper = MybatisQueryHelper.buildQueryWrapper(piRecordsQueryEntity);
        queryWrapper.orderByDesc(TPiRecords::getCreateTime);
        return piRecordsConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public StatusBatchHandleEntity batchHandleStatus(StatusBatchReq batchReq) {
        List<String> identifyingList = batchReq.getIdentifyingList();
        StatusBatchHandleEntity batchHandleEntity = new StatusBatchHandleEntity(identifyingList.size());
        for (String id : identifyingList) {
            StatusHandleEntity entity = new StatusHandleEntity(id);
            try {
                TPiRecords records = super.getById(id);
                Assert.notNull(records, FilmApplicationResponseCode.CU_RECORDS_EXISTED, id);
                if (YesOrNotEnum.YES.getStatus().equals(batchReq.getStatus())) {
                    Assert.isFalse(records.getCrossOrder().equals(YesOrNotEnum.YES.getStatus()), FilmApplicationResponseCode.RECORDS_YES, id);
                } else {
                    Assert.isFalse(records.getCrossOrder().equals(YesOrNotEnum.NOT.getStatus()), FilmApplicationResponseCode.RECORDS_NO, id);
                }
                // 更新跨订单状态
                super.update(new LambdaUpdateWrapper<TPiRecords>().in(TPiRecords::getId, id).set(TPiRecords::getCrossOrder, batchReq.getStatus()));
                Integer successCount = batchHandleEntity.getSuccessCount();
                batchHandleEntity.setSuccessCount(++successCount);
                entity.setResult(HandleResultType.SUCCESS);
                if (YesOrNotEnum.YES.getStatus().equals(batchReq.getStatus())) {
                    entity.setMessage(String.format(FilmApplicationResponseCode.RECORDS_CROSS_ORDER_YES.getMessage(), id));
                } else {
                    entity.setMessage(String.format(FilmApplicationResponseCode.RECORDS_CROSS_ORDER_NO.getMessage(), id));
                }
            } catch (BusinessException exception) {
                Integer failCount = batchHandleEntity.getFailCount();
                batchHandleEntity.setFailCount(++failCount);
                entity.setMessage(exception.getMessage());
            } finally {
                batchHandleEntity.getResultInfo().add(entity);
            }
        }
        return batchHandleEntity;
    }

    @Override
    public PiRecordsEntity getOneByTurnoverLabel(String turnoverLabel) {
        LambdaQueryWrapper<TPiRecords> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TPiRecords::getTurnoverLabel, turnoverLabel);
        return piRecordsConverter.doToEntity(super.getOne(queryWrapper));
    }
}
