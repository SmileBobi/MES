package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.FilmApplicationDO;
import cn.com.pinai.center.bean.entity.FilmApplicationEntity;
import cn.com.pinai.center.bean.entity.FilmApplicationQueryEntity;
import cn.com.pinai.center.converter.FilmApplicationConverter;
import cn.com.pinai.center.mapper.FilmApplicationMapper;
import cn.com.pinai.center.repository.FilmApplicationRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.IdGenerator;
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
public class FilmApplicationRepositoryImpl extends ServiceImpl<FilmApplicationMapper, FilmApplicationDO> implements FilmApplicationRepository {

    @Resource
    private FilmApplicationConverter filmApplicationConverter;

    @Resource
    private FilmApplicationMapper filmApplicationMapper;

    @Resource
    private IdGenerator idGenerator;

    @Override
    public boolean add(FilmApplicationEntity filmApplicationEntity) {
        FilmApplicationDO filmApplicationDO = filmApplicationConverter.entityToDo(filmApplicationEntity);
        return super.save(filmApplicationDO);
    }

    @Override
    public boolean addBatch(List<FilmApplicationEntity> list) {
        List<FilmApplicationDO> dolist = filmApplicationConverter.entitiesToDos(list);
        return super.saveBatch(dolist);
    }

    @Override
    public PageResult<FilmApplicationEntity> pageQuery(FilmApplicationQueryEntity filmApplicationQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<FilmApplicationDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(filmApplicationQueryEntity);
        queryWrapper.orderByDesc(FilmApplicationDO::getCreateTime);
        Page<FilmApplicationDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<FilmApplicationDO> pageResult = super.page(page, queryWrapper);
        return filmApplicationConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<FilmApplicationDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(FilmApplicationDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean edit(FilmApplicationEntity filmApplicationEntity) {
        LambdaUpdateWrapper<FilmApplicationDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(FilmApplicationDO::getId, filmApplicationEntity.getId());
        updateWrapper.set(FilmApplicationDO::getUpdateTime, new Date());
        updateWrapper.set(FilmApplicationDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new FilmApplicationDO(), updateWrapper);
    }

    @Override
    public FilmApplicationEntity getOneByTurnoverLabel(String turnoverLabel) {
        LambdaQueryWrapper<FilmApplicationDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(FilmApplicationDO::getTurnoverLabel, turnoverLabel);
        return filmApplicationConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<FilmApplicationEntity> listByConditions(String orderId, String materialCode) {
        LambdaQueryWrapper<FilmApplicationDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(FilmApplicationDO::getOrderId, orderId);
        queryWrapper.eq(FilmApplicationDO::getMaterialCode, materialCode);
        queryWrapper.apply("(turnover_quantity - use_count > 0) and create_time >= DATE_SUB(NOW(), INTERVAL 48 HOUR)");
        queryWrapper.orderByAsc(FilmApplicationDO::getId);
        return filmApplicationConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean updateUseCount(FilmApplicationEntity filmApplicationEntity) {
        LambdaUpdateWrapper<FilmApplicationDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(FilmApplicationDO::getId, filmApplicationEntity.getId());
        updateWrapper.set(FilmApplicationDO::getUseCount, filmApplicationEntity.getTurnoverQuantity());
        updateWrapper.set(FilmApplicationDO::getUpdateTime, new Date());
        updateWrapper.set(FilmApplicationDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new FilmApplicationDO(), updateWrapper);
    }

    @Override
    public List<FilmApplicationEntity> listQuery(FilmApplicationQueryEntity filmApplicationQueryEntity) {
        LambdaQueryWrapper<FilmApplicationDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(filmApplicationQueryEntity);
        queryWrapper.orderByDesc(FilmApplicationDO::getCreateTime);
        return filmApplicationConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<FilmApplicationEntity> listByOrderId(String orderId) {
        LambdaQueryWrapper<FilmApplicationDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(FilmApplicationDO::getOrderId, orderId);
        return filmApplicationConverter.dosToEntities(super.list(queryWrapper));
    }
}
