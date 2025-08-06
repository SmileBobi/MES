package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.FactoryLabelManageResponseCode;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.repository.*;
import cn.com.pinai.center.service.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.YesOrNotEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.mysql.cj.util.StringUtils;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * pda出货标签追溯服务impl
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@Service
public class ShippingLabelServiceImpl implements ShippingLabelService {

    @Resource
    private ShippingLabelRepository shippingLabelRepository;

    @Resource
    private MesCustomMaterialComparisonService customMaterialComparisonService;
    @Resource
    private UserFeign userFeign;
    @Resource
    private MaterialProduceReportService materialProduceReportService;
    @Resource
    private TcoFactoryLabelPrintServiceI factoryLabelService;
    @Resource
    private FactoryLabelService factoryLabelServiceI;
    @Resource
    private PackageRecordsService packageRecordsService;
    @Resource
    private BoxNumberManagementRepository boxNumberManagementRepository;
    @Resource
    private MaterialRepository materialRepository;
    @Resource
    private CertificateRepository certificateRepository;
    @Resource
    private ESReportService esReportService;
    @Resource
    private MaterialProductRepository materialProductRepository;

    @Override
    public Integer add(ShippingLabelEntity shippingLabelEntity, Integer accomplishQuantity, Integer total) {
        // 检查客户料号是否为空
        Assert.notBlank(shippingLabelEntity.getCustomMaterialCode(), FactoryLabelManageResponseCode.CUSTOM_MATERIAL_CODE_CORRECT, shippingLabelEntity.getReelCode());
        // 检查厂内条码是否重复添加
        Assert.isNull(shippingLabelRepository.geOneByFactoryCode(shippingLabelEntity.getFactoryCode()), FactoryLabelManageResponseCode.EXIST, shippingLabelEntity.getFactoryCode());
        // 检查卷盘号是否重复添加
        Assert.isNull(shippingLabelRepository.geOneByReelCode(shippingLabelEntity.getReelCode()), FactoryLabelManageResponseCode.REEL_CODE_EXIST, shippingLabelEntity.getReelCode());
        // 物料编码
        String materialCode = "";
        // 本次发货量
        Integer quantity = 0;
        // 厂内条码来自包装报工、Tco厂内标签打印、标签管理-厂内标签打印
        // 查询报工信息
        if(shippingLabelEntity.getFactoryCode().toLowerCase().contains("tco")){
            // 查询（标签管理-场内标签记录）
            FactoryLabelEntity factoryLabelEntity = factoryLabelServiceI.geOneByFactoryCode(shippingLabelEntity.getFactoryCode());
            if (ObjectUtil.isNotNull(factoryLabelEntity)) {
                materialCode = factoryLabelEntity.getFactoryMaterialNumber();
                quantity = quantity + (ObjectUtil.isNotNull(factoryLabelEntity.getQuantity()) ? factoryLabelEntity.getQuantity() : 0);
            }
            Assert.notNull(factoryLabelEntity, ReportResponseCode.PACKAGE_IS_NOT_EXIST, shippingLabelEntity.getFactoryCode());
        } else if(shippingLabelEntity.getFactoryCode().toLowerCase().contains("l")){
            // 查询（标签管理-生产报工）
            TcoFactoryLabelPrintEntity factoryLabelPrintEntity = factoryLabelService.geOneByFactoryCode(shippingLabelEntity.getFactoryCode());
            if (ObjectUtil.isNotNull(factoryLabelPrintEntity)) {
                materialCode = factoryLabelPrintEntity.getFactoryMaterialCode();
                quantity = quantity + (ObjectUtil.isNotNull(factoryLabelPrintEntity.getCount()) ? factoryLabelPrintEntity.getCount() : 0);
            }
            Assert.notNull(factoryLabelPrintEntity, ReportResponseCode.PACKAGE_IS_NOT_EXIST, shippingLabelEntity.getFactoryCode());
        } else{
            //生产报工 t_material_produce_report
            MaterialProductQueryEntity entity = new MaterialProductQueryEntity();
            entity.setPackageType(shippingLabelEntity.getFactoryCode());
            List<MaterialProductEntity> materialProduceList = materialProductRepository.list(entity);
            if (CollectionUtils.isNotEmpty(materialProduceList)) {
                materialCode = materialProduceList.stream().min(Comparator.comparing(MaterialProductEntity::getCreateTime)).get().getMaterialCode();
                // 去package_records表里查accomplish_quantity字段
                PackageRecordsEntity packageRecordsEntity = packageRecordsService.getRecordsByPackageCode(shippingLabelEntity.getFactoryCode());
                if (ObjectUtil.isNotNull(packageRecordsEntity)) {
                    quantity = quantity + (ObjectUtil.isNotNull(packageRecordsEntity.getAccomplishQuantity()) ? packageRecordsEntity.getAccomplishQuantity() : 0);
                }
                // PDA扫码发货时拿厂内条码到箱号管理列表中按箱号编码查询，如未查到数据，则程序继续执行
                BoxNumberManagementEntity boxNumberManagementEntity = boxNumberManagementRepository.getOneByPackageCode(shippingLabelEntity.getFactoryCode());
                if (ObjectUtil.isNotNull(packageRecordsEntity) && !StringUtils.isNullOrEmpty(boxNumberManagementEntity.getIsLock())) {
                    //如查到数据，验证该箱号是否已锁定
                    //如已锁定，提示报错：箱号已锁定不允许出货
                    //如未锁定，程序继续执行
                    Assert.isFalse(YesOrNotEnum.YES.getStatus().equals(boxNumberManagementEntity.getIsLock()), FactoryLabelManageResponseCode.PACKAGE_LOCK);
                }
                //包装箱种产品信息
                if(CollectionUtil.isNotEmpty(materialProduceList)){
                    //存在序列号最后一位带T数据报错
                    Assert.isFalse(materialProduceList.stream().anyMatch(report -> report.getMaterialProductCode().toLowerCase().endsWith("t")), FactoryLabelManageResponseCode.T_SERIAL_NUMBER);
                }
            }else{
                Assert.notEmpty(materialProduceList, ReportResponseCode.PACKAGE_IS_NOT_EXIST, shippingLabelEntity.getFactoryCode());
            }
        }
        //物料证书限制审核
        MaterialEntity materialEntity = materialRepository.getByCode(materialCode);
        Assert.notNull(materialEntity, ReportResponseCode.MATERIAL_CODE_IS_NOT_EXIST, materialCode);
        if("1".equals(materialEntity.getIsLimit())){
            CertificateEntity certificateEntity = certificateRepository.getByCode(materialCode);
            Assert.notNull(certificateEntity, ReportResponseCode.CERTIFICATE_IS_NULL, materialCode);
            Assert.isTrue(certificateEntity.getBillState() == 1, ReportResponseCode.CERTIFICATE_NO_CHECK, materialCode);
        }

        // 判断(已发货量 + 本次发货量)不能超过总发货量
        Assert.isFalse(accomplishQuantity + quantity > total, FactoryLabelManageResponseCode.MORE_TOTAL, quantity);
        // 查询该客户料号是否存在，以及客户料号对应的厂内料号和厂内条码是否一致
        String customMaterialNumber = shippingLabelEntity.getCustomMaterialCode();
        if ("C011".equals(shippingLabelEntity.getCustomId())) {
            // 11客户有版本号，即客户料号 版本号（例如12R-0082H 02）
            customMaterialNumber = customMaterialNumber.substring(0, customMaterialNumber.length() - 2).trim();
        }
        List<MesCustomMaterialComparisonEntity> customMaterialComparisonEntityList = customMaterialComparisonService.listByCustomMaterialNumber(customMaterialNumber);
        Assert.notEmpty(customMaterialComparisonEntityList, FactoryLabelManageResponseCode.CUSTOM_MATERIAL_NOT_EXIST, shippingLabelEntity.getCustomMaterialCode());
        List<String> factoryMaterialNumberList = customMaterialComparisonEntityList.stream().map(MesCustomMaterialComparisonEntity::getFactoryMaterialNumber).collect(Collectors.toList());
        Assert.isTrue(factoryMaterialNumberList.contains(materialCode), FactoryLabelManageResponseCode.NOT_MATCH, shippingLabelEntity.getCustomMaterialCode());
        shippingLabelEntity.setShipmentQuantity(quantity);
        shippingLabelRepository.add(shippingLabelEntity);
        return accomplishQuantity + quantity;
    }

    @Override
    public PageResult<ShippingLabelEntity> pageQuery(ShippingLabelQueryEntity shippingLabelQueryEntity, PageQueryEntity pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(shippingLabelQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), shippingLabelQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                shippingLabelQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<ShippingLabelEntity> pageResult = shippingLabelRepository.pageQuery(shippingLabelQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<ShippingLabelEntity> listQuery(ShippingLabelQueryEntity shippingLabelQueryEntity, PageQueryEntity pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(shippingLabelQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), shippingLabelQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                shippingLabelQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        List<ShippingLabelEntity> list = shippingLabelRepository.list(shippingLabelQueryEntity);
        InjectRelation.inject(list);
        return list;
    }

    @Override
    public Integer countByDate(PdaShippingLabelQueryEntity pdaShippingLabelQueryEntity) {
        return shippingLabelRepository.countByDate(pdaShippingLabelQueryEntity);
    }
}
