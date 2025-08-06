package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.CuRecordsFeign;
import cn.com.pinai.center.bean.api.req.CuRecordsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.CuRecordsOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.CU_EXPORT)
public class CuRecordsExcelExportHandler implements ExcelExportHandler<CuRecordsOutInfo, CuRecordsPageQueryReq> {

    @Resource
    private CuRecordsFeign cuRecordsFeign;

    @Override
    public Class<CuRecordsOutInfo> getHeadClass() {
        return CuRecordsOutInfo.class;
    }

    @Override
    public Class<CuRecordsPageQueryReq> getParamClass() {
        return CuRecordsPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "冲Cu列表";
    }

    @Override
    public FmExportApi<CuRecordsOutInfo, CuRecordsPageQueryReq> getExportApi() {
        return cuRecordsFeign;
    }
}
