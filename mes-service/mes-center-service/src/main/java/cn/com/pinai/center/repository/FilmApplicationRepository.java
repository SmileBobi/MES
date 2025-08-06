package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.FilmApplicationEntity;
import cn.com.pinai.center.bean.entity.FilmApplicationQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface FilmApplicationRepository {

    boolean add(FilmApplicationEntity filmApplicationEntity);

    boolean addBatch(List<FilmApplicationEntity> list);

    boolean edit(FilmApplicationEntity filmApplicationEntity);

    boolean delete(String id);

    PageResult<FilmApplicationEntity> pageQuery(FilmApplicationQueryEntity filmApplicationQueryEntity, PageQueryEntity pageQueryEntity);

    FilmApplicationEntity getOneByTurnoverLabel(String turnoverLabel);

    List<FilmApplicationEntity> listByConditions(String orderId, String materialCode);

    boolean updateUseCount(FilmApplicationEntity filmApplicationEntity);

    List<FilmApplicationEntity> listQuery(FilmApplicationQueryEntity filmApplicationQueryEntity);

    List<FilmApplicationEntity> listByOrderId(String orderId);
}
