package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.FilmApplicationAddReq;
import cn.com.pinai.center.bean.api.req.FilmApplicationCheckReq;
import cn.com.pinai.center.bean.entity.FilmApplicationEntity;
import cn.com.pinai.center.bean.entity.FilmApplicationLabelReturnEntity;
import cn.com.pinai.center.bean.entity.FilmApplicationQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface FilmApplicationService {

    FilmApplicationLabelReturnEntity labelPrint(FilmApplicationAddReq req);

    boolean delete(String id);

    PageResult<FilmApplicationEntity> pageQuery(FilmApplicationQueryEntity filmApplicationQueryEntity, PageQueryEntity pageQuery);

    Long checkCu(FilmApplicationCheckReq checkReq);

    Long checkPi(FilmApplicationCheckReq checkReq);

    List<FilmApplicationEntity> listQuery(FilmApplicationQueryEntity filmApplicationQueryEntity);
}
