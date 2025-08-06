package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.TcoFactoryLabelPrintEntity;
import cn.com.pinai.center.bean.entity.TcoFactoryLabelPrintQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.Date;

public interface TcoFactoryLabelPrintRepository {

    void add(TcoFactoryLabelPrintEntity tcoFactoryLabelPrint);


    PageResult<TcoFactoryLabelPrintEntity> pageQuery(TcoFactoryLabelPrintQueryEntity tcoFactoryLabelPrintQueryEntity, PageQueryEntity pageQueryEntity);

    String getNextPackageCode(Date printTime, String factoryMaterialCode, String productionLine, String dc, Integer count);

    TcoFactoryLabelPrintEntity geOneByFactoryCode(String factoryCode);

    boolean delete(String packageCode);
}
