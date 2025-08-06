package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.entity.CCDImageDataEntity;
import cn.com.pinai.center.bean.api.req.CodeRepaintCheckReq;
import cn.com.pinai.center.bean.api.req.CodeRepaintReq;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.CodeRepaintResCode;
import cn.com.pinai.center.constant.ReportTypeConstant;
import cn.com.pinai.center.repository.*;
import cn.com.pinai.center.service.CodeRepaintService;
import cn.com.pinai.center.service.ProductionLineOrderServiceI;
import cn.com.pinai.core.bean.entity.HandleResultDto;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.BatchHandleResultConstant;
import cn.com.pinai.core.constant.HandleResultType;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.core.helper.DateHelper;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import io.minio.*;
import io.minio.errors.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 序列号重绘表 服务实现类
 * </p>
 *
 * @author pinai
 * @since 2022-09-14 14:42:55
 */
@Service
@Slf4j
public class CodeRepaintServiceImpl implements CodeRepaintService {

    @Resource
    private CodeRepaintRepository codeRepaintRepository;

    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;

    @Resource
    private MaterialProductRepository materialProductRepository;

    @Resource
    private ProductionLineOrderServiceI productionLineOrderServiceI;

    @Resource(name = "minioClient24")
    private MinioClient minioClient24;

    @Resource
    private ProductionOrderDetailRepository productionOrderDetailRepository;
    @Resource
    private ProductionOrderRepository productionOrderRepository;
    @Resource
    private IdGenerator idGenerator;

    @Resource
    private UserFeign userFeign;

    @Resource
    private WorkProcedureRepository workProcedureRepository;

    @Override
    public void add(CodeRepaintEntity codeRepaintEntity) {
        // TODO:校验重复、生成序列号
        codeRepaintRepository.add(codeRepaintEntity);
    }

    @Override
    public void edit(CodeRepaintEntity codeRepaintEntity) {
        codeRepaintRepository.edit(codeRepaintEntity);
    }

    @Override
    @Transactional
    public Response<HandleResultOutInfo> delete(CodeRepaintDelEntity codeRepaintEntity) {
        HandleResultOutInfo handleResultOutInfo = new HandleResultOutInfo();
        int successTotal = 0;
        int failTotal = 0;
        List<CodeRepaintEntity> codeRepaints = codeRepaintEntity.getCodeRepaints();
        List<HandleResultDto> handleResultDtos = new ArrayList<>();
        for (CodeRepaintEntity codeRepaint : codeRepaints) {
            HandleResultDto handleResultDto = new HandleResultDto();

            //校验新序列号
            String newProductionCode = codeRepaint.getNewProductionCode();
            List<MaterialProduceReportEntity> newCodeEntities = materialProduceReportRepository.listByMaterialProductionCode(newProductionCode);
            if (newCodeEntities.size() <= 0) {
                handleResultDto.setResult(HandleResultType.FAIL);
                handleResultDto.setInfo(String.format(BatchHandleResultConstant.NEW_PRODUCTION_CODE_IS_NOT_EXIST, newCodeEntities));
                handleResultDtos.add(handleResultDto);
                failTotal++;
                continue;
            }

            //校验旧序列号
            String oldProductionCode = codeRepaint.getOldProductionCode();
            List<MaterialProduceReportEntity> oldCOdeEntities = materialProduceReportRepository.listByMaterialProductionCode(oldProductionCode);
            if (oldCOdeEntities.size() > 0) {
                handleResultDto.setResult(HandleResultType.FAIL);
                handleResultDto.setInfo(String.format(BatchHandleResultConstant.OLD_PRODUCTION_CODE_IS_EXIST, oldProductionCode));
                handleResultDtos.add(handleResultDto);
                failTotal++;
                continue;
            }

            //修改序列号
//            materialProduceReportRepository.updateProductionCode(oldProductionCode,newProductionCode);
//            newCodeEntities.parallelStream().forEach(materialProduceReportEntity ->{
//                materialProduceReportRepository.delete(materialProduceReportEntity.getReportId());
//            });
//
//            newCodeEntities.parallelStream().forEach(materialProduceReportEntity ->{
//                materialProduceReportEntity.setMaterialProductionCode(oldProductionCode);
//                materialProduceReportEntity.setId(null);
//                materialProduceReportRepository.add(materialProduceReportEntity);
//            });

            for (int i = 0; i < newCodeEntities.size(); i++) {
                MaterialProduceReportEntity materialProduceReportEntity = newCodeEntities.get(i);
                log.info("喷码重绘删除删除报工单据编号 {} ,序列号: {}", materialProduceReportEntity.getReportId(), materialProduceReportEntity.getMaterialProductionCode());
                materialProduceReportRepository.deleteByMaterialProductionCode(materialProduceReportEntity.getReportId(), materialProduceReportEntity.getMaterialProductionCode());
                log.info("喷码重绘删除添加报工单据编号 {} ,序列号: {}", materialProduceReportEntity.getReportId(), materialProduceReportEntity.getMaterialProductionCode());
                materialProduceReportEntity.setMaterialProductionCode(oldProductionCode);
                materialProduceReportEntity.setId(null);
                materialProduceReportRepository.add(materialProduceReportEntity);
            }

            codeRepaintRepository.deleteById(codeRepaint.getId());
            materialProductRepository.updateProductionCode(oldProductionCode, newProductionCode);

            handleResultDto.setResult(HandleResultType.SUCCESS);
            handleResultDto.setInfo(String.format(BatchHandleResultConstant.PRODUCTION_CODE_DELETE_SUCCESS, codeRepaint.getId()));
            handleResultDtos.add(handleResultDto);
            successTotal++;
            continue;
        }


        handleResultOutInfo.setSuccessTotal(successTotal);
        handleResultOutInfo.setFailTotal(failTotal);
        handleResultOutInfo.setResult(handleResultDtos);

        return Response.ok(handleResultOutInfo);
    }

