package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.MaterialBillAddReq;
import cn.com.pinai.center.bean.api.req.MaterialBillEditReq;
import cn.com.pinai.center.bean.api.req.MaterialBillPageQueryReq;
import cn.com.pinai.center.bean.api.resp.MaterialBillOutput;
import cn.com.pinai.center.bean.api.resp.MaterialBillQueryOutput;
import cn.com.pinai.center.bean.dataobject.MaterialBillDO;
import cn.com.pinai.center.bean.entity.MaterialBillEntity;
import cn.com.pinai.center.bean.entity.MaterialBillQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.excel.ExcelImportMaterialBill;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MaterialBillConverter extends EntityDoConverter<MaterialBillEntity, MaterialBillDO>,
        EntityOutConverter<MaterialBillEntity, MaterialBillOutput> {

    MaterialBillEntity materialBillDOAddToEntity(MaterialBillAddReq materialBillAddReq);

    MaterialBillEntity materialBillDOEditToEntity(MaterialBillEditReq materialBillEditReq);

    MaterialBillQueryEntity materialBillDOQueryToEntity(MaterialBillPageQueryReq materialBillPageQueryReq);

    MaterialBillEntity importDataToEntity(ExcelImportMaterialBill data);

    List<MaterialBillQueryOutput> entitiesToQueryOutList(List<MaterialBillEntity> byMaterialCode);
}