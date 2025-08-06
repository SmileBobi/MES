package cn.com.pinai.fm.converter;

import cn.com.pinai.fm.bean.api.resp.UploadFileOutput;
import cn.com.pinai.fm.bean.api.resp.UploadGaugeFileOutput;
import cn.com.pinai.fm.bean.dataobject.UploadFileDO;
import cn.com.pinai.fm.bean.dataobject.UploadGaugeFileDO;
import cn.com.pinai.fm.bean.entity.UploadFileEntity;
import cn.com.pinai.fm.bean.entity.UploadGaugeFileEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UploadGaugeFileConverter extends EntityOutConverter<UploadGaugeFileEntity, UploadGaugeFileOutput>,
        EntityDoConverter<UploadGaugeFileEntity, UploadGaugeFileDO> {
}
