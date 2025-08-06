package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.FilmApplicationAddReq;
import cn.com.pinai.center.bean.api.req.FilmApplicationPageQueryReq;
import cn.com.pinai.center.bean.api.resp.FilmApplicationOutInfo;
import cn.com.pinai.center.bean.dataobject.FilmApplicationDO;
import cn.com.pinai.center.bean.entity.FilmApplicationEntity;
import cn.com.pinai.center.bean.entity.FilmApplicationQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FilmApplicationConverter extends EntityDoConverter<FilmApplicationEntity, FilmApplicationDO>, EntityOutConverter<FilmApplicationEntity, FilmApplicationOutInfo> {

    FilmApplicationEntity filmApplicationAddToEntity(FilmApplicationAddReq filmApplicationAddReq);

    FilmApplicationQueryEntity filmApplicationQueryToEntity(FilmApplicationPageQueryReq filmApplicationPageQueryReq);

}
