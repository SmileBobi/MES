package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.LabelPrintEntity;
import cn.com.pinai.center.bean.entity.LabelPrintQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.Date;
import java.util.List;

public interface LabelPrintRepository {

    void add(List<LabelPrintEntity> labelPrintList);

    void edit(LabelPrintEntity labelPrintEntity);

    boolean delete(String labelId);

    PageResult<LabelPrintEntity> pageQuery(LabelPrintQueryEntity labelPrintQueryEntity, PageQueryEntity pageQueryEntity);

    List<LabelPrintEntity> allLabelPrint();

    LabelPrintEntity getEntityByBatchCode(String batchCode);

    /**
     * 根据投料时间获取厂内批次编码流水号
     *
     * @param feedingTime
     * @param printNum
     * @return
     */
    List<String> getBatchCodeByFeedingTime(Date feedingTime, Integer printNum);

    List<LabelPrintEntity> list(LabelPrintQueryEntity labelPrintQueryEntity);

    LabelPrintEntity getLatestInfo();

}
