package cn.com.pinai.fm.converter;

import cn.com.pinai.fm.bean.api.resp.UploadAcceptFileOutput;
import cn.com.pinai.fm.bean.dataobject.UploadAcceptFileDO;
import cn.com.pinai.fm.bean.entity.UploadAcceptFileEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UploadAcceptFileConverter extends EntityOutConverter<UploadAcceptFileEntity, UploadAcceptFileOutput>,
        EntityDoConverter<UploadAcceptFileEntity, UploadAcceptFileDO> {
}
