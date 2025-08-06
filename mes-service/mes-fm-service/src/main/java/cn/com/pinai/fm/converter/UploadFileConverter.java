package cn.com.pinai.fm.converter;

import cn.com.pinai.fm.bean.api.resp.UploadFileOutput;
import cn.com.pinai.fm.bean.dataobject.UploadFileDO;
import cn.com.pinai.fm.bean.entity.UploadFileEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UploadFileConverter extends EntityOutConverter<UploadFileEntity, UploadFileOutput>,
        EntityDoConverter<UploadFileEntity, UploadFileDO> {
}
