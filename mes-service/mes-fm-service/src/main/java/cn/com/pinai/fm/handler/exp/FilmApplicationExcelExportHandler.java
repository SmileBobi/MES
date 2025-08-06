package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.FilmApplicationFeign;
import cn.com.pinai.center.bean.api.req.FilmApplicationPageQueryReq;
import cn.com.pinai.center.bean.api.resp.FilmApplicationOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.FILM_APPLICATION_EXPORT)
public class FilmApplicationExcelExportHandler implements ExcelExportHandler<FilmApplicationOutInfo, FilmApplicationPageQueryReq> {

    @Resource
    private FilmApplicationFeign filmApplicationFeign;

    @Override
    public Class<FilmApplicationOutInfo> getHeadClass() {
        return FilmApplicationOutInfo.class;
    }

    @Override
    public Class<FilmApplicationPageQueryReq> getParamClass() {
        return FilmApplicationPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "贴膜列表";
    }

    @Override
    public FmExportApi<FilmApplicationOutInfo, FilmApplicationPageQueryReq> getExportApi() {
        return filmApplicationFeign;
    }
}
