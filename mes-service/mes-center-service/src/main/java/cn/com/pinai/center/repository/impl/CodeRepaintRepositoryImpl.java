package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.CodeRepaintDO;
import cn.com.pinai.center.bean.entity.CodeRepaintEntity;
import cn.com.pinai.center.bean.entity.CodeRepaintQueryEntity;
import cn.com.pinai.center.converter.CodeRepaintConverter;
import cn.com.pinai.center.mapper.CodeRepaintMapper;
import cn.com.pinai.center.repository.CodeRepaintRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mysql.cj.util.StringUtils;
import jodd.util.StringUtil;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 序列号重绘表 数据操作层
 * </p>
 *
 * @author pinai
 * @since 2022-09-14 14:42:55
 */
@Repository
public class CodeRepaintRepositoryImpl extends ServiceImpl<CodeRepaintMapper, CodeRepaintDO> implements
        CodeRepaintRepository {

    @Resource
    private CodeRepaintConverter codeRepaintConverter;

    @Resource
    private CodeRepaintMapper codeRepaintMapper;

    @Override
    public boolean add(CodeRepaintEntity codeRepaintEntity) {
        CodeRepaintDO codeRepaintDO = codeRepaintConverter.entityToDo
                (codeRepaintEntity);
        return super.save(codeRepaintDO);
    }

    @Override
    public boolean edit(CodeRepaintEntity codeRepaintEntity) {
        LambdaUpdateWrapper<CodeRepaintDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        return super.update(new CodeRepaintDO(), updateWrapper);
    }

    @Override
    public PageResult<CodeRepaintEntity> pageQuery(CodeRepaintQueryEntity codeRepaintQueryEntity,
PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<CodeRepaintDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(codeRepaintQueryEntity);
        queryWrapper.orderByDesc(CodeRepaintDO::getCreateTime);
        Page<CodeRepaintDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return codeRepaintConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<CodeRepaintEntity> list(CodeRepaintQueryEntity codeRepaintQueryEntity) {
        LambdaQueryWrapper<CodeRepaintDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(codeRepaintQueryEntity);
        return codeRepaintConverter.dosToEntities(super.list(queryWrapper));
    }


    @Override
    public List<CodeRepaintEntity> listAll(CodeRepaintQueryEntity codeRepaintQueryEntity) {
        if (isNotEmpty(codeRepaintQueryEntity.getOldProductionCode())) {
            codeRepaintQueryEntity.setOldProductionCode(codeRepaintQueryEntity.getOldProductionCode() + "%");
        }
        if (isNotEmpty(codeRepaintQueryEntity.getNewProductionCode())) {
            codeRepaintQueryEntity.setNewProductionCode(codeRepaintQueryEntity.getNewProductionCode() + "%");
        }
        if (isNotEmpty(codeRepaintQueryEntity.getCreateNickname())) {
            codeRepaintQueryEntity.setCreateNickname(codeRepaintQueryEntity.getCreateNickname() + "%");
        }
        if (isNotEmpty(codeRepaintQueryEntity.getKeepWorkProcedureName())) {
            codeRepaintQueryEntity.setKeepWorkProcedureName(codeRepaintQueryEntity.getKeepWorkProcedureName() + "%");
        }
        if (codeRepaintQueryEntity.getCreateTimeInterval() != null && codeRepaintQueryEntity.getCreateTimeInterval().size() > 0) {
            codeRepaintQueryEntity.setCreateTimeFrom(codeRepaintQueryEntity.getCreateTimeInterval().get(0));
            codeRepaintQueryEntity.setCreateTimeTo(codeRepaintQueryEntity.getCreateTimeInterval().get(1));
        }
        List<CodeRepaintEntity> list = codeRepaintMapper.queryAll(codeRepaintQueryEntity);
        for (CodeRepaintEntity entity:
                list) {
            if(entity.getIsRepaint() == 1){
                entity.setIsRepaintDesc("可重绘");
            }
        }
        return list;
    }

    @Override
    public boolean deleteById(Long id) {
        return codeRepaintMapper.deleteById(id) >= 0;
    }

//    @Override
//    public PageResult<CodeRepaintEntity> pageQuery(CodeRepaintQueryEntity codeRepaintQueryEntity,
//                                                   PageQueryEntity pageQueryEntity) {
//        Page<PageQueryEntity> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
//        if (isNotEmpty(codeRepaintQueryEntity.getOldProductionCode())) {
//            codeRepaintQueryEntity.setOldProductionCode(codeRepaintQueryEntity.getOldProductionCode() + "%");
//        }
//        if (isNotEmpty(codeRepaintQueryEntity.getNewProductionCode())) {
//            codeRepaintQueryEntity.setNewProductionCode(codeRepaintQueryEntity.getNewProductionCode() + "%");
//        }
//        if (isNotEmpty(codeRepaintQueryEntity.getCreateNickname())) {
//            codeRepaintQueryEntity.setCreateNickname(codeRepaintQueryEntity.getCreateNickname() + "%");
//        }
//        if (isNotEmpty(codeRepaintQueryEntity.getKeepWorkProcedureName())) {
//            codeRepaintQueryEntity.setKeepWorkProcedureName(codeRepaintQueryEntity.getKeepWorkProcedureName() + "%");
//        }
//        if (codeRepaintQueryEntity.getCreateTimeInterval() != null && codeRepaintQueryEntity.getCreateTimeInterval().size() > 0) {
//            codeRepaintQueryEntity.setCreateTimeFrom(codeRepaintQueryEntity.getCreateTimeInterval().get(0));
//            codeRepaintQueryEntity.setCreateTimeTo(codeRepaintQueryEntity.getCreateTimeInterval().get(1));
//        }
//        IPage<CodeRepaintEntity> iPage = codeRepaintMapper.query(page, codeRepaintQueryEntity);
//        PageResult pageResult = new PageResult(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize(), iPage.getTotal(), iPage.getRecords());
//        return pageResult;
//    }

    private boolean isEmpty(String s) {
        return (s == null || s == "" || s.trim().length() == 0);
    }

    private boolean isNotEmpty(String s) {
        return !isEmpty(s);
    }

    @Override
    public List<CodeRepaintEntity> getListByOldProductionCode(String oldProductionCode) {
        LambdaQueryWrapper<CodeRepaintDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.select(CodeRepaintDO::getId, CodeRepaintDO::getNewProductionCode, CodeRepaintDO::getOldProductionCode, CodeRepaintDO::getKeepWorkProcedureCode);
        queryWrapper.and(wrapper -> wrapper.eq(CodeRepaintDO::getNewProductionCode, oldProductionCode).or().eq(CodeRepaintDO::getOldProductionCode, oldProductionCode));
        queryWrapper.eq(CodeRepaintDO::getIsRepaint,0);
        return codeRepaintConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<CodeRepaintEntity> getListByNewProductionCode(String newProductionCode) {
        LambdaQueryWrapper<CodeRepaintDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(CodeRepaintDO::getNewProductionCode, newProductionCode);
        queryWrapper.select(CodeRepaintDO::getId, CodeRepaintDO::getNewProductionCode, CodeRepaintDO::getOldProductionCode, CodeRepaintDO::getKeepWorkProcedureCode);
        return codeRepaintConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean updateRepaintSignById(Long id) {
        LambdaUpdateWrapper<CodeRepaintDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(CodeRepaintDO::getId,id);
        // TODO:修改项
        updateWrapper.set(CodeRepaintDO::getIsRepaint,1);
        return super.update(new CodeRepaintDO(), updateWrapper);
    }
}