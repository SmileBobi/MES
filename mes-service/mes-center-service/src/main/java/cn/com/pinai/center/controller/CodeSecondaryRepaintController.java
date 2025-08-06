package cn.com.pinai.center.controller;


import cn.com.pinai.center.service.CodeRepaintService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportCodeSecondaryRepaint;
import cn.com.pinai.user.feign.ExcelImportCodeSecondaryRepaintFeign;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
* <p>
* 序列号二次重绘 前端控制器
* </p>
*
* @author pinai
* @since 2024-10-31 14:42:55
*/
@RestController
@RequestMapping("/center/codeSecondaryRepaint")
@Api(tags = "喷码二次重绘")
public class CodeSecondaryRepaintController implements ExcelImportCodeSecondaryRepaintFeign {

    @Resource
    private CodeRepaintService codeRepaintService;

    @Override
    public Response importSingleData(ExcelImportCodeSecondaryRepaint data) {
        return codeRepaintService.updateRepaintSign(data.getMaterialProductionCode());
    }
}