package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.StatusBatchReq;
import cn.com.pinai.center.bean.dataobject.TCuRecords;
import cn.com.pinai.center.bean.entity.CuRecordsEntity;
import cn.com.pinai.center.bean.entity.CuRecordsQueryEntity;
import cn.com.pinai.center.bean.entity.StatusBatchHandleEntity;
import cn.com.pinai.center.bean.entity.StatusHandleEntity;
import cn.com.pinai.center.constant.FilmApplicationResponseCode;
import cn.com.pinai.center.converter.CuRecordsConverter;
import cn.com.pinai.center.mapper.TCuRecordsMapper;
import cn.com.pinai.center.service.ITCuRecordsService;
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
 * 冲Cu记录Service业务层处理
 *
 * @author zhxk
 * @date 2024-07-03
 */
@Service
@BatchTypeAnnotation(BatchTypeEnum.STATUS)
public class TCuRecordsServiceImpl extends ServiceImpl<TCuRecordsMapper, TCuRecords> implements ITCuRecordsService {
    @Resource
    private TCuRecordsMapper tCuRecordsMapper;
    @Resource
    private UserFeign userFeign;
    @Resource
    private CuRecordsConverter cuRecordsConverter;

    /**
     * 查询冲Cu记录列表
     *
     * @param tCuRecords 冲Cu记录
     * @return 冲Cu记录
     */
    @Override
    public List<TCuRecords> selectTCuRecordsList(TCuRecords tCuRecords) {
        return tCuRecordsMapper.selectTCuRecordsList(tCuRecords);
    }

    @Override
    public PageResult<CuRecordsEntity> pageQuery(CuRecordsQueryEntity cuRecordsQueryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(cuRecordsQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), cuRecordsQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                cuRecordsQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<CuRecordsEntity> pageResult = this.pageQueryAll(cuRecordsQueryEntity, pageQuery);
        for (CuRecordsEntity entity : pageResult.getData()) {
            String crossOrder = YesOrNotEnum.getDescByStatus(entity.getCrossOrder());
            entity.setCrossOrderDesc(crossOrder);
            /*if (!StringUtil.isNullOrEmpty(entity.getTurnoverLabel())) {
                entity.setBatchNumber(entity.getTurnoverLabel().split("/" )[3]);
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
                entity.setBatchNumber(entity.getTurnoverLabel().split("/")[3]);
            }
            SimpleDateFormat targetFormat = new SimpleDateFormat("yyyy-MM-dd" );
            entity.setDatestr(targetFormat.format(entity.getCreateTime()));
        }
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    public PageResult<CuRecordsEntity> pageQueryAll(CuRecordsQueryEntity cuRecordsQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<TCuRecords> queryWrapper = MybatisQueryHelper.buildQueryWrapper(cuRecordsQueryEntity);
        queryWrapper.orderByDesc(TCuRecords::getCreateTime);
        Page<TCuRecords> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<TCuRecords> pageResult = super.page(page, queryWrapper);
        return cuRecordsConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public List<CuRecordsEntity> listQuery(CuRecordsQueryEntity cuRecordsQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(cuRecordsQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), cuRecordsQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                cuRecordsQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        List<CuRecordsEntity> pageResult = this.queryList(cuRecordsQueryEntity);
        for (CuRecordsEntity cuRecordsEntity : pageResult) {
            String crossOrder = YesOrNotEnum.getDescByStatus(cuRecordsEntity.getCrossOrder());
            cuRecordsEntity.setCrossOrderDesc(crossOrder);
        }
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    private List<CuRecordsEntity> queryList(CuRecordsQueryEntity cuRecordsQueryEntity) {
        LambdaQueryWrapper<TCuRecords> queryWrapper = MybatisQueryHelper.buildQueryWrapper(cuRecordsQueryEntity);
        queryWrapper.orderByDesc(TCuRecords::getCreateTime);
        return cuRecordsConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public StatusBatchHandleEntity batchHandleStatus(StatusBatchReq batchReq) {
        List<String> identifyingList = batchReq.getIdentifyingList();
        StatusBatchHandleEntity batchHandleEntity = new StatusBatchHandleEntity(identifyingList.size());
        for (String id : identifyingList) {
            StatusHandleEntity entity = new StatusHandleEntity(id);
            try {
                TCuRecords records = super.getById(id);
                Assert.notNull(records, FilmApplicationResponseCode.PI_RECORDS_EXISTED, id);
                if (YesOrNotEnum.YES.getStatus().equals(batchReq.getStatus())) {
                    Assert.isFalse(records.getCrossOrder().equals(YesOrNotEnum.YES.getStatus()), FilmApplicationResponseCode.RECORDS_YES, id);
                } else {
                    Assert.isFalse(records.getCrossOrder().equals(YesOrNotEnum.NOT.getStatus()), FilmApplicationResponseCode.RECORDS_NO, id);
                }
                // 更新跨订单状态
                super.update(new LambdaUpdateWrapper<TCuRecords>().in(TCuRecords::getId, id).set(TCuRecords::getCrossOrder, batchReq.getStatus()));
                Integer successCount = batchHandleEntity.getSuccessCount();
                batchHandleEntity.setSuccessCount(++successCount);
                entity.setResult(HandleResultType.SUCCESS);
                if (YesOrNotEnum.YES.getStatus().equals(batchReq.getStatus())) {
                    entity.setMessage(String.format(FilmApplicationResponseCode.RECORDS_CROSS_ORDER_YES.getMessage(), id));
                }
                else {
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
    public CuRecordsEntity getOneByTurnoverLabel(String turnoverLabel) {
        LambdaQueryWrapper<TCuRecords> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TCuRecords::getTurnoverLabel, turnoverLabel);
        return cuRecordsConverter.doToEntity(super.getOne(queryWrapper));
    }
}
