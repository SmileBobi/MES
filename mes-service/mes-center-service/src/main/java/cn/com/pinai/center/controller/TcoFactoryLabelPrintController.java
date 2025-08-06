package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.TcoFactoryLabelPrintAddReq;
import cn.com.pinai.center.bean.api.req.TcoFactoryLabelPrintQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoFactoryLabelPrintOutInfo;
import cn.com.pinai.center.bean.entity.TcoFactoryLabelPrintEntity;
import cn.com.pinai.center.bean.entity.TcoFactoryLabelPrintQueryEntity;
import cn.com.pinai.center.converter.TcoFactoryLabelPrintConverter;
import cn.com.pinai.center.service.TcoFactoryLabelPrintServiceI;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.constraints.NotBlank;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * TCO厂内标签打印
 *
 * @author ljzhong
 * @date 2023/02/01
 */
@RestController
@RequestMapping(value = "tcoFactoryLabelPrint")
@Slf4j
@Api(tags = "TCO标签打印管理")
public class TcoFactoryLabelPrintController {

    @Resource
    private TcoFactoryLabelPrintServiceI tcoFactoryLabelPrintServiceI;
    @Resource
    private TcoFactoryLabelPrintConverter tcoFactoryLabelPrintConverter;

    @PostMapping(value = "add")
    @LogAnnotation
    @ApiOperation(value = "添加")
    public Response add(@Validated @RequestBody TcoFactoryLabelPrintAddReq req) throws ParseException {
        TcoFactoryLabelPrintEntity entity = tcoFactoryLabelPrintConverter.addReqToTcoFactoryLabelPrint(req);
        tcoFactoryLabelPrintServiceI.add(entity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    public Response<Boolean> edit(@RequestParam("packageCode") String packageCode) {
        return Response.ok(tcoFactoryLabelPrintServiceI.delete(packageCode));
    }

    @PostMapping(value = "pageQuery")
    public Response<PageResult<TcoFactoryLabelPrintOutInfo>> pageQuery(@Validated @RequestBody TcoFactoryLabelPrintQueryReq req) {
        TcoFactoryLabelPrintQueryEntity entity = tcoFactoryLabelPrintConverter.tcoFactoryLabelPrintQueryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        PageResult<TcoFactoryLabelPrintEntity> pageResult = tcoFactoryLabelPrintServiceI.pageQuery(entity, pageQueryEntity);
        PageResult<TcoFactoryLabelPrintOutInfo> page = tcoFactoryLabelPrintConverter.pageEntityToPageOut(pageResult);
        return Response.ok(page);
    }

    @ApiOperation(value = "获取下一个包装箱号")
    @PostMapping(value = "getNextPackageCode")
    public Response<String> getNextPackageCode(@RequestParam("printTime") @NotBlank(message = "时间不能为空") String printTime, @RequestParam("factoryMaterialCode") @NotBlank(message = "厂内料号不能为空") String factoryMaterialCode, @RequestParam("productionLine") @NotBlank(message = "线别不能为空") String productionLine, @RequestParam("dc") @NotBlank(message = "dc不能为空") String dc, @RequestParam("count") @NotBlank(message = "线别不能为空") Integer count) {
        return Response.ok(tcoFactoryLabelPrintServiceI.getNextPackageCode(StrToDate(printTime), factoryMaterialCode, productionLine, dc, count));
    }

    @ApiOperation(value = "获取TCO标签信息")
    @PostMapping(value = "geOneByFactoryCode")
    public Response<TcoFactoryLabelPrintEntity> geOneByFactoryCode( @RequestParam("factoryCode") @NotBlank(message = "厂内料号不能为空") String factoryCode) {
        return Response.ok(tcoFactoryLabelPrintServiceI.geOneByFactoryCode(factoryCode));
    }

    /**
     * 字符串转换成日期
     *
     * @param str
     * @return date
     */
    public Date StrToDate(String str) {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        Date date = null;
        try {
            date = format.parse(str);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return date;
    }
}
