package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.api.req.PreProcessOrderRelationDelReq;
import cn.com.pinai.center.bean.api.resp.PreProcessOrderRelationOutput;
import cn.com.pinai.center.bean.dataobject.PreProcessOrderRelationDO;
import cn.com.pinai.center.bean.entity.PreProcessOrderRelationEntity;
import cn.com.pinai.center.bean.entity.PreProcessOrderRelationQueryEntity;
import cn.com.pinai.center.converter.PreProcessOrderRelationConverter;
import cn.com.pinai.center.mapper.PreProcessOrderRelationMapper;
import cn.com.pinai.center.repository.PreProcessOrderRelationRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
* <p>
    * cu标签 数据操作层
    * </p>
*
* @author pinai
* @since 2024-07-18 14:16:38
*/
@Repository
public class PreProcessOrderRelationRepositoryImpl extends ServiceImpl<PreProcessOrderRelationMapper, PreProcessOrderRelationDO> implements
PreProcessOrderRelationRepository {

    @Resource
    private PreProcessOrderRelationConverter preProcessOrderRelationConverter;

    @Resource
    private PreProcessOrderRelationMapper preProcessOrderRelationMapper;

    @Override
    public boolean add(PreProcessOrderRelationEntity preProcessOrderRelationEntity) {
        PreProcessOrderRelationDO preProcessOrderRelationDO = preProcessOrderRelationConverter.entityToDo
(preProcessOrderRelationEntity);
        return super.save(preProcessOrderRelationDO);
    }


    @Override
    public PageResult<PreProcessOrderRelationEntity> pageQuery(PreProcessOrderRelationQueryEntity preProcessOrderRelationQueryEntity,
PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<PreProcessOrderRelationDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(preProcessOrderRelationQueryEntity);
        queryWrapper.orderByDesc(PreProcessOrderRelationDO::getCreateTime);
        Page<PreProcessOrderRelationDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return preProcessOrderRelationConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<PreProcessOrderRelationEntity> list(PreProcessOrderRelationQueryEntity preProcessOrderRelationQueryEntity) {
        LambdaQueryWrapper<PreProcessOrderRelationDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(preProcessOrderRelationQueryEntity);
        return preProcessOrderRelationConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<PreProcessOrderRelationOutput> listByOrderIds(List<String> orderIds) {
        return preProcessOrderRelationMapper.listByOrderIds(orderIds);
    }

    @Override
    public void delete(PreProcessOrderRelationDelReq preProcessOrderRelationDelReq) {
        this.removeByIds(preProcessOrderRelationDelReq.getIds());
    }
}