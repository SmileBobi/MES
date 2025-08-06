package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.entity.CCDImageDataEntity;
import cn.com.pinai.center.bean.api.req.CcdPictureReq;
import cn.com.pinai.center.bean.api.resp.CcdPictureOutInfo;
import cn.com.pinai.center.bean.dataobject.MaterialProduceReportDO;
import cn.com.pinai.center.bean.dataobject.TCcdPicture;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.ShippingLabelEntity;
import cn.com.pinai.center.constant.BoxNumberManageResponseCode;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.enums.ReportLockStateEnum;
import cn.com.pinai.center.repository.ShippingLabelRepository;
import cn.com.pinai.center.service.ITCcdPictureService;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.center.service.MaterialProductService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.core.helper.UuidHelper;
import cn.com.pinai.fm.api.feign.FmExportFeign;
import cn.com.pinai.fm.constant.FmTaskStatusEnum;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import io.minio.CopyObjectArgs;
import io.minio.CopySource;
import io.minio.MinioClient;
import io.minio.errors.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.compress.utils.Lists;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * ccd图片判定
 * 
 * @author pinai
 * @date 2024-08-08
 */
@Api(tags= "ccd图片判定管理")
@RestController
@RequestMapping("/picture")
@Slf4j
public class TCcdPictureController
{
    @Resource
    private ITCcdPictureService tCcdPictureService;
    @Resource
    private MaterialProduceReportService materialProduceReportService;
    @Resource
    private ShippingLabelRepository shippingLabelRepository;
    @Resource
    private MaterialProductService materialProductService;
    @Resource(name = "minioClient24")
    private MinioClient minioClient24;
    @Resource
    private FmExportFeign fmExportFeign;

    /**
     * 新增ccd判断结
     * @param ccdPictureReq
     * @return
     */
    @PostMapping("/addCcdPicture")
    @ApiOperation(value = "新增ccd判断结果")
    public Response<String> addCcdPicture(@RequestBody CcdPictureReq ccdPictureReq){
        TCcdPicture ccdPicture = tCcdPictureService.getOne(new LambdaQueryWrapper<TCcdPicture>().eq(TCcdPicture::getName,ccdPictureReq.getName()));
        if (ccdPicture != null) {
            ccdPicture.setResult(ccdPictureReq.getResult());
            ccdPicture.setOperationUser(TokenHelper.getUserId());
            ccdPicture.setOperationTime(new Date());
            tCcdPictureService.updateById(ccdPicture);
        }else{
            TCcdPicture tCcdPicture = new TCcdPicture();
            tCcdPicture.setMaterialProductionCode(ccdPictureReq.getMaterialProductionCode());
            tCcdPicture.setName(ccdPictureReq.getName());
            tCcdPicture.setPath(ccdPictureReq.getPath());
            tCcdPicture.setResult(ccdPictureReq.getResult());
            tCcdPicture.setOperationUser(TokenHelper.getUserId());
            tCcdPicture.setOperationTime(new Date());
            tCcdPictureService.save(tCcdPicture);
        }
        //厂内NG且客户NG
        if(ccdPictureReq.getResult().intValue()==3){
            //查询包装数据
            MaterialProduceReportEntity entity = materialProduceReportService.productionCodeQueryReport(ccdPictureReq.getMaterialProductionCode());
            if(entity==null){
                //未到包装锁定CCD
                MaterialProduceReportEntity materialProduceReportEntity = new MaterialProduceReportEntity();
                materialProduceReportEntity.setMaterialProductionCode(ccdPictureReq.getMaterialProductionCode());
                materialProduceReportEntity.setReportLock(ReportLockStateEnum.LOCKED.getState());
                materialProduceReportEntity.setReportType(ReportTypeEnum.CCD.getType());
                materialProduceReportService.editReportLockStatus(materialProduceReportEntity);
                return Response.ok("已锁定");
            }else{
                //判断是否发货
                ShippingLabelEntity labelEntity = shippingLabelRepository.geOneByFactoryCode(entity.getPackageCode());
                if(labelEntity!=null){
                    //未发货
                    return Response.ok("已包装，箱号"+entity.getPackageCode());
                }else{
                    return Response.ok("已发货，箱号"+labelEntity.getFactoryCode()+",客户："+labelEntity.getCustomId());
                }
            }
        }
        return Response.ok("判断成功");
    }

