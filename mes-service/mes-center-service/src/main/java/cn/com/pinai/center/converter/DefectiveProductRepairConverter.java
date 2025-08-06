package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.DefectiveProductRepairAddReq;
import cn.com.pinai.center.bean.api.req.DefectiveProductRepairPageQueryReq;
import cn.com.pinai.center.bean.api.resp.DefectiveProductRepairOutInfo;
import cn.com.pinai.center.bean.dataobject.DefectiveProductRepairDO;
import cn.com.pinai.center.bean.entity.DefectiveProductRepairEntity;
import cn.com.pinai.center.bean.entity.DefectiveProductRepairQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DefectiveProductRepairConverter extends EntityDoConverter<DefectiveProductRepairEntity, DefectiveProductRepairDO>, EntityOutConverter<DefectiveProductRepairEntity, DefectiveProductRepairOutInfo> {

    DefectiveProductRepairEntity defectiveProductRepairAddToEntity(DefectiveProductRepairAddReq defectiveProductRepairAddReq);

    DefectiveProductRepairQueryEntity defectiveProductRepairQueryToEntity(DefectiveProductRepairPageQueryReq DefectiveProductRepairPageQueryReq);

}
