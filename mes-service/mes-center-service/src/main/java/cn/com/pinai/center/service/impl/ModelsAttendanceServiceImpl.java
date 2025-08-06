package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.MachineTypeEntity;
import cn.com.pinai.center.constant.DailyStatisticsResponseCode;
import cn.com.pinai.center.constant.MachineTypeResponseCode;
import cn.com.pinai.center.repository.MachineTypeRepository;
import cn.com.pinai.center.service.MachineTypeServiceI;
import cn.com.pinai.center.service.ModelsAttendanceService;
import cn.com.pinai.center.bean.entity.ModelsAttendanceEntity;
import cn.com.pinai.center.bean.entity.ModelsAttendanceQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.service.relation.RelationManager;
import org.springframework.stereotype.Service;
import cn.com.pinai.center.repository.ModelsAttendanceRepository;

import javax.annotation.Resource;

/**
 * <p>
 * 机种每日出勤表 服务实现类
 * </p>
 *
 * @author linpl
 * @since 2022-03-08 13:57:52
 */
@Service
public class ModelsAttendanceServiceImpl implements ModelsAttendanceService {

    @Resource
    private ModelsAttendanceRepository modelsAttendanceRepository;
    @Resource
    private IdGenerator idGenerator;
    @Resource
    private MachineTypeRepository machineTypeRepository;

    @Override
    public void add(ModelsAttendanceEntity modelsAttendanceEntity) {
        // 查询机种
        MachineTypeEntity machineTypeInfo = machineTypeRepository.getEntityByMachineTypeId(modelsAttendanceEntity.getMachineTypeId());
        Assert.notNull(machineTypeInfo, MachineTypeResponseCode.MACHINE_TYPE_IS_NULL,
                modelsAttendanceEntity.getMachineTypeId());
        // 设置机种信息
        modelsAttendanceEntity.setMachineTypeName(machineTypeInfo.getName());
        // 校验重复
        ModelsAttendanceEntity oldModelsAttendance = modelsAttendanceRepository.getOne(modelsAttendanceEntity.getAttendanceDate(),
                modelsAttendanceEntity.getMachineTypeId(),
                modelsAttendanceEntity.getShift());
        Assert.isNull(oldModelsAttendance, DailyStatisticsResponseCode.MODELS_ATTENDANCE_EXISTED,
                modelsAttendanceEntity.getMachineTypeName(),
                modelsAttendanceEntity.getShift(),
                modelsAttendanceEntity.getAttendanceDate());
        // 生成序列号
        String modelsAttendanceId = idGenerator.generatorModelsAttendanceId();
        modelsAttendanceEntity.setAttendanceId(modelsAttendanceId);
        modelsAttendanceRepository.add(modelsAttendanceEntity);
    }

    @Override
    public void edit(ModelsAttendanceEntity modelsAttendanceEntity) {
        modelsAttendanceRepository.edit(modelsAttendanceEntity);
    }

    @Override
    public PageResult<ModelsAttendanceEntity> pageQuery(ModelsAttendanceQueryEntity modelsAttendanceQueryEntity,
                                                        PageQueryEntity pageQueryEntity) {
        PageResult<ModelsAttendanceEntity> pageResult = modelsAttendanceRepository.pageQuery(modelsAttendanceQueryEntity, pageQueryEntity);
        InjectRelation.injectOn(pageResult, ModelsAttendanceEntity::getCreateUserNickname);
        return pageResult;
    }

    @Override
    public void delete(String attendanceId) {
        ModelsAttendanceEntity oldModelsAttendance = modelsAttendanceRepository.getOne(attendanceId);
        Assert.notNull(oldModelsAttendance, DailyStatisticsResponseCode.MODELS_ATTENDANCE_NOT_EXISTED, attendanceId);
        Assert.notEquals(oldModelsAttendance.getStatus(), ReviewStatusEnum.SUCCEED.getStatus(),
                DailyStatisticsResponseCode.MODELS_ATTENDANCE_AUDITED, attendanceId);
        modelsAttendanceRepository.delete(attendanceId);
    }

    @Override
    public void audit(String attendanceId) {
        ModelsAttendanceEntity oldModelsAttendance = modelsAttendanceRepository.getOne(attendanceId);
        Assert.notNull(oldModelsAttendance, DailyStatisticsResponseCode.MODELS_ATTENDANCE_NOT_EXISTED, attendanceId);
        Assert.notEquals(oldModelsAttendance.getStatus(), ReviewStatusEnum.SUCCEED.getStatus(),
                DailyStatisticsResponseCode.MODELS_ATTENDANCE_AUDITED, attendanceId);
        modelsAttendanceRepository.audit(attendanceId);
    }

    @Override
    public void cancelAudit(String attendanceId) {
        ModelsAttendanceEntity oldModelsAttendance = modelsAttendanceRepository.getOne(attendanceId);
        Assert.notNull(oldModelsAttendance, DailyStatisticsResponseCode.MODELS_ATTENDANCE_NOT_EXISTED, attendanceId);
        Assert.equals(oldModelsAttendance.getStatus(), ReviewStatusEnum.SUCCEED.getStatus(),
                DailyStatisticsResponseCode.MODELS_ATTENDANCE_AUDIT_CANCELED, attendanceId);
        modelsAttendanceRepository.cancelAudit(attendanceId);
    }

    @Override
    public ModelsAttendanceEntity detail(ModelsAttendanceQueryEntity modelsAttendanceQueryEntity) {
        return modelsAttendanceRepository.detail(modelsAttendanceQueryEntity);
    }
}