    @PostMapping("/addCcdPictureBatch")
    @ApiOperation(value = "新增批量ccd判断结果")
    public Response<String> addCcdPictureBatch(@RequestBody List<CcdPictureReq> pictureList){
        StringJoiner result= new StringJoiner(",");
        List<TCcdPicture> updateCcdPicture = Lists.newArrayList();
        List<TCcdPicture> addCcdPicture = Lists.newArrayList();
        //根据名称批量查询图片信息
        List<String> names = pictureList.stream().map(CcdPictureReq::getName).collect(Collectors.toList());
        List<TCcdPicture> list = tCcdPictureService.list(new LambdaQueryWrapper<TCcdPicture>().in(TCcdPicture::getName,names));
        // 使用 Map 存储 TCcdPicture 对象 提高性能
        Map<String, TCcdPicture> pictureMap = new HashMap<>();
        for (TCcdPicture tCcdPicture : list) {
            if (!pictureMap.containsKey(tCcdPicture.getName())){
                pictureMap.put(tCcdPicture.getName(), tCcdPicture);
            }
        }
        String userId = TokenHelper.getUserId();
        for(CcdPictureReq ccdPictureReq:pictureList){
            String name = ccdPictureReq.getName();
            if (pictureMap.containsKey(name)) {
                TCcdPicture ccdPicture = pictureMap.get(name);
                ccdPicture.setResult(ccdPictureReq.getResult());
                ccdPicture.setOperationUser(userId);
                ccdPicture.setOperationTime(new Date());
                updateCcdPicture.add(ccdPicture);
            }else{
                TCcdPicture tCcdPicture = new TCcdPicture();
                tCcdPicture.setMaterialProductionCode(ccdPictureReq.getMaterialProductionCode());
                tCcdPicture.setName(ccdPictureReq.getName());
                tCcdPicture.setPath(ccdPictureReq.getPath());
                tCcdPicture.setResult(ccdPictureReq.getResult());
                tCcdPicture.setOperationUser(userId);
                tCcdPicture.setOperationTime(new Date());
                addCcdPicture.add(tCcdPicture);
            }
            //厂内NG且客户NG
            if(ccdPictureReq.getResult().intValue()==3){
                //查询包装数据
                MaterialProduceReportEntity entity = materialProduceReportService.productionCodeQueryReport(ccdPictureReq.getMaterialProductionCode());
                if(entity==null){
                    //未到包装锁定CCD
                    MaterialProduceReportEntity materialProduceReportEntity = new MaterialProduceReportEntity();
                    materialProduceReportEntity.setMaterialProductionCode(ccdPictureReq.getMaterialProductionCode());
                    materialProduceReportEntity.setReportLock(ReportLockStateEnum.LOCKED.getState());
                    materialProduceReportEntity.setReportType(ReportTypeEnum.CCD.getType());
                    materialProduceReportService.editReportLockStatus(materialProduceReportEntity);
                    result.add("序列号"+ccdPictureReq.getMaterialProductionCode()+"已锁定");
                }else{
                    //判断是否发货
                    ShippingLabelEntity labelEntity = shippingLabelRepository.geOneByFactoryCode(entity.getPackageCode());
                    if(labelEntity==null){
                        //未发货
                        //return Response.ok("已包装，箱号"+entity.getPackageCode());
                        result.add("序列号"+ccdPictureReq.getMaterialProductionCode()+"已包装，箱号"+entity.getPackageCode());
                    }else{
                        result.add("序列号"+ccdPictureReq.getMaterialProductionCode()+"已发货，箱号"+labelEntity.getFactoryCode()+",客户："+labelEntity.getCustomId());
                        //return Response.ok("已发货，箱号"+labelEntity.getFactoryCode()+",客户："+labelEntity.getCustomId());
                    }
                }
            }
        }
        tCcdPictureService.updateBatchById(updateCcdPicture);
        tCcdPictureService.saveBatch(addCcdPicture);
        if(result.length()>0){
            return Response.ok(result.toString());
        }
        return Response.ok("判断成功");
    }

