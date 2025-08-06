package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.GaugeEntity;
import cn.com.pinai.center.bean.entity.GaugeQueryEntity;
import cn.com.pinai.center.bean.entity.GaugeReviewEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 数据操作层
 * </p>
 *
 * @author junhe
 * @since 2024-03-05 11:35:07
 */
public interface GaugeReviewRepository {


    boolean review(GaugeReviewEntity gaugeReviewEntity);

    List<GaugeReviewEntity>  getGaugeReviewsByGaugeCode(String gaugeCode);

    boolean backReview(String gaugeCode);

}