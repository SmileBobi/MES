
package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.ExamPaperAddReq;
import cn.com.pinai.center.bean.api.req.ExamPaperEditReq;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.UserExamResponseCode;
import cn.com.pinai.center.converter.ExamPaperConverter;
import cn.com.pinai.center.repository.*;
import cn.com.pinai.center.service.ExamPaperService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ExamPaperStatusEnum;
import cn.com.pinai.core.constant.ExamStatusEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.bean.entity.UserEntity;
import cn.com.pinai.user.feign.UserFeign;
import cn.com.pinai.user.repository.UserRepository;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author ljz
 * @date 2024/10/11
 * @description 试卷service接口实现类
 */

@Service
public class ExamPaperServiceImpl implements ExamPaperService {

    @Resource
    private ExamPaperRepository repository;
    @Resource
    private ExamQuestionBankRepository questionBankRepository;
    @Resource
    private ExamPaperQuestionRepository paperQuestionRepository;
    @Resource
    private ExamUserRepository examUserRepository;
    @Resource
    private ExamUserScoreRepository userScoreRepository;
    @Resource
    private ExamAnswerRepository examAnswerRepository;
    @Resource
    private ExamPaperConverter converter;
    @Resource
    private UserFeign userFeign;
    @Resource
    private IdGenerator idGenerator;
    @Resource
    private UserRepository userRepository;

    @Override
    public boolean add(ExamPaperAddReq req) {
        // 检查试卷名称是否重复
        ExamPaperEntity oldEntity = repository.getOneByPaperNameExcludePaperId(req.getPaperName(), null);
        Assert.isNull(oldEntity, UserExamResponseCode.PAPER_NAME_NAME_EXIST, req.getPaperName());

        // 如果score大于100分，抛出异常
        Double score = 0D;
        for (ExamPaperConfigurationEntity paperConfiguration : req.getPaperConfigurations()) {
            score += paperConfiguration.getQuestionScore();
        }
        Assert.isFalse(BigDecimal.valueOf(score).compareTo(new BigDecimal(100.00)) > 0, UserExamResponseCode.PAPER_SCORE_MORE_THAN_100, score);

        ExamPaperEntity entity = converter.addToEntity(req);
        entity.setPaperId(idGenerator.getExamPaperId());
        if (CollectionUtil.isNotEmpty(req.getPaperConfigurations())) {
            // 试卷配置
            entity.setPaperConfig(JSON.toJSONString(req.getPaperConfigurations()));
            // 试卷总题数
            entity.setQuestionCount(req.getPaperConfigurations().stream().mapToInt(e -> e.getQuestionCount()).sum());
            // 试卷抽取题目
            this.paperSelectQuestion(entity, req.getPaperConfigurations(), Boolean.FALSE);
        }
        return repository.add(entity);
    }

    @Override
    public boolean edit(ExamPaperEditReq req) {
        // 检查试卷是否存在
        ExamPaperEntity oldEntity = repository.getOneByPaperId(req.getPaperId());
        Assert.notNull(oldEntity, UserExamResponseCode.PAPER_NOT_EXIST, req.getPaperId());
        // 只有已创建状态下的试卷允许编辑
        Assert.isTrue(ExamPaperStatusEnum.CREATED.getStatus().equals(oldEntity.getStatus()), UserExamResponseCode.PAPER_NOT_EDIT, ExamPaperStatusEnum.getDescByStatus(oldEntity.getStatus()));
        // 检查试卷名称是否重复
        oldEntity = repository.getOneByPaperNameExcludePaperId(req.getPaperName(), req.getPaperId());
        Assert.isNull(oldEntity, UserExamResponseCode.PAPER_NAME_NAME_EXIST, req.getPaperName());
        ExamPaperEntity entity = converter.editToEntity(req);
        if (CollectionUtil.isNotEmpty(req.getPaperConfigurations())) {
            // 试卷配置
            entity.setPaperConfig(JSON.toJSONString(req.getPaperConfigurations()));
            // 试卷总题数
            entity.setQuestionCount(req.getPaperConfigurations().stream().mapToInt(e -> e.getQuestionCount()).sum());
            // 试卷抽取题目
            this.paperSelectQuestion(entity, req.getPaperConfigurations(), Boolean.TRUE);
        }
        return repository.edit(entity);
    }