    /**
     * 根据图片路径获取路径下所有图片信息
     * @param path
     * @return
     */
    @GetMapping("/getCcdPicturesByPath")
    @ApiOperation(value = "根据图片路径获取路径下所有图片信息")
    public Response<CcdPictureOutInfo> getCcdPicturesByPath(@RequestParam("path") String path){
        CcdPictureOutInfo out = new CcdPictureOutInfo();
        List<TCcdPicture> list = tCcdPictureService.list(new LambdaQueryWrapper<TCcdPicture>().eq(TCcdPicture::getPath, path));
        if(!CollectionUtils.isEmpty(list)){
            out.setList(list.stream().map(TCcdPicture::getName).collect(Collectors.toList()));
            out.setTotal(list.size());
        }
        return Response.ok(out);
    }

    /**
     * 根据包装箱号查找图片并迁移到指定文件夹
     */
    @GetMapping("/getCcdPicturesByPackageCode")
    @ApiOperation(value = "根据包装箱号查找图片并迁移到指定文件夹")
    public Response<String> getCcdPicturesByPackageCode(@RequestParam("packageCode") String packageCode){
        String fmTaskId = UuidHelper.getSimpleUuid();
        Long total = materialProductService.countByPackageCode(packageCode);
        Assert.isTrue(total>0, BoxNumberManageResponseCode.BOX_NUMBER_NOT_EXISTED,packageCode);
        fmExportFeign.createCopyFeign("file/rejudge/"+packageCode,total.intValue(),new Date(),fmTaskId);

        // 创建一个手动配置的线程池
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                1,
                1,
                0L,
                TimeUnit.MILLISECONDS,
                new LinkedBlockingQueue<>(),
                new ThreadFactoryBuilder().setNameFormat("my-thread-%d").build(),
                new ThreadPoolExecutor.AbortPolicy()
        );
        CompletableFuture<Void> future = CompletableFuture.supplyAsync(() -> {
            String newObjectName="rejudge/"+packageCode+"/";
            List<String> list = materialProductService.queryMaterialCodeByPackageCode(packageCode);
            // 根据包装箱号查询所有序列号
            List<MaterialProduceReportDO> doList = materialProduceReportService.queryListByMaterialCodes(list);
            int count = 0;
            try {
                for (MaterialProduceReportDO doObj : doList) {
                    if (StringUtils.isNotBlank(doObj.getExtraInfo())) {
                        List<CCDImageDataEntity> imageDataEntities = JSON.parseArray(doObj.getExtraInfo(), CCDImageDataEntity.class);
                        for (CCDImageDataEntity imageData : imageDataEntities) {
                            String oldObjectName = imageData.getFileAddress().replace("file/", "");
                            try{
                                //minioClient24.statObject(StatObjectArgs.builder().bucket("file").object(oldObjectName).build());
                                minioClient24.copyObject(
                                        CopyObjectArgs.builder().source(CopySource.builder().bucket("file").object(oldObjectName).build()).bucket("file").object(newObjectName + StringUtils.substringAfterLast(imageData.getFileAddress(), "/")).build()
                                );
                            }catch  (ErrorResponseException e) {
                                count++;
                                if (e.errorResponse().code().equals("NoSuchKey")) {
                                   log.error("File does not exist: " + oldObjectName);
                                } else {
                                    // 处理其他异常
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                }
                return "Success-"+count;
            } catch (InsufficientDataException | InternalException |
                    InvalidKeyException
                    | InvalidResponseException | IOException | NoSuchAlgorithmException |
                    ServerException | XmlParserException e) {
                e.printStackTrace();
                return "Failed-"+count;
            }
        }, executor).thenAccept(result -> {
            // 根据 fmTaskId 更新任务状态
            updateTaskStatus(fmTaskId, result,total.intValue());
        });
        executor.shutdown();
        return Response.ok(fmTaskId);
    }

    private void updateTaskStatus(String fmTaskId, String result,int total) {
        // 这里是更新任务状态的具体逻辑，根据 result 进行不同的操作
        if(result.contains("Success")){
            fmExportFeign.updateFmFeign(fmTaskId, FmTaskStatusEnum.COMPLETE.getStatus(),total,Integer.parseInt(result.split("-")[1]));
        }else{
            fmExportFeign.updateFmFeign(fmTaskId, FmTaskStatusEnum.ERROR.getStatus(),total,Integer.parseInt(result.split("-")[1]));
        }
    }
}
