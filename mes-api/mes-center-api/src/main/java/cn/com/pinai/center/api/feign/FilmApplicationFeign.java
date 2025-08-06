package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.FilmApplicationPageQueryReq;
import cn.com.pinai.center.bean.api.resp.FilmApplicationOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "FilmApplicationFeign")
public interface FilmApplicationFeign extends FmExportApi<FilmApplicationOutInfo, FilmApplicationPageQueryReq> {


}