    @Override
    public PageResult<CodeRepaintEntity> pageQuery(CodeRepaintQueryEntity codeRepaintQueryEntity, PageQueryEntity
            pageQueryEntity) {
        //获取是否有打印人
        if (StrUtil.isNotBlank(codeRepaintQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), codeRepaintQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                codeRepaintQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<CodeRepaintEntity> codeRepaintEntityPageResult = codeRepaintRepository.pageQuery(codeRepaintQueryEntity, pageQueryEntity);
        InjectRelation.inject(codeRepaintEntityPageResult);
        return codeRepaintEntityPageResult;
    }

    @Override
    public List<CodeRepaintEntity> listQuery(CodeRepaintQueryEntity codeRepaintQueryEntity) {
        //获取是否有打印人
        if (StrUtil.isNotBlank(codeRepaintQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), codeRepaintQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                codeRepaintQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        List<CodeRepaintEntity> data = codeRepaintRepository.list(codeRepaintQueryEntity);
        for (CodeRepaintEntity entity:
                data) {
            if(entity.getIsRepaint() == 1){
                entity.setIsRepaintDesc("可重绘");
            }
            if(!com.mysql.cj.util.StringUtils.isNullOrEmpty(entity.getKeepWorkProcedureCode()) && com.mysql.cj.util.StringUtils.isNullOrEmpty(entity.getKeepWorkProcedureName())){
                entity.setKeepWorkProcedureName(workProcedureRepository.getByCode(entity.getKeepWorkProcedureCode()).getName());
            }
        }
        InjectRelation.inject(data);
        return data;
    }

    @Override
    @Transactional
    public Response importSingleData(CodeRepaintEntity codeRepaint) {
        //校验旧序列号
        String oldProductionCode = codeRepaint.getOldProductionCode();
        List<MaterialProduceReportEntity> oldCOdeEntities = materialProduceReportRepository.listByMaterialProductionCode(oldProductionCode);
        if (oldCOdeEntities.size() <= 0) {
            return Response.fail(BasicDataResponseCode.OLD_PRODUCTION_CODE_IS_NOT_EXIST, oldProductionCode);
        }
        String orderId = oldCOdeEntities.get(0).getOrderId();
        String materialCode = oldCOdeEntities.get(0).getMaterialCode();

        //校验新序列号
        String newProductionCode = codeRepaint.getNewProductionCode();
        List<MaterialProduceReportEntity> newCodeEntities = materialProduceReportRepository.listByMaterialProductionCode(newProductionCode);
        if (newCodeEntities.size() > 0) {
            return Response.fail(BasicDataResponseCode.NEW_PRODUCTION_CODE_IS_EXIST, newProductionCode);
        }

        //修改序列号
//        oldCOdeEntities.parallelStream().forEach(materialProduceReportEntity ->{
//            log.info("喷码重绘删除报工单据编号 {} ,序列号: {}", materialProduceReportEntity.getReportId(),materialProduceReportEntity.getMaterialProductionCode());
//            materialProduceReportRepository.deleteByMaterialProductionCode(materialProduceReportEntity.getReportId(),materialProduceReportEntity.getMaterialProductionCode());
//        });

        for (int i = 0; i < oldCOdeEntities.size(); i++) {
            MaterialProduceReportEntity materialProduceReportEntity = oldCOdeEntities.get(i);
            log.info("喷码重绘导入删除报工单据编号 {} ,序列号: {}", materialProduceReportEntity.getReportId(), materialProduceReportEntity.getMaterialProductionCode());
            materialProduceReportRepository.deleteByMaterialProductionCode(materialProduceReportEntity.getReportId(), materialProduceReportEntity.getMaterialProductionCode());
            log.info("喷码重绘导入添加报工单据编号 {} ,序列号: {}", materialProduceReportEntity.getReportId(), materialProduceReportEntity.getMaterialProductionCode());
            materialProduceReportEntity.setMaterialProductionCode(newProductionCode);
            materialProduceReportEntity.setId(null);
            materialProduceReportRepository.add(materialProduceReportEntity);
        }


        //materialProduceReportRepository.updateProductionCode(newProductionCode,oldProductionCode);
        materialProductRepository.updateProductionCode(newProductionCode, oldProductionCode);
        CodeRepaintEntity codeRepaintEntity = new CodeRepaintEntity();
        codeRepaintEntity.setOldProductionCode(oldProductionCode);
        codeRepaintEntity.setNewProductionCode(newProductionCode);
        codeRepaintEntity.setCreateUser(codeRepaint.getCreateUser());
        codeRepaintEntity.setUpdateUser(codeRepaint.getCreateUser());
        codeRepaintEntity.setOrderId(orderId);
        codeRepaintEntity.setMaterialCode(materialCode);
        codeRepaintRepository.add(codeRepaintEntity);

        return Response.OK_VOID;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void repaint(CodeRepaintReq codeRepaintReq) {
        //判断新旧序列号是否相同
        Assert.isFalse(codeRepaintReq.getOldProductionCode().equals(codeRepaintReq.getNewProductionCode()), CodeRepaintResCode.CODE_SAME);
        // 工序替换前验证重喷序列号是否已存在
        List<MaterialProduceReportEntity> newCodeCheckList = materialProduceReportRepository.listByMaterialProductionCodeWithoutNewRecord(codeRepaintReq.getNewProductionCode());
        Assert.isTrue(CollectionUtils.isEmpty(newCodeCheckList), CodeRepaintResCode.CODE_EXIST, codeRepaintReq.getNewProductionCode());

        List<MaterialProduceReportEntity> oldMaterialProduceReportList = materialProduceReportRepository.listByMaterialProductionCodeWithoutNewRecord(codeRepaintReq.getOldProductionCode());
        String orderId = null;
        String materialCode = null;
        if(oldMaterialProduceReportList.size() > 0){
            orderId = oldMaterialProduceReportList.get(0).getOrderId();
            materialCode = oldMaterialProduceReportList.get(0).getMaterialCode();
        }

        Set<String> orderSet = new HashSet<>();
        for (MaterialProduceReportEntity entity : oldMaterialProduceReportList) {
            orderSet.add(entity.getOrderId());
        }
        // 验证旧序列号对应物料编码是否和选中物料编码相同
        for (String s : orderSet) {
            String orderMaterialCode = productionLineOrderServiceI.getEntityByOrderId(s).getMaterialCode();
            Assert.isTrue(codeRepaintReq.getMaterialCode().equals(orderMaterialCode), CodeRepaintResCode.CODE_NOT_MATCH, orderMaterialCode, codeRepaintReq.getMaterialCode());
        }
        // 匹配工序 移除所有 新增需要修改的
        List<MaterialProduceReportEntity> updateList = new ArrayList<>();
        List<String> procedureCodeList = codeRepaintReq.getWorkProcedureCodeList();
        for (MaterialProduceReportEntity entity : oldMaterialProduceReportList) {
            for (String s : procedureCodeList) {
                if (s.equals(entity.getProcedureCode())) {
                    updateList.add(entity);
                    break;
                }
            }
        }
        for (MaterialProduceReportEntity entity : oldMaterialProduceReportList) {
//            materialProduceReportRepository.deleteByMaterialProductionCode(entity.getReportId(), entity.getMaterialProductionCode());
//            if (!procedureCodeList.contains(entity.getProcedureCode())) {
//                //扣除订单工序完成数
//                if (entity.getResult().equals(1)) {
//                    productionOrderDetailRepository.decreOkQty(entity.getOrderId(), entity.getProcedureCode(), 1);
//                } else {
//                    productionOrderDetailRepository.decreNgQty(entity.getOrderId(), entity.getProcedureCode(), 1);
//                }
//                //如果是包装删除t_production_order
//                if (ReportTypeConstant.PACK.equals(entity.getReportType())) {
//                    productionOrderRepository.decreFinishNum(entity.getOrderId(), 1);
//                }
//            }
            //添加重绘标识
            materialProduceReportRepository.updateRepaintSign(entity.getReportId(), entity.getMaterialProductionCode());
            //扣除订单工序完成数
            if (entity.getResult().equals(1)) {
                productionOrderDetailRepository.decreOkQty(entity.getOrderId(), entity.getProcedureCode(), 1);
            } else {
                productionOrderDetailRepository.decreNgQty(entity.getOrderId(), entity.getProcedureCode(), 1);
            }
            //如果是包装删除t_production_order
            if (ReportTypeConstant.PACK.equals(entity.getReportType())) {
                productionOrderRepository.decreFinishNum(entity.getOrderId(), 1);
            }
        }
        String formattedDate = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        // 按操作时间倒序排序
        updateList.sort(Comparator.comparing(MaterialProduceReportEntity::getOperationTime).reversed());
        // 第一个实体的operationTime设置为当前时间
        updateList.get(0).setOperationTime(new Date());
        // 从第二个实体开始，依次设置时间
        for (int i = 1; i < updateList.size(); i++) {
            // 获取上一个实体的时间
            Date previousTime = DateHelper.getRandomTime(updateList.get(i - 1).getOperationTime());
            // 设置当前实体的createTime为上一个时间减去随机分钟数
            updateList.get(i).setOperationTime(previousTime);
        }
        for (MaterialProduceReportEntity entity : updateList) {
            //CCD工序存在图片的话，修改图片路径信息
            if ("1002".equals(entity.getReportType())) {
                if (StringUtils.isNotBlank(entity.getExtraInfo())) {
                    List<CCDImageDataEntity> entities = JSON.parseArray(entity.getExtraInfo(), CCDImageDataEntity.class);
                    for (CCDImageDataEntity imageData : entities) {
                        if (imageData.getFileAddress().split("/").length == 9) {
                            //修改时间
                            String replaceDate = imageData.getFileAddress().replace(imageData.getFileAddress().split("/")[4], formattedDate);
                            //修改序列号信息
                            String replaceCode = replaceDate.replace(replaceDate.split("/")[8].split("-")[0], codeRepaintReq.getNewProductionCode());
                            String newObjectName = replaceCode.substring(replaceCode.indexOf("/") + 1);
                            String oldObjectName = imageData.getFileAddress().substring(imageData.getFileAddress().indexOf("/") + 1);
                            //拷贝文件到新目录
                            try {
                                //判断新的桶是否存在，如果不存在则创建
                                boolean isExist = minioClient24.bucketExists(BucketExistsArgs.builder().bucket("file").build());
                                if (!isExist) {
                                    minioClient24.makeBucket(MakeBucketArgs.builder().bucket("file").build());
                                }
                                minioClient24.copyObject(CopyObjectArgs.builder()
                                        .source(CopySource.builder().bucket("file").object(oldObjectName).build())
                                        .bucket("file")
                                        .object(newObjectName).build());
                            } catch (ErrorResponseException | InsufficientDataException | InternalException |
                                     InvalidKeyException
                                     | InvalidResponseException | IOException | NoSuchAlgorithmException |
                                     ServerException | XmlParserException e) {
                                e.printStackTrace();
                            }
                            //设置新路径地址
                            imageData.setFileAddress("file/" + newObjectName);
                        }
                    }
                    entity.setExtraInfo(JSON.toJSONString(entities));
                }
            }
            entity.setMaterialProductionCode(codeRepaintReq.getNewProductionCode());
            entity.setId(null);
            entity.setResult(1);
            entity.setReportId(idGenerator.generateReportId());
            materialProduceReportRepository.add(entity);

            if (entity.getResult().equals(1)) {
                productionOrderDetailRepository.increOkQty(entity.getOrderId(), entity.getProcedureCode(), 1);
            } else {
                productionOrderDetailRepository.increNgQty(entity.getOrderId(), entity.getProcedureCode(), 1);
            }
            //如果是添加t_production_order
            if (ReportTypeConstant.PACK.equals(entity.getReportType())) {
                productionOrderRepository.increFinishNum(entity.getOrderId(), 1);
            }
        }
        //添加物料产品表
//        materialProductRepository.updateProductionCode(codeRepaintReq.getNewProductionCode(), codeRepaintReq.getOldProductionCode());
        MaterialProductEntity oldMaterialProductEntity = materialProductRepository.getOne(codeRepaintReq.getOldProductionCode());
        Assert.isFalse(oldMaterialProductEntity == null, CodeRepaintResCode.CODE_IS_NOT_EXIST, codeRepaintReq.getOldProductionCode());
        oldMaterialProductEntity.setMaterialProductCode(codeRepaintReq.getNewProductionCode());
        oldMaterialProductEntity.setId(null);
        materialProductRepository.add(oldMaterialProductEntity);

        CodeRepaintEntity codeRepaintEntity = new CodeRepaintEntity();
        codeRepaintEntity.setOldProductionCode(codeRepaintReq.getOldProductionCode());
        codeRepaintEntity.setNewProductionCode(codeRepaintReq.getNewProductionCode());
        codeRepaintEntity.setKeepWorkProcedureCode(procedureCodeList.get(procedureCodeList.size() - 1));
        codeRepaintEntity.setKeepWorkProcedureName(workProcedureRepository.getByCode(procedureCodeList.get(procedureCodeList.size() - 1)).getName());
        codeRepaintEntity.setOrderId(orderId);
        codeRepaintEntity.setMaterialCode(materialCode);
        codeRepaintRepository.add(codeRepaintEntity);
    }

    @Override
    public Response repaintCheck(CodeRepaintCheckReq codeRepaintCheckReq) {
        // 校验当前原序列号是否已经经擦码重喷过
        List<CodeRepaintEntity> codeRepaintList = codeRepaintRepository.getListByOldProductionCode(codeRepaintCheckReq.getOldProductionCode());
        Assert.isTrue(codeRepaintList.isEmpty(), CodeRepaintResCode.IS_CODE_REPAINT, codeRepaintCheckReq.getOldProductionCode());

        // 工序替换前验证重喷序列号是否已存在
        List<MaterialProduceReportEntity> oldMaterialProduceReportList = materialProduceReportRepository.listByMaterialProductionCodeWithoutNewRecord(codeRepaintCheckReq.getOldProductionCode());
        Assert.isFalse(oldMaterialProduceReportList.isEmpty(), CodeRepaintResCode.CODE_NOT_EXIST, codeRepaintCheckReq.getOldProductionCode());
        String materialCode = oldMaterialProduceReportList.get(0).getMaterialCode();
        Assert.isTrue(codeRepaintCheckReq.getMaterialCode().equals(materialCode), CodeRepaintResCode.MATERIAL_CODE_NOT_MATCH, materialCode, codeRepaintCheckReq.getMaterialCode());

        return Response.OK_VOID;
    }

    @Override
    public Response updateRepaintSign(String materialProductionCode) {
        //修改原序列号为可重绘
        List<CodeRepaintEntity> oldCodeRepaintList = codeRepaintRepository.getListByOldProductionCode(materialProductionCode);
        for (CodeRepaintEntity codeRepaintEntity:
                oldCodeRepaintList) {
            codeRepaintRepository.updateRepaintSignById(codeRepaintEntity.getId());
        }

        //修改新序列号为可重绘
        List<CodeRepaintEntity> newCodeRepaintList = codeRepaintRepository.getListByNewProductionCode(materialProductionCode);
        for (CodeRepaintEntity codeRepaintEntity:
                newCodeRepaintList) {
            codeRepaintRepository.updateRepaintSignById(codeRepaintEntity.getId());
        }
        return Response.OK_VOID;
    }
}
