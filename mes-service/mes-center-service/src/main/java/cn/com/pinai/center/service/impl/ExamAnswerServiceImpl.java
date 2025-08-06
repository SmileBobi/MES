
package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.ExamQuestionAnswerReq;
import cn.com.pinai.center.bean.entity.ExamAnswerEntity;
import cn.com.pinai.center.bean.entity.ExamAnswerQueryEntity;
import cn.com.pinai.center.repository.ExamAnswerRepository;
import cn.com.pinai.center.service.ExamAnswerService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 员工答题service接口实现类
 */

@Service
public class ExamAnswerServiceImpl implements ExamAnswerService {

    @Resource
    private ExamAnswerRepository repository;
    @Resource
    private UserFeign userFeign;

    @Override
    public boolean add(ExamAnswerEntity entity) {
        return repository.add(entity);
    }

    @Override
    public boolean edit(ExamQuestionAnswerReq req, ExamAnswerEntity entity) {
        return repository.edit(req, entity);
    }

    @Override
    public boolean delete(String id) {
        return repository.delete(id);
    }

    @Override
    public PageResult<ExamAnswerEntity> pageQuery(ExamAnswerQueryEntity queryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(queryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), queryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                queryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<ExamAnswerEntity> pageResult = repository.pageQuery(queryEntity, pageQuery);
        InjectRelation.inject(pageResult);
        return pageResult;
    }
}
