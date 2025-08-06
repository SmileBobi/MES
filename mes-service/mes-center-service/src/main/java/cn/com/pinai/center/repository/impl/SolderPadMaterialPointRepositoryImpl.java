package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.SolderPadMaterialPointDO;
import cn.com.pinai.center.bean.entity.SolderPadMaterialPointEntity;
import cn.com.pinai.center.bean.entity.SolderPadMaterialPointQueryEntity;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.converter.SolderPadMaterialPointConverter;
import cn.com.pinai.center.mapper.SolderPadMaterialPointMapper;
import cn.com.pinai.center.repository.SolderPadMaterialPointRepository;
import cn.com.pinai.center.utils.DateUtil;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

@Repository
public class SolderPadMaterialPointRepositoryImpl extends ServiceImpl<SolderPadMaterialPointMapper, SolderPadMaterialPointDO> implements SolderPadMaterialPointRepository {
    @Resource
    private SolderPadMaterialPointConverter solderPadMaterialPointConverter;
    @Resource
    private SolderPadMaterialPointMapper solderPadMaterialPointMapper;

    @Override
    public boolean add(SolderPadMaterialPointEntity solderPadMaterialPointEntity) {
        SolderPadMaterialPointDO solderPadMaterialPointDO = solderPadMaterialPointConverter.entityToDo(solderPadMaterialPointEntity);
        return super.save(solderPadMaterialPointDO);
    }

    @Override
    public PageResult<SolderPadMaterialPointEntity> pageQuery(SolderPadMaterialPointQueryEntity solderPadMaterialPointqueryentity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<SolderPadMaterialPointDO> wrapper = MybatisQueryHelper.buildQueryWrapper(solderPadMaterialPointqueryentity);
        wrapper.orderByDesc(SolderPadMaterialPointDO::getCreateTime);
        Page<SolderPadMaterialPointDO> page = new Page(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return solderPadMaterialPointConverter.pageDoToPageEntity(super.page(page, wrapper));
    }

    /**
     * 根据序列号查询记录条数
     *
     * @param materialProductionCode
     * @return
     */
    @Override
    public Long countByMaterialProductionCodeAndOperationType(String materialProductionCode, String operationType) {
        LambdaQueryWrapper<SolderPadMaterialPointDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(SolderPadMaterialPointDO::getMaterialProductionCode, materialProductionCode);
        wrapper.eq(SolderPadMaterialPointDO::getOperationType, operationType);
        return super.count(wrapper);
    }

    /**
     * 根据序列号和操作类型按照创建时间倒叙查询
     *
     * @param materialProductionCode
     * @return
     */
    @Override
    public List<SolderPadMaterialPointEntity> listByMaterialProductionCodeAndOperationType(String materialProductionCode, String operationType) {
        LambdaQueryWrapper<SolderPadMaterialPointDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(SolderPadMaterialPointDO::getMaterialProductionCode, materialProductionCode);
        wrapper.eq(SolderPadMaterialPointDO::getOperationType, operationType);
        wrapper.orderByDesc(SolderPadMaterialPointDO::getCreateTime);
        return solderPadMaterialPointConverter.dosToEntities(super.list(wrapper));
    }

    /**
     * 根据序列号查询OK记录
     *
     * @param materialProductionCode
     * @return
     */
    @Override
    public List<SolderPadMaterialPointEntity> listOk(String materialProductionCode, String operationType) {
        LambdaQueryWrapper<SolderPadMaterialPointDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(SolderPadMaterialPointDO::getMaterialProductionCode, materialProductionCode);
        wrapper.eq(SolderPadMaterialPointDO::getOperationType, operationType);
        wrapper.eq(SolderPadMaterialPointDO::getResult, OkNgEnum.OK.getCode());
        return solderPadMaterialPointConverter.dosToEntities(super.list(wrapper));
    }

    @Override
    public List<SolderPadMaterialPointEntity> listPointByMaterialProductionCode(String materialProductionCode, String operationType) {
        LambdaQueryWrapper<SolderPadMaterialPointDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(SolderPadMaterialPointDO::getMaterialProductionCode, materialProductionCode);
        wrapper.eq(SolderPadMaterialPointDO::getOperationType, operationType);
        return solderPadMaterialPointConverter.dosToEntities(super.list(wrapper));
    }

    @Override
    public SolderPadMaterialPointEntity getOneByConditions(String materialProductionCode, String point, String operationType) {
        LambdaQueryWrapper<SolderPadMaterialPointDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(SolderPadMaterialPointDO::getMaterialProductionCode, materialProductionCode);
        wrapper.eq(SolderPadMaterialPointDO::getPointId, point);
        wrapper.eq(SolderPadMaterialPointDO::getOperationType, operationType);
        return solderPadMaterialPointConverter.doToEntity(super.getOne(wrapper));
    }

    @Override
    public List<SolderPadMaterialPointDO> getRandomCode() {
        SolderPadMaterialPointDO point = super.getById(DateUtil.getRandomOddNumber());
        if(point != null){
           return super.list(new LambdaQueryWrapper<SolderPadMaterialPointDO>().eq(SolderPadMaterialPointDO::getMaterialProductionCode,point.getMaterialProductionCode()));
        }else {
            return null;
        }
    }

    @Override
    public void addBatch(List<SolderPadMaterialPointDO> pointDo) {
        super.saveBatch(pointDo);
    }
}
