package cn.com.pinai.center.converter;

import cn.com.pinai.center.bean.api.req.TcoGaugeMachineAddReq;
import cn.com.pinai.center.bean.api.req.TcoGaugeMachinePageQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoGaugeMachineOutInfo;
import cn.com.pinai.center.bean.dataobject.TcoGaugeMachineDO;
import cn.com.pinai.center.bean.entity.TcoGaugeMachineEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeMachineQueryEntity;
import cn.com.pinai.service.converter.EntityDoConverter;
import cn.com.pinai.service.converter.EntityOutConverter;
import cn.com.pinai.user.api.excel.ExcelImportTcoGaugeMachine;
import org.mapstruct.Mapper;

/**
 * @description TCO治具与机种关联转换器接口
 * @date 2024/11/18
 * author ljz
 */
@Mapper(componentModel = "spring")
public interface TcoGaugeMachineConverter extends EntityDoConverter<TcoGaugeMachineEntity, TcoGaugeMachineDO>, EntityOutConverter<TcoGaugeMachineEntity, TcoGaugeMachineOutInfo> {
    TcoGaugeMachineEntity reqToEntity(TcoGaugeMachineAddReq addReq);

    TcoGaugeMachineQueryEntity queryToEntity(TcoGaugeMachinePageQueryReq queryReq);

    TcoGaugeMachineEntity excelToEntity(ExcelImportTcoGaugeMachine data);
}
