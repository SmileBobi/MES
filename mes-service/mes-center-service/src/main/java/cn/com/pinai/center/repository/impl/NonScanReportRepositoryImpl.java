package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.api.req.NonScanReportReq;
import cn.com.pinai.center.bean.api.resp.NonScanReportOutput;
import cn.com.pinai.center.bean.api.resp.NonScanReportRes;
import cn.com.pinai.center.bean.dataobject.NonScanReportDo;
import cn.com.pinai.center.bean.entity.NonScanReportEntity;
import cn.com.pinai.center.bean.entity.NonScanReportQueryEntity;
import cn.com.pinai.center.converter.NonScanReportConverter;
import cn.com.pinai.center.mapper.NonScanReportMapper;
import cn.com.pinai.center.repository.NonScanReportRepository;
import cn.com.pinai.core.bean.resp.PageResult;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2023/1/28 14:37
 */
@Repository
@Slf4j
public class NonScanReportRepositoryImpl extends ServiceImpl<NonScanReportMapper, NonScanReportDo> implements NonScanReportRepository {

    @Resource
    private NonScanReportMapper mapper;

    @Resource
    private NonScanReportConverter converter;

    @Override
    public void add(NonScanReportEntity entity) {
        super.save(converter.entityToDo(entity));
    }

    @Override
    public List<NonScanReportEntity> queryByWorkProcedureId(String orderId,String workProcedureId){
        LambdaQueryWrapper<NonScanReportDo> queryWrapper = Wrappers.lambdaQuery(NonScanReportDo.class);
        queryWrapper.eq(NonScanReportDo::getOrderId,orderId);
        queryWrapper.eq(NonScanReportDo::getWorkProcedureId,workProcedureId);
        return converter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public PageResult<NonScanReportRes> query(NonScanReportQueryEntity nonScanReportQueryEntity){
        Page<NonScanReportDo> page = new Page<>(nonScanReportQueryEntity.getPageIndex(),nonScanReportQueryEntity.getPageSize());
        if(isNotEmpty(nonScanReportQueryEntity.getOrderId())){
            nonScanReportQueryEntity.setOrderId("%"+nonScanReportQueryEntity.getOrderId()+"%");
        }
        if(isNotEmpty(nonScanReportQueryEntity.getMaterialProductionCode())){
            nonScanReportQueryEntity.setMaterialProductionCode("%"+nonScanReportQueryEntity.getMaterialProductionCode()+"%");
        }
        if(isNotEmpty(nonScanReportQueryEntity.getWorkProcedureName())){
            nonScanReportQueryEntity.setWorkProcedureName("%"+nonScanReportQueryEntity.getWorkProcedureName()+"%");
        }
        if(isNotEmpty(nonScanReportQueryEntity.getReportUser())){
            nonScanReportQueryEntity.setReportUser("%"+nonScanReportQueryEntity.getReportUser()+"%");
        }
        if(nonScanReportQueryEntity.getReportTimeInterval()!=null&&nonScanReportQueryEntity.getReportTimeInterval().size()>0){
            nonScanReportQueryEntity.setReportStartTime(nonScanReportQueryEntity.getReportTimeInterval().get(0));
            nonScanReportQueryEntity.setReportEndTime(nonScanReportQueryEntity.getReportTimeInterval().get(1));
        }
        IPage<NonScanReportRes> iPage = mapper.query(page,nonScanReportQueryEntity);
//        PageResult pageResult = new PageResult(nonScanReportQueryEntity.getPageIndex(),nonScanReportQueryEntity.getPageSize(),iPage.getTotal(),iPage.getRecords());
        PageResult pageResult = new PageResult(iPage.getCurrent(),nonScanReportQueryEntity.getPageSize(),iPage.getTotal(),iPage.getRecords());
        return pageResult;
    }

    @Override
    public List<NonScanReportOutput> queryForExport(NonScanReportReq nonScanReportReq){
        if(isNotEmpty(nonScanReportReq.getOrderId())){
            nonScanReportReq.setOrderId("%"+nonScanReportReq.getOrderId()+"%");
        }
        if(isNotEmpty(nonScanReportReq.getMaterialProductionCode())){
            nonScanReportReq.setMaterialProductionCode("%"+nonScanReportReq.getMaterialProductionCode()+"%");
        }
        if(isNotEmpty(nonScanReportReq.getWorkProcedureName())){
            nonScanReportReq.setWorkProcedureName("%"+nonScanReportReq.getWorkProcedureName()+"%");
        }
        if(isNotEmpty(nonScanReportReq.getReportUser())){
            nonScanReportReq.setReportUser("%"+nonScanReportReq.getReportUser()+"%");
        }
        if(nonScanReportReq.getReportTimeInterval()!=null&&nonScanReportReq.getReportTimeInterval().size()>0){
            nonScanReportReq.setReportStartTime(nonScanReportReq.getReportTimeInterval().get(0));
            nonScanReportReq.setReportEndTime(nonScanReportReq.getReportTimeInterval().get(1));
        }
        List<NonScanReportOutput> list = mapper.queryAll(nonScanReportReq);
        return list;
    }

    private boolean isEmpty(String s){
        return (s==null||s==""||s.trim().length()==0);
    }

    private boolean isNotEmpty(String s){
        return !isEmpty(s);
    }

}
