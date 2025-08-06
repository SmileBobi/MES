package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.ExamQuestionBankAddReq;
import cn.com.pinai.center.bean.entity.ExamQuestionBankEntity;
import cn.com.pinai.center.bean.entity.ExamQuestionBankQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import org.springframework.web.multipart.MultipartFile;

public interface ExamQuestionBankService {

    Integer add(MultipartFile[] files, ExamQuestionBankAddReq req);

    boolean delete(String id);

    PageResult<ExamQuestionBankEntity> pageQuery(ExamQuestionBankQueryEntity queryEntity, PageQueryEntity pageQuery);

    int countByType(String questionType, String machineTypeName, String scopeId);
}
