package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.PictureDataQueryReq;
import cn.com.pinai.center.bean.api.req.PictureDataReq;
import cn.com.pinai.center.bean.dataobject.TPictureData;
import cn.com.pinai.center.service.ITPictureDataService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;


/**
 * 【请填写功能名称】
 * 
 * @author pinai
 * @date 2025-07-14
 */
@Api(tags= "图片留存接口")
@RestController
@RequestMapping("/open/pictureData")
public class TPictureDataController
{

    @Resource
    private ITPictureDataService tPictureDataService;

    @PostMapping("/save")
    @ApiOperation(value = "新增")
    @LogAnnotation
    public Response<String> save(@RequestBody  PictureDataReq pictureDataReq)
    {
        TPictureData tPictureData = new TPictureData();
        tPictureData.setImageUrl(pictureDataReq.getImageUrl());
        tPictureData.setPlanNum(pictureDataReq.getPlanNum());
        tPictureData.setFinishNum(pictureDataReq.getFinishNum());
        tPictureData.setExtraInfo(pictureDataReq.getExtraInfo());
        tPictureDataService.save(tPictureData);
        return Response.ok("保存成功");
    }

    @PostMapping("/list")
    public Response<PageResult<TPictureData>> list(@RequestBody  PictureDataQueryReq pictureDataQueryReq)
    {
        PageQueryEntity pageQueryEntity = new PageQueryEntity(pictureDataQueryReq.getPageIndex(), pictureDataQueryReq.getPageSize());
        PageResult<TPictureData> pageResult = tPictureDataService.queryByDate(pictureDataQueryReq,pageQueryEntity);
        return Response.ok(pageResult);
    }
}