    /**
     * 试卷随机抽取题目
     *
     * @param entity
     * @param paperConfigurations
     */
    private void paperSelectQuestion(ExamPaperEntity entity, List<ExamPaperConfigurationEntity> paperConfigurations, Boolean isEdit) {
        if (CollectionUtil.isNotEmpty(paperConfigurations)) {
            if (isEdit) {
                // 先删除旧题目
                paperQuestionRepository.deleteByPaperId(entity.getPaperId());
            }
            paperConfigurations.forEach(e -> {
                List<ExamPaperQuestionEntity> paperQuestionList = new ArrayList<>();
                // 抽取题目
                List<String> questionIds = questionBankRepository.selectQuestionByConditions(e.getQuestionType(), e.getScopeId(), e.getMachineTypeName(), e.getQuestionCount());
                if (CollectionUtil.isNotEmpty(questionIds)) {
                    paperQuestionList.addAll(questionIds.stream().map(question -> {
                        ExamPaperQuestionEntity paperQuestionEntity = new ExamPaperQuestionEntity();
                        paperQuestionEntity.setPaperId(entity.getPaperId());
                        paperQuestionEntity.setQuestionId(question);
                        paperQuestionEntity.setQuestionScore(e.getQuestionScore());
                        return paperQuestionEntity;
                    }).collect(Collectors.toList()));
                    // 保存
                    paperQuestionRepository.saveBatch(paperQuestionList);
                }
            });
        }
    }

    @Override
    public boolean delete(String id) {
        ExamPaperEntity entity = repository.getOneById(id);
        Assert.notNull(entity, UserExamResponseCode.PAPER_NOT_EXIST, id);
        // 只有已创建状态下的试卷允许编辑/删除
        Assert.isTrue(ExamPaperStatusEnum.CREATED.getStatus().equals(entity.getStatus()), UserExamResponseCode.PAPER_NOT_DELETE, ExamPaperStatusEnum.getDescByStatus(entity.getStatus()));
        // 先删除旧题目
        paperQuestionRepository.deleteByPaperId(entity.getPaperId());
        return repository.delete(id);
    }

