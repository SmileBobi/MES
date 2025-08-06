package cn.com.pinai.user.controller;

import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.user.api.excel.ExcelImportTest;
import cn.com.pinai.user.api.req.ExcelExportTestPageQuery;
import cn.com.pinai.user.api.resp.ExcelExportTest;
import cn.com.pinai.user.feign.ExcelTestFeign;
import cn.hutool.core.util.RandomUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(value = "/user")
@Slf4j
public class ExcelImportTestController implements ExcelTestFeign {

    @Override
    public Response importSingleData(ExcelImportTest data) {
        return Response.fail(CommonResponseCode.DB_FAILURE);
    }

    @Override
    public Response<PageResult<ExcelExportTest>> pageQuery(ExcelExportTestPageQuery param) {
        log.info("测试查询参数 : {}", param);
        int total = RandomUtil.randomInt(300, 60000);
        long pageSize = param.getPageSize();
        List<ExcelExportTest> list = new ArrayList<>();
        for (int i = 0; i < pageSize; i++) {
            ExcelExportTest excelExportTest = new ExcelExportTest();
            excelExportTest.setId(RandomUtil.randomString(8));
            excelExportTest.setDate(RandomUtil.randomDay(-100, 100).toJdkDate());
            excelExportTest.setName(RandomUtil.randomString(12));
            excelExportTest.setIntValue(RandomUtil.randomInt());
            excelExportTest.setIgnoreField(RandomUtil.randomString(6));
            list.add(excelExportTest);
        }
        return Response.ok(new PageResult<>(total, list));
    }

    @Override
    public Response<List<ExcelExportTest>> queryList(ExcelExportTestPageQuery param) {
        log.info("测试查询参数 : {}", param);
        int total = RandomUtil.randomInt(300, 60000);
        long pageSize = param.getPageSize();
        List<ExcelExportTest> list = new ArrayList<>();
        for (int i = 0; i < pageSize; i++) {
            ExcelExportTest excelExportTest = new ExcelExportTest();
            excelExportTest.setId(RandomUtil.randomString(8));
            excelExportTest.setDate(RandomUtil.randomDay(-100, 100).toJdkDate());
            excelExportTest.setName(RandomUtil.randomString(12));
            excelExportTest.setIntValue(RandomUtil.randomInt());
            excelExportTest.setIgnoreField(RandomUtil.randomString(6));
            list.add(excelExportTest);
        }
        return Response.ok(list);
    }
}
