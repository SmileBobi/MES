package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.DefectiveProductRepairDO;
import cn.com.pinai.center.bean.entity.DefectiveProductRepairEntity;
import cn.com.pinai.center.bean.entity.DefectiveProductRepairQueryEntity;
import cn.com.pinai.center.converter.DefectiveProductRepairConverter;
import cn.com.pinai.center.mapper.DefectiveProductRepairMapper;
import cn.com.pinai.center.repository.DefectiveProductRepairRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * @author ljz
 */
@Repository
public class DefectiveProductRepairRepositoryImpl extends ServiceImpl<DefectiveProductRepairMapper, DefectiveProductRepairDO> implements DefectiveProductRepairRepository {

    @Resource
    private DefectiveProductRepairConverter converter;

    @Resource
    private DefectiveProductRepairMapper mapper;

    @Override
    public boolean add(DefectiveProductRepairEntity defectiveProductRepairEntity) {
        DefectiveProductRepairDO defectiveProductRepairDO = converter.entityToDo(defectiveProductRepairEntity);
        return super.save(defectiveProductRepairDO);
    }

    @Override
    public PageResult<DefectiveProductRepairEntity> pageQuery(DefectiveProductRepairQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<DefectiveProductRepairDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(queryEntity);
        queryWrapper.orderByDesc(DefectiveProductRepairDO::getCreateTime);
        Page<DefectiveProductRepairDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<DefectiveProductRepairDO> pageResult = super.page(page, queryWrapper);
        return converter.pageDoToPageEntity(pageResult);
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<DefectiveProductRepairDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(DefectiveProductRepairDO::getId, id);
        return super.remove(queryWrapper);
    }

}