    @Override
    public PageResult<ExamPaperEntity> pageQuery(ExamPaperQueryEntity queryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(queryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), queryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                queryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        if (StrUtil.isNotBlank(queryEntity.getUpdateUserName())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), queryEntity.getUpdateUserName());
            if (CollectionUtil.isNotEmpty(infoList)) {
                queryEntity.setUpdateUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<ExamPaperEntity> pageResult = repository.pageQuery(queryEntity, pageQuery);
        pageResult.getData().forEach(data -> {
            List<ExamPaperConfigurationReturnEntity> examPaperConfigurationEntities = JSON.parseArray(data.getPaperConfig(), ExamPaperConfigurationReturnEntity.class);
            examPaperConfigurationEntities.forEach(configuration -> {
                if (StrUtil.isNotEmpty(configuration.getQuestionType()) && StrUtil.isNotEmpty(configuration.getScopeId())) {
                    configuration.setQuestionAllCount(questionBankRepository.countByType(configuration.getQuestionType(), configuration.getMachineTypeName(), configuration.getScopeId()));
                }
            });
            data.setPaperConfig(JSON.toJSONString(examPaperConfigurationEntities));
            if (StrUtil.isNotEmpty(data.getPendingUserIds())) {
                data.setPendUserIds(Arrays.asList(data.getPendingUserIds().split(",")));
            }
        });
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public ExamPaperPreviewEntity examPaperPreview(String paperId) {
        // 检查试卷是否存在
        ExamPaperEntity oldEntity = repository.getOneByPaperId(paperId);
        Assert.notNull(oldEntity, UserExamResponseCode.PAPER_NOT_EXIST, paperId);
        List<ExamPaperQuestionDetailEntity> questionDetails = paperQuestionRepository.getQuestionDetailByPaperId(paperId);
        // 根据questionType来生成map
        Map<String, List<ExamPaperQuestionDetailEntity>> questionDetailMaps = questionDetails.stream().collect(Collectors.groupingBy(ExamPaperQuestionDetailEntity::getQuestionType));
        ExamPaperPreviewEntity previewEntity = new ExamPaperPreviewEntity();
        previewEntity.setPaperName(oldEntity.getPaperName());
        previewEntity.setExamDuration(oldEntity.getExamDuration());
        previewEntity.setPaperConfig(oldEntity.getPaperConfig());
        previewEntity.setQuestionDetailMaps(questionDetailMaps);
        return previewEntity;
    }

    @Override
    public boolean savePendingUserIds(String paperId, List<String> userIds) {
        // 将员工 ID 列表转换为逗号分隔的字符串
        String pendingUserIds = String.join(",", userIds);
        return repository.savePendingUserIds(paperId, pendingUserIds, userIds.size());
    }

    @Override
    public void distributePapers(String paperId) {
        // 检查试卷是否存在
        ExamPaperEntity entity = repository.getOneByPaperId(paperId);
        Assert.notNull(entity, UserExamResponseCode.PAPER_NOT_EXIST, paperId);
        Assert.notBlank(entity.getPendingUserIds(), UserExamResponseCode.PAPER_NOT_DISTRIBUTE, paperId);
        // 添加个人试卷信息
        this.addExamUserEntities(paperId, entity);
        // 更新试卷状态
        repository.updatePaperStatus(paperId, ExamPaperStatusEnum.ISSUED_ROLL.getStatus());
    }

    private void addExamUserEntities(String paperId, ExamPaperEntity entity) {
        if (StrUtil.isNotEmpty(entity.getPendingUserIds())) {
            String[] userIds = entity.getPendingUserIds().split(",");
            for (int i = 0; i < userIds.length; i++) {
                ExamUserEntity examUserEntity = new ExamUserEntity();
                examUserEntity.setUserId(userIds[i]);
                examUserEntity.setPaperId(paperId);
                examUserEntity.setPaperName(entity.getPaperName());
                examUserEntity.setQuestionCount(entity.getQuestionCount());
                examUserEntity.setExamDuration(entity.getExamDuration());
                examUserEntity.setPaperStatus(ExamPaperStatusEnum.ISSUED_ROLL.getStatus());
                examUserEntity.setExamStatus(ExamStatusEnum.NOT_STARTED.getStatus());
                examUserRepository.add(examUserEntity);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void collectPapers(String paperId) {
        ExamPaperEntity paperEntity = repository.getOneByPaperId(paperId);
        Assert.notNull(paperEntity, UserExamResponseCode.PAPER_NOT_EXIST, paperId);
        Assert.notBlank(paperEntity.getPendingUserIds(), UserExamResponseCode.PAPER_NOT_COLLECT, paperId);
        // 1. 更新试卷状态为已收卷
        repository.updatePaperStatus(paperId, ExamPaperStatusEnum.ALREADY_COLLECTED.getStatus());

        // 2. 对未完成的考试，计算当前已作答题目的得分
        List<ExamUserEntity> userExams = examUserRepository.findByPaperIdAndStatus(paperId, ExamStatusEnum.SUBMITTED.getStatus());
        for (ExamUserEntity userExam : userExams) {
            calculateScore(userExam.getUserId(), paperEntity);
        }

        // 3. 更新所有参与该试卷的用户个人试卷状态为已收卷
        examUserRepository.updateUserExamStatusByPaperId(paperId, ExamPaperStatusEnum.ALREADY_COLLECTED.getStatus());
    }

    public void calculateScore(String userId, ExamPaperEntity paperEntity) {
        // 查询用户答题表中的答案
        List<ExamAnswerEntity> answers = examAnswerRepository.findByUserIdAndPaperId(userId, paperEntity.getPaperId());

        BigDecimal totalScore = BigDecimal.ZERO;
        for (ExamAnswerEntity answer : answers) {
            // 假设有一个评分逻辑判断答案是否正确
            BigDecimal questionScore = gradeQuestion(paperEntity.getPaperId(), answer.getQuestionId(), answer.getAnswerContent());
            totalScore = totalScore.add(questionScore);
        }

        // 查询该用户是否有用户成绩信息
        ExamUserScoreEntity userScoreEntity = userScoreRepository.getOneByIds(userId, paperEntity.getPaperId());
        if (ObjectUtil.isNull(userScoreEntity)) {
            UserEntity user = userRepository.getByUserId(userId);
            // 添加用户成绩
            userScoreEntity = new ExamUserScoreEntity();
            userScoreEntity.setUserId(user.getUserId());
            userScoreEntity.setUserName(user.getNickname());
            userScoreEntity.setPhone(user.getPhone());
            userScoreEntity.setPaperId(paperEntity.getPaperId());
            userScoreEntity.setPaperName(paperEntity.getPaperName());
            userScoreEntity.setScore(totalScore.doubleValue());
            userScoreEntity.setExamTime(new Date());
            userScoreRepository.add(userScoreEntity);
        } else {
            // 更新用户成绩
            userScoreRepository.updateUserScore(userId, paperEntity.getPaperId(), totalScore);
        }

    }

    private BigDecimal gradeQuestion(String paperId, String questionId, String answerContent) {
        ExamPaperQuestionScoreDetailEntity entity = questionBankRepository.getOneByQuestionIdAndPaperId(questionId, paperId);
        // 比较答案是否相同
        if (entity.getQuestionResult().equals(answerContent)) {
            return BigDecimal.valueOf(entity.getQuestionScore());
        }
        return BigDecimal.valueOf(0);
    }

    @Override
    public boolean checkPaperCollect(String paperId) {
        ExamPaperEntity paperEntity = repository.getOneByPaperId(paperId);
        Assert.notNull(paperEntity, UserExamResponseCode.PAPER_NOT_EXIST, paperId);
        // 试卷状态是已收卷就返回true
        return paperEntity.getStatus().equals(ExamPaperStatusEnum.ALREADY_COLLECTED.getStatus());
    }

    @Override
    public ExamPaperEntity getOneByPaperId(String paperId) {
        return repository.getOneByPaperId(paperId);
    }
}
