package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.C0001LabelEntity;
import cn.com.pinai.center.bean.entity.C0001LabelQueryEntity;
import cn.com.pinai.center.mapper.C0001LabelMapper;
import cn.com.pinai.center.repository.C0001LabelRepository;
import cn.com.pinai.center.service.C0001LabelService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * C0001标签打印记录服务impl
 *
 * @author ljzhong
 */
@Service
public class C0001LabelServiceImpl implements C0001LabelService {

    @Resource
    private C0001LabelRepository c0001LabelRepository;
    @Resource
    private UserFeign userFeign;
    @Resource
    private C0001LabelMapper labelMapper;
    @Resource
    private IdGenerator idGenerator;

    @Override
    public List<String> print(C0001LabelEntity entity, Integer printNumber) {
        List<String> qrCodeList = new ArrayList<>();
        List<C0001LabelEntity> list = new ArrayList<>();
        // 客户料号+标签日期(yyMMdd)+数量(不足5位时以0左补齐)+流水号
        String serialNumberPrefix = entity.getCustomMaterialNumber() + DateUtil.format(entity.getLabelDate(), "yyMMdd") + String.format("%05d", entity.getQuantity());
        for (int i = 0; i < printNumber; i++) {
            C0001LabelEntity newEntity = ObjectUtil.clone(entity);
            String serialNumber = serialNumberPrefix + idGenerator.getC0001Label(entity.getLabelType());
            qrCodeList.add(serialNumber);
            newEntity.setSerialNumber(serialNumber);
            list.add(newEntity);
        }
        c0001LabelRepository.add(list);
        return qrCodeList;
    }

    @Override
    public void edit(C0001LabelEntity tcoFeedingEntity) {
        c0001LabelRepository.edit(tcoFeedingEntity);
    }

    @Override
    public boolean delete(Long id) {
        C0001LabelEntity entity = c0001LabelRepository.getOne(id);
        return c0001LabelRepository.delete(id);
    }

    @Override
    public PageResult<C0001LabelEntity> pageQuery(C0001LabelQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(queryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), queryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                queryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<C0001LabelEntity> pageResult = c0001LabelRepository.pageQuery(queryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public C0001LabelEntity getOne(Long id) {
        return c0001LabelRepository.getOne(id);
    }

}
