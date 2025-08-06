package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.entity.ModelsAttendanceEntity;
import cn.com.pinai.center.bean.entity.ModelsAttendanceQueryEntity;
import cn.com.pinai.center.repository.ModelsAttendanceRepository;
import cn.com.pinai.center.bean.dataobject.ModelsAttendanceDO;
import cn.com.pinai.center.mapper.ModelsAttendanceMapper;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.ReviewStatusEnum;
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
import java.time.LocalDate;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

import cn.com.pinai.center.converter.ModelsAttendanceConverter;

/**
 * <p>
 * 机种每日出勤表 数据操作层
 * </p>
 *
 * @author linpl
 * @since 2022-03-08 13:57:52
 */
@Repository
public class ModelsAttendanceRepositoryImpl extends ServiceImpl<ModelsAttendanceMapper, ModelsAttendanceDO> implements ModelsAttendanceRepository {

    @Resource
    private ModelsAttendanceConverter modelsAttendanceConverter;
    @Resource
    private UserFeign userFeign;

    @Override
    public boolean add(ModelsAttendanceEntity modelsAttendanceEntity) {
        ModelsAttendanceDO modelsAttendanceDO = modelsAttendanceConverter.entityToDo(modelsAttendanceEntity);
        modelsAttendanceDO.setStatus(ReviewStatusEnum.FAIL.getStatus());
        return super.save(modelsAttendanceDO);
    }

    @Override
    public boolean edit(ModelsAttendanceEntity modelsAttendanceEntity) {
        LambdaUpdateWrapper<ModelsAttendanceDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        return super.update(new ModelsAttendanceDO(), updateWrapper);
    }

    @Override
    public PageResult<ModelsAttendanceEntity> pageQuery(ModelsAttendanceQueryEntity modelsAttendanceQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ModelsAttendanceDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(modelsAttendanceQueryEntity);
        // 如果查询条件有用户名
        if (StrUtil.isNotBlank(modelsAttendanceQueryEntity.getCreateUserNickname())) {
            List<UserOutInfo> userList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), modelsAttendanceQueryEntity.getCreateUserNickname());
            if (CollectionUtil.isEmpty(userList)) {
                return new PageResult<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize(), 0, Collections.emptyList());
            }
            queryWrapper.in(ModelsAttendanceDO::getCreateUser, userList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
        }
        queryWrapper.orderByDesc(ModelsAttendanceDO::getId);
        Page<ModelsAttendanceDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return modelsAttendanceConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<ModelsAttendanceEntity> list(ModelsAttendanceQueryEntity modelsAttendanceQueryEntity) {
        LambdaQueryWrapper<ModelsAttendanceDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(modelsAttendanceQueryEntity);
        return modelsAttendanceConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public ModelsAttendanceEntity getOne(LocalDate attendanceTime, String machineTypeId, String shift) {
        LambdaQueryWrapper<ModelsAttendanceDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ModelsAttendanceDO::getAttendanceDate, attendanceTime);
        queryWrapper.eq(ModelsAttendanceDO::getMachineTypeId, machineTypeId);
        queryWrapper.eq(ModelsAttendanceDO::getShift, shift);
        return modelsAttendanceConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public ModelsAttendanceEntity getOne(String attendanceId) {
        LambdaQueryWrapper<ModelsAttendanceDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ModelsAttendanceDO::getAttendanceId, attendanceId);
        return modelsAttendanceConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean delete(String attendanceId) {
        LambdaQueryWrapper<ModelsAttendanceDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ModelsAttendanceDO::getAttendanceId, attendanceId);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean audit(String attendanceId) {
        LambdaUpdateWrapper<ModelsAttendanceDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ModelsAttendanceDO::getAttendanceId, attendanceId);
        updateWrapper.eq(ModelsAttendanceDO::getStatus, ReviewStatusEnum.FAIL.getStatus());
        updateWrapper.set(ModelsAttendanceDO::getStatus, ReviewStatusEnum.SUCCEED.getStatus());
        return super.update(new ModelsAttendanceDO(), updateWrapper);
    }

    @Override
    public boolean cancelAudit(String attendanceId) {
        LambdaUpdateWrapper<ModelsAttendanceDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ModelsAttendanceDO::getAttendanceId, attendanceId);
        updateWrapper.eq(ModelsAttendanceDO::getStatus, ReviewStatusEnum.SUCCEED.getStatus());
        updateWrapper.set(ModelsAttendanceDO::getStatus, ReviewStatusEnum.FAIL.getStatus());
        return super.update(new ModelsAttendanceDO(), updateWrapper);
    }

    @Override
    public ModelsAttendanceEntity detail(ModelsAttendanceQueryEntity modelsAttendanceQueryEntity) {
        LambdaQueryWrapper<ModelsAttendanceDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(modelsAttendanceQueryEntity);
        return modelsAttendanceConverter.doToEntity(super.getOne(queryWrapper));
    }
}