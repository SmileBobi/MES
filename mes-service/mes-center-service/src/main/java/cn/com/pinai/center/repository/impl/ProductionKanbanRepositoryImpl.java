package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.ModelsAttendanceDO;
import cn.com.pinai.center.bean.entity.ProductionKanbanEntity;
import cn.com.pinai.center.bean.entity.ProductionKanbanQueryEntity;
import cn.com.pinai.center.repository.ProductionKanbanRepository;
import cn.com.pinai.center.bean.dataobject.ProductionKanbanDO;
import cn.com.pinai.center.mapper.ProductionKanbanMapper;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;
import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import cn.com.pinai.center.converter.ProductionKanbanConverter;

/**
* <p>
    * 生产看板配置表 数据操作层
    * </p>
*
* @author linpl
* @since 2022-03-15 14:35:24
*/
@Repository
public class ProductionKanbanRepositoryImpl  extends ServiceImpl<ProductionKanbanMapper, ProductionKanbanDO> implements
ProductionKanbanRepository {

    @Resource
    private ProductionKanbanConverter productionKanbanConverter;
    @Resource
    private UserFeign userFeign;

    @Override
    public boolean add(ProductionKanbanEntity productionKanbanEntity) {
        ProductionKanbanDO productionKanbanDO = productionKanbanConverter.entityToDo
(productionKanbanEntity);
        return super.save(productionKanbanDO);
    }

    @Override
    public boolean edit(ProductionKanbanEntity productionKanbanEntity) {
        LambdaUpdateWrapper<ProductionKanbanDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ProductionKanbanDO::getKanbanId, productionKanbanEntity.getKanbanId());
        ProductionKanbanDO productionKanbanDO = productionKanbanConverter.entityToDo(productionKanbanEntity);
        return super.update(productionKanbanDO, updateWrapper);
    }

    @Override
    public ProductionKanbanEntity detail(String kanbanId) {
        LambdaQueryWrapper<ProductionKanbanDO> queryWrapper = Wrappers.lambdaQuery(ProductionKanbanDO.class);
        queryWrapper.eq(ProductionKanbanDO::getKanbanId, kanbanId);
        return productionKanbanConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public PageResult<ProductionKanbanEntity> pageQuery(ProductionKanbanQueryEntity productionKanbanQueryEntity,
PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ProductionKanbanDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(productionKanbanQueryEntity);
        queryWrapper.orderByDesc(ProductionKanbanDO::getId);
        if (StrUtil.isNotBlank(productionKanbanQueryEntity.getCreateUserNickname())) {
            Response<List<UserOutInfo>> response = userFeign.getUserListByNickname(productionKanbanQueryEntity.getCreateUserNickname());
            List<UserOutInfo> userList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), productionKanbanQueryEntity.getCreateUserNickname());
            if (CollectionUtil.isEmpty(userList)) {
                return new PageResult<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize(), 0, Collections.emptyList());
            }
            queryWrapper.in(ProductionKanbanDO::getCreateUser, userList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
        }
        Page<ProductionKanbanDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return productionKanbanConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<ProductionKanbanEntity> list(ProductionKanbanQueryEntity productionKanbanQueryEntity) {
        LambdaQueryWrapper<ProductionKanbanDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(productionKanbanQueryEntity);
        return productionKanbanConverter.dosToEntities(super.list(queryWrapper));
    }
}