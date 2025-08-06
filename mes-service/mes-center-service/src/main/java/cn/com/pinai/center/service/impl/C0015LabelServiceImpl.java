package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.C0001LabelEntity;
import cn.com.pinai.center.bean.entity.C0001LabelQueryEntity;
import cn.com.pinai.center.bean.entity.C0015LabelEntity;
import cn.com.pinai.center.bean.entity.C0015LabelQueryEntity;
import cn.com.pinai.center.mapper.C0001LabelMapper;
import cn.com.pinai.center.repository.C0001LabelRepository;
import cn.com.pinai.center.repository.C0015LabelRepository;
import cn.com.pinai.center.service.C0001LabelService;
import cn.com.pinai.center.service.C0015LabelService;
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
 * C0015标签打印记录服务impl
 *
 * @author junhe
 */
@Service
public class C0015LabelServiceImpl implements C0015LabelService {

    @Resource
    private C0015LabelRepository c0015LabelRepository;

    @Resource
    private IdGenerator idGenerator;

    @Resource
    private UserFeign userFeign;


    @Override
    public List<String> print(C0015LabelEntity entity, Integer printNumber) {
        List<String> qrCodeList = new ArrayList<>();
        List<C0015LabelEntity> list = new ArrayList<>();
        //PacKing date:生产日期(yyMMdd) + 4位流水号
        String packingDatePrefix = DateUtil.format(entity.getLabelDate(), "yyMMdd");
        //二维码:客户料号(15位)不足15位时以-右补齐+供应商代码(6位)不足6位时以-右补齐+批次号(12位)不足12位时以-右补齐+生产日期(6位)不足6位时以-右补齐+包装数量(5位)不足5位时以-右补齐 +生产日期(8位)yyyyMMdd固定8位无需补齐+流水号4位
        String serialNumberPrefix = String.format("%-15s", entity.getCustomMaterialNumber()).replace(' ', '-')
                                    +String.format("%-6s", entity.getSupplierCode()).replace(' ', '-')
                                    +String.format("%-12s", entity.getBatchNumber()).replace(' ', '-')
                                    +DateUtil.format(entity.getLabelDate(), "yyMMdd")
                                    +String.format("%-5s", entity.getPackagingQuantity()).replace(' ', '-')
                                    +DateUtil.format(entity.getLabelDate(), "yyyyMMdd");
        for (int i = 0; i < printNumber; i++) {
            C0015LabelEntity newEntity = ObjectUtil.clone(entity);
            //内箱标签打印时，该项后端保存数据时为空
            if("NX".equals(newEntity.getLabelType())){
                newEntity.setPoNo("");
            }
            String serialNumber = serialNumberPrefix + idGenerator.getC0015Label(entity.getLabelType());
            qrCodeList.add(serialNumber);
            if("NX".equals(newEntity.getLabelType())){
                newEntity.setSerialNumber(serialNumber);
            }
            list.add(newEntity);
        }
        c0015LabelRepository.add(list);
        return qrCodeList;
    }

    @Override
    public PageResult<C0015LabelEntity> pageQuery(C0015LabelQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        //获取是否有打印人
        if (StrUtil.isNotBlank(queryEntity.getCreateUserName())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), queryEntity.getCreateUserName());
            if (CollectionUtil.isNotEmpty(infoList)) {
                queryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<C0015LabelEntity> pageResult = c0015LabelRepository.pageQuery(queryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }


}
