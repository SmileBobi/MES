package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.*;

import java.util.List;


/**
 * <p>
 * 服务类
 * </p>
 *
 * @author junhe
 * @since 2024-03-05 11:35:07
 */
public interface GaugeReviewService {

    void review(GaugeReviewEntity gaugeReviewEntity);

    List<GaugeReviewEntity> getGaugeReviewsByGaugeCode(String gaugeCode);


}
