package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.resp.ProductionLineOutInfo;
import cn.com.pinai.center.bean.entity.LabelPrintEntity;
import cn.com.pinai.center.bean.entity.LabelPrintQueryEntity;
import cn.com.pinai.center.bean.entity.MaterialEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * TCO标签打印服务
 *
 * @author ljzhong
 * @date 2022/06/22
 */
public interface LabelPrintServiceI {

    void add(List<LabelPrintEntity> labelPrintList);

    void edit(LabelPrintEntity labelPrintEntity);

    boolean delete(String labelId);

    PageResult<LabelPrintEntity> pageQuery(LabelPrintQueryEntity labelPrintQueryEntity, PageQueryEntity pageQueryEntity);

    List<LabelPrintEntity> allLabelPrint();

    List<MaterialEntity> listMaterialByMaterialCode(String materialCode);

    List<ProductionLineOutInfo> queryAllLine();

    LabelPrintEntity getLatestInfo();
}
