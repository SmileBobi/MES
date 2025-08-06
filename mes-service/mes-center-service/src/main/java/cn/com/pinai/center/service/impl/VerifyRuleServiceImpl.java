package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.VerifyRuleEntity;
import cn.com.pinai.center.bean.entity.VerifyRuleQueryEntity;
import cn.com.pinai.center.constant.GaugeResponseCode;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.repository.VerifyRuleRepository;
import cn.com.pinai.center.service.VerifyRuleService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
* <p>
* 序列号编码规则表 服务实现类
* </p>
*
* @author pinai
* @since 2024-04-16 15:51:27
*/
@Service
public class VerifyRuleServiceImpl implements VerifyRuleService {

    @Resource
    private VerifyRuleRepository verifyRuleRepository;

    @Override
    public void add(VerifyRuleEntity verifyRuleEntity) {

        VerifyRuleEntity entity = verifyRuleRepository.getByType(verifyRuleEntity.getType());
        Assert.isNull(entity, ReportResponseCode.TYPE_EXISTED, verifyRuleEntity.getType());

        verifyRuleRepository.add(verifyRuleEntity);
    }

    @Override
    public void edit(VerifyRuleEntity verifyRuleEntity) {
        verifyRuleRepository.edit(verifyRuleEntity);
    }

    @Override
    public Boolean delete(Long id) {
        return verifyRuleRepository.delById(id);
    }

    @Override
    public PageResult<VerifyRuleEntity> pageQuery(VerifyRuleQueryEntity verifyRuleQueryEntity, PageQueryEntity
    pageQueryEntity) {
        return verifyRuleRepository.pageQuery(verifyRuleQueryEntity, pageQueryEntity);
    }

    @Override
    public List<VerifyRuleEntity> getAllList() {
        return verifyRuleRepository.getAllList();
    }
}