package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.C0002LabelEntity;
import cn.com.pinai.center.bean.entity.C0002LabelQueryEntity;
import cn.com.pinai.center.mapper.C0002LabelMapper;
import cn.com.pinai.center.repository.C0002LabelRepository;
import cn.com.pinai.center.service.C0002LabelService;
import cn.com.pinai.center.utils.CalculateUtils;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * C0002标签打印记录服务impl
 *
 * @author ljzhong
 */
@Service
public class C0002LabelServiceImpl implements C0002LabelService {

    @Resource
    private C0002LabelRepository c0002LabelRepository;
    @Resource
    private UserFeign userFeign;
    @Resource
    private C0002LabelMapper labelMapper;
    @Resource
    private IdGenerator idGenerator;

    @Override
    public boolean printInnerBox(C0002LabelEntity entity) {
        return c0002LabelRepository.add(entity);
    }

    @Override
    public List<C0002LabelEntity> printOuterBox(C0002LabelEntity entity, Integer printNumber) {

        List<C0002LabelEntity> list = new ArrayList<>();
        double number = CalculateUtils.divNew(Long.valueOf(entity.getDeliveryQuantity()), Long.valueOf(entity.getPackageQuantity()), 1);
        int totalNumber = (int) Math.ceil(number);
        // 总箱数
        entity.setTotalBoxNumber(totalNumber);
        for (int i = 1; i <= totalNumber; i++) {
            C0002LabelEntity labelEntity = ObjectUtil.clone(entity);
            // 整箱数量（用户输入，存在尾数箱时，整箱数量为尾数数量）
            labelEntity.setPackageQuantity(entity.getPackageQuantity());
            // 最小包装数量（用户输入，存在尾数箱时，最小包装数量为尾数数量）
            labelEntity.setMinPackagingQuantity(entity.getMinPackagingQuantity());
            // 当前箱
            labelEntity.setCurrentPackage(i);
            if (i == totalNumber) {
                labelEntity.setPackageQuantity(entity.getDeliveryQuantity() - entity.getPackageQuantity() * (totalNumber - 1));
                labelEntity.setMinPackagingQuantity(entity.getDeliveryQuantity() - entity.getPackageQuantity() * (totalNumber - 1));
            }
            // 固定值3S36346+7位流水号
            String serialNumber = "3S36346+" + idGenerator.getC0002Label(entity.getLabelType());
            labelEntity.setPkgId(serialNumber);
            list.add(labelEntity);
        }
        c0002LabelRepository.addList(list);
        return list;
    }

    @Override
    public void edit(C0002LabelEntity tcoFeedingEntity) {
        c0002LabelRepository.edit(tcoFeedingEntity);
    }

    @Override
    public boolean delete(Long id) {
        C0002LabelEntity entity = c0002LabelRepository.getOne(id);
        return c0002LabelRepository.delete(id);
    }

    @Override
    public PageResult<C0002LabelEntity> pageQuery(C0002LabelQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(queryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), queryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                queryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<C0002LabelEntity> pageResult = c0002LabelRepository.pageQuery(queryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public C0002LabelEntity getOne(Long id) {
        return c0002LabelRepository.getOne(id);
    }

}
