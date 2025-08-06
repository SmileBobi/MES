package cn.com.pinai.log.service.impl;

import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.log.bean.entity.UacLogEntity;
import cn.com.pinai.log.bean.entity.UacLogQueryEntity;
import cn.com.pinai.log.repository.UacLogRepository;
import cn.com.pinai.log.service.UacLogService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
* <p>
* 日志表 服务实现类
* </p>
*
* @author linpl
* @since 2022-01-19 21:02:32
*/
@Service
public class UacLogServiceImpl implements UacLogService {

    @Resource
    private UacLogRepository uacLogRepository;

    @Override
    public PageResult<UacLogEntity> pageQuery(UacLogQueryEntity uacLogQueryEntity, PageQueryEntity
    pageQueryEntity) {
        return uacLogRepository.pageQuery(uacLogQueryEntity, pageQueryEntity);
    }

}