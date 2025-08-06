package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.PreProcessOrderRelationDelReq;
import cn.com.pinai.center.bean.api.resp.PreProcessOrderRelationOutput;
import cn.com.pinai.center.bean.entity.PreProcessOrderRelationEntity;
import cn.com.pinai.center.bean.entity.PreProcessOrderRelationImportEntity;
import cn.com.pinai.center.bean.entity.PreProcessOrderRelationQueryEntity;
import cn.com.pinai.center.converter.PreProcessOrderRelationConverter;
import cn.com.pinai.center.repository.PreProcessOrderRelationRepository;
import cn.com.pinai.center.service.PreProcessOrderRelationService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.ImportTypeEnum;
import cn.com.pinai.service.relation.InjectRelation;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
* <p>
* cu标签 服务实现类
* </p>
*
* @author pinai
* @since 2024-07-18 14:16:38
*/
@Service
public class PreProcessOrderRelationServiceImpl implements PreProcessOrderRelationService {

    @Resource
    private PreProcessOrderRelationRepository preProcessOrderRelationRepository;

    @Resource
    private PreProcessOrderRelationConverter preProcessOrderRelationConverter;

    @Override
    public void add(PreProcessOrderRelationEntity preProcessOrderRelationEntity) {
        // TODO:校验重复、生成序列号
        preProcessOrderRelationRepository.add(preProcessOrderRelationEntity);
    }



    @Override
    public PageResult<PreProcessOrderRelationEntity> pageQuery(PreProcessOrderRelationQueryEntity preProcessOrderRelationQueryEntity, PageQueryEntity
    pageQueryEntity) {
        PageResult<PreProcessOrderRelationEntity> data = preProcessOrderRelationRepository.pageQuery(preProcessOrderRelationQueryEntity, pageQueryEntity);
        InjectRelation.inject(data);
        return data;
    }

    @Override
    public Response importSave(PreProcessOrderRelationImportEntity entity) {
        Integer importType = entity.getImportType();
        PreProcessOrderRelationEntity preProcessOrderRelationEntity = preProcessOrderRelationConverter.importDataEntityToEntity(entity);

        //追加：存在原数据直接略过、不存在直接添加
        if (importType.equals(ImportTypeEnum.APPEND.getType())) {
                 preProcessOrderRelationRepository.add(preProcessOrderRelationEntity);
        }
        return Response.OK_VOID;
    }

    @Override
    public List<PreProcessOrderRelationEntity> listQuery(PreProcessOrderRelationQueryEntity preProcessOrderRelationQueryEntity) {
        List<PreProcessOrderRelationEntity> data = preProcessOrderRelationRepository.list(preProcessOrderRelationQueryEntity);
        InjectRelation.inject(data);
        return data;
    }

    @Override
    public List<PreProcessOrderRelationOutput> listByOrderIds(List<String> orderIds) {
        return preProcessOrderRelationRepository.listByOrderIds(orderIds);
    }

    @Override
    public void delete(PreProcessOrderRelationDelReq preProcessOrderRelationDelReq) {
        preProcessOrderRelationRepository.delete(preProcessOrderRelationDelReq);
    }
}