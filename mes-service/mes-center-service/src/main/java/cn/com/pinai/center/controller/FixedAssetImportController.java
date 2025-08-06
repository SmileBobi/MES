package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.entity.FixedAssetEntity;
import cn.com.pinai.center.converter.FixedAssetConverter;
import cn.com.pinai.center.service.FixedAssetService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportFixedAsset;
import cn.com.pinai.user.feign.ExcelImportFixedAssetFeign;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.time.LocalDate;

/**
* <p>
* 固定资产表 前端控制器
* </p>
*
* @author pinai
* @since 2023-12-26 16:19:01
*/
@RestController
// TODO:定义requestMapping
@RequestMapping("/center/fixedAsset")
// TODO:定义API
@Api(tags = "固定资产卡片导入")
public class FixedAssetImportController implements ExcelImportFixedAssetFeign {

    @Resource
    private FixedAssetService fixedAssetService;
    @Resource
    private FixedAssetConverter fixedAssetConverter;

    @Override
    public Response importSingleData(ExcelImportFixedAsset data) {
        FixedAssetEntity entity =  fixedAssetConverter.importDataToEntity(data);
        entity.setCreateUser(data.getUserId());
        entity.setUpdateUser(data.getUserId());
        return fixedAssetService.importSave(entity,data.getImportType());
    }
}