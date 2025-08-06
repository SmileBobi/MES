package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.TcoFactoryLabelPrintEntity;
import cn.com.pinai.center.bean.entity.TcoFactoryLabelPrintQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.Date;

/**
 * TCO标签打印服务
 *
 * @author ljzhong
 * @date 2022/06/22
 */
public interface TcoFactoryLabelPrintServiceI {

    void add(TcoFactoryLabelPrintEntity tcoFactoryLabelPrint);

    PageResult<TcoFactoryLabelPrintEntity> pageQuery(TcoFactoryLabelPrintQueryEntity tcoFactoryLabelPrintQueryEntity, PageQueryEntity pageQueryEntity);

    String getNextPackageCode(Date printTime, String factoryMaterialCode, String productionLine, String dc, Integer count);

    TcoFactoryLabelPrintEntity geOneByFactoryCode(String factoryCode);

    boolean delete(String packageCode);
}
