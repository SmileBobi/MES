package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.PackageMaterialCheckAddReq;
import cn.com.pinai.center.bean.api.req.PackageMaterialCheckEditReq;
import cn.com.pinai.center.bean.api.req.PackageMaterialCheckPageQueryReq;
import cn.com.pinai.center.bean.api.resp.PackageMaterialCheckOutInfo;
import cn.com.pinai.center.bean.dataobject.PackageMaterialCheckDO;
import cn.com.pinai.center.bean.entity.PackageMaterialCheckEntity;
import cn.com.pinai.center.bean.entity.PackageMaterialCheckQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PackageMaterialCheckConverter
        extends EntityDoConverter<PackageMaterialCheckEntity, PackageMaterialCheckDO>,
        EntityOutConverter<PackageMaterialCheckEntity, PackageMaterialCheckOutInfo> {

    PackageMaterialCheckEntity packageMaterialCheckAddToEntity(PackageMaterialCheckAddReq packageMaterialCheckAddReq);

    PackageMaterialCheckEntity packageMaterialCheckEditToEntity(PackageMaterialCheckEditReq packageMaterialCheckEditReq);

    PackageMaterialCheckQueryEntity packageMaterialCheckQueryToEntity(PackageMaterialCheckPageQueryReq packageMaterialCheckPageQueryReq);

}
