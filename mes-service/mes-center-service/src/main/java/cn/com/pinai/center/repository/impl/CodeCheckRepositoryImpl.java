package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.CodeCheckDO;
import cn.com.pinai.center.bean.dataobject.CustomDO;
import cn.com.pinai.center.bean.entity.CodeCheckEntity;
import cn.com.pinai.center.bean.entity.CodeCheckQueryEntity;
import cn.com.pinai.center.converter.CodeCheckConverter;
import cn.com.pinai.center.mapper.CodeCheckMapper;
import cn.com.pinai.center.repository.CodeCheckRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
* <p>
    * 喷码校验表 数据操作层
    * </p>
*
* @author pinai
* @since 2025-04-19 08:26:19
*/
@Repository
public class CodeCheckRepositoryImpl extends ServiceImpl<CodeCheckMapper, CodeCheckDO> implements
CodeCheckRepository {

    @Resource
    private CodeCheckConverter codeCheckConverter;

    @Override
    public boolean add(CodeCheckEntity codeCheckEntity) {
        CodeCheckDO codeCheckDO = codeCheckConverter.entityToDo
(codeCheckEntity);
        return super.save(codeCheckDO);
    }

    @Override
    public boolean edit(CodeCheckEntity codeCheckEntity) {
        LambdaUpdateWrapper<CodeCheckDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        updateWrapper.eq(CodeCheckDO::getId, codeCheckEntity.getId());
        updateWrapper.set(CodeCheckDO::getCheckContent, codeCheckEntity.getCheckContent());
        return super.update(new CodeCheckDO(), updateWrapper);
    }

    @Override
    public PageResult<CodeCheckEntity> pageQuery(CodeCheckQueryEntity codeCheckQueryEntity,
PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<CodeCheckDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(codeCheckQueryEntity);
        Page<CodeCheckDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return codeCheckConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<CodeCheckEntity> list(CodeCheckQueryEntity codeCheckQueryEntity) {
        LambdaQueryWrapper<CodeCheckDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(codeCheckQueryEntity);
        return codeCheckConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public CodeCheckEntity getByMaterialCode(String materialCode) {
        LambdaQueryWrapper<CodeCheckDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(CodeCheckDO::getMaterialCode, materialCode);
        return codeCheckConverter.doToEntity(super.getOne(queryWrapper));
    }
}