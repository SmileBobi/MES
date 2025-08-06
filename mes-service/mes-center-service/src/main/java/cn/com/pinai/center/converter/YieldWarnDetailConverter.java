package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.dataobject.YieldWarnDetailDo;
import cn.com.pinai.center.bean.entity.YieldWarnDetailEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import org.mapstruct.Mapper;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2023/2/8 15:58
 */
@Mapper(componentModel = "spring")
public interface YieldWarnDetailConverter extends EntityDoConverter<YieldWarnDetailEntity, YieldWarnDetailDo> {
}
