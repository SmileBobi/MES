package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;


/**
 * <p>
 * 服务类
 * </p>
 *
 * @author junhe
 * @since 2024-03-05 11:35:07
 */
public interface GaugeAcceptService {

    void add(GaugeAcceptAddEntity gaugeAcceptAddEntity);

    List<GaugeAcceptEntity> getGaugeAcceptByGaugeCode(String gaugeCode);

    List<GaugeAcceptEntity> getLastGaugeAcceptByGaugeCode(String gaugeCode);

    PageResult<GaugeAcceptEntity> pageQuery(GaugeAcceptQueryEntity gaugeAcceptQueryEntity, PageQueryEntity pageQueryEntity);
}
