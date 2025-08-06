package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.resp.BlisterBoxReportOutput;
import cn.com.pinai.center.bean.entity.BlisterBoxReportEntity;
import cn.com.pinai.center.bean.entity.BlisterBoxReportQueryEntity;
import cn.com.pinai.center.bean.entity.EquipmentEntity;
import cn.com.pinai.center.constant.EquipmentResponseCode;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.converter.BlisterBoxReportConverter;
import cn.com.pinai.center.repository.BlisterBoxReportRepository;
import cn.com.pinai.center.repository.EquipmentRepository;
import cn.com.pinai.center.service.BlisterBoxReportService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.mysql.cj.util.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
* <p>
* 吸塑盒报工表 服务实现类
* </p>
*
* @author pinai
* @since 2023-06-20 08:47:25
*/
@Service
public class BlisterBoxReportServiceImpl implements BlisterBoxReportService {

    @Resource
    private BlisterBoxReportRepository blisterBoxReportRepository;

    @Resource
    private IdGenerator idGenerator;

    @Resource
    private EquipmentRepository equipmentRepository;

    @Resource
    private UserFeign userFeign;

    @Resource
    private BlisterBoxReportConverter blisterBoxReportConverter;

    @Override
    public void add(BlisterBoxReportEntity blisterBoxReportEntity) {
        //检测设备ID
        EquipmentEntity equipmentEntity = equipmentRepository.getEntityByEquipmentId(blisterBoxReportEntity.getEquipmentId());
        Assert.isFalse(ObjectUtil.isNull(equipmentEntity), EquipmentResponseCode.EQUIPMENT_ID_NO_EXIST, blisterBoxReportEntity.getEquipmentId());

        blisterBoxReportEntity.setEquipmentName(equipmentEntity.getName());
        blisterBoxReportEntity.setProductionLineId(equipmentEntity.getProductionLineId());
        blisterBoxReportEntity.setProductionLineName(equipmentEntity.getProductionLineName());
        blisterBoxReportEntity.setOperationTime(new Date());
        if(StringUtils.isNullOrEmpty(blisterBoxReportEntity.getOperationUser())){
            blisterBoxReportEntity.setOperationUser(TokenHelper.getUserId());
        }

        //生成序列号
        blisterBoxReportEntity.setReportId(idGenerator.generateReportId());
        blisterBoxReportRepository.add(blisterBoxReportEntity);
    }

    @Override
    public void edit(BlisterBoxReportEntity blisterBoxReportEntity) {
        blisterBoxReportRepository.edit(blisterBoxReportEntity);
    }

    @Override
    public PageResult<BlisterBoxReportEntity> pageQuery(BlisterBoxReportQueryEntity blisterBoxReportQueryEntity, PageQueryEntity
    pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(blisterBoxReportQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), blisterBoxReportQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                blisterBoxReportQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<BlisterBoxReportEntity> result = blisterBoxReportRepository.pageQuery(blisterBoxReportQueryEntity, pageQueryEntity);
        InjectRelation.inject(result);
        return result;
    }

    @Override
    public List<BlisterBoxReportEntity> queryList(BlisterBoxReportQueryEntity blisterBoxReportQueryEntity) {
        if (StrUtil.isNotBlank(blisterBoxReportQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), blisterBoxReportQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                blisterBoxReportQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        List<BlisterBoxReportEntity> list = blisterBoxReportRepository.list(blisterBoxReportQueryEntity);
        InjectRelation.inject(list);
        return list;
    }

    @Override
    public List<BlisterBoxReportOutput> entitiesToOutList(List<BlisterBoxReportEntity> pageResult) {
        List<BlisterBoxReportOutput> outInfos = new ArrayList<>();
        for (BlisterBoxReportEntity reportEntity : pageResult) {
            BlisterBoxReportOutput out = blisterBoxReportConverter.entityToOut(reportEntity);
            out.setResultDes(OkNgEnum.getDescByCode(reportEntity.getResult()));
            outInfos.add(out);
        }
        return outInfos;
    }
}