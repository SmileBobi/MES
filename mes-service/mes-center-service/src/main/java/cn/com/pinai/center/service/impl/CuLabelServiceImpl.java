package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.CuLabelEntity;
import cn.com.pinai.center.bean.entity.CuLabelQueryEntity;
import cn.com.pinai.center.repository.CuLabelRepository;
import cn.com.pinai.center.service.CuLabelService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
* <p>
* cu标签 服务实现类
* </p>
*
* @author pinai
* @since 2024-07-18 14:16:38
*/
@Service
public class CuLabelServiceImpl implements CuLabelService {

    @Resource
    private CuLabelRepository cuLabelRepository;

    @Override
    public void add(CuLabelEntity cuLabelEntity) {
        // TODO:校验重复、生成序列号
        cuLabelRepository.add(cuLabelEntity);
    }

    @Override
    public void edit(CuLabelEntity cuLabelEntity) {
        cuLabelRepository.edit(cuLabelEntity);
    }

    @Override
    public PageResult<CuLabelEntity> pageQuery(CuLabelQueryEntity cuLabelQueryEntity, PageQueryEntity
    pageQueryEntity) {
        return cuLabelRepository.pageQuery(cuLabelQueryEntity, pageQueryEntity);
    }

}