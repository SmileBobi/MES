package cn.com.pinai.fm.converter;

import cn.com.pinai.fm.bean.api.resp.UploadEngineerFileOutput;
import cn.com.pinai.fm.bean.dataobject.UploadEngineerFileDO;
import cn.com.pinai.fm.bean.entity.UploadEngineerFileEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UploadEngineerFileConverter extends EntityOutConverter<UploadEngineerFileEntity, UploadEngineerFileOutput>,
        EntityDoConverter<UploadEngineerFileEntity, UploadEngineerFileDO> {
}
