package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.PackageTransferAddReq;
import cn.com.pinai.center.bean.api.req.PackageTransferEditReq;
import cn.com.pinai.center.bean.api.req.PackageTransferPageQueryReq;
import cn.com.pinai.center.bean.api.resp.PackageReportExpandOutInfo;
import cn.com.pinai.center.bean.api.resp.PackageTransferOutput;
import cn.com.pinai.center.bean.dataobject.PackageTransferDO;
import cn.com.pinai.center.bean.entity.PackageReportExpandEntity;
import cn.com.pinai.center.bean.entity.PackageTransferEntity;
import cn.com.pinai.center.bean.entity.PackageTransferQueryEntity;
import cn.com.pinai.service.converter.BatchConverter;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PackageTransferConverter extends BatchConverter, EntityDoConverter<PackageTransferEntity, PackageTransferDO>, EntityOutConverter<PackageTransferEntity, PackageTransferOutput> {

    PackageTransferEntity packageTransferDOAddToEntity(PackageTransferAddReq packageTransferAddReq);

    PackageTransferEntity packageTransferDOEditToEntity(PackageTransferEditReq packageTransferEditReq);

    PackageTransferQueryEntity packageTransferDOQueryToEntity(PackageTransferPageQueryReq packageTransferPageQueryReq);

    PackageReportExpandOutInfo reportExpandEntityToOutPut(PackageReportExpandEntity reportExpandEntity);

}