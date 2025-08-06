package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.resp.MaterialBatchCacheOutput;
import cn.com.pinai.center.bean.entity.GaugeCacheEntity;
import cn.com.pinai.center.bean.entity.SerialNumCacheEntity;

import java.util.List;
import java.util.Set;

/**
 * 报工缓存服务
 *
 * @author sw
 * @since 2022-07-31 10:50:23
 */
public interface ReportMsgCacheService {

    /**
     * 治具报工信息缓存
     * @param gaugeCode 治具编号
     * @return
     */
    GaugeCacheEntity getGaugeCache(String gaugeCode);

    /**
     * 设置治具报工信息
     * @param gaugeCode 治具编号
     * @param gaugeCacheEntity 当前的报工信息
     */
    void setGaugeCache(String gaugeCode,GaugeCacheEntity gaugeCacheEntity);

    /**
     * 设置治具缓存的过期时间
     *
     * @param gaugeCode 治具编号
     * @param time 过期时间（s）
     * @return boolean
     */
    boolean expireGaugeCache(String gaugeCode,Long time);

    /**
     * 删除治具缓存
     *
     * @param gaugeCode 治具编号
     * @return boolean
     */
    boolean delGaugeCache(String gaugeCode);

    /**
     * 设置工艺路线更新标识
     * @param materialCode 物料编号
     * @return boolean
     */
    void setProcessRouteUpdateIdentityCache(String materialCode);

    /**
     * 获取工艺路线更新标识
     * @param materialCode 物料编号
     * @return
     */
    boolean getProcessRouteUpdateIdentityCache(String materialCode);

    /**
     * 删除工艺路线更新标识
     *
     * @param materialCode 治具编号
     * @return boolean
     */
    boolean delProcessRouteUpdateIdentityCache(String materialCode);


    /**
     * TCO LOT报工信息缓存
     * @param equipment 设备编号
     * @param materialCode 物料编号
     * @return
     */
    MaterialBatchCacheOutput getTcoLotCache(String equipment, String materialCode);

    /**
     * 设置TCO LOT报工信息
     * @param equipment 治具编号
     * @param materialCode 物料编号
     * @param materialBatchOutput 当前的报工信息
     */
    void setTcoLotCache(String equipment, String materialCode, MaterialBatchCacheOutput materialBatchOutput);

    /**
     * 设置TCO LOT缓存的过期时间
     *
     * @param equipment 治具编号
     * @param materialCode 物料编号
     * @param time 过期时间（s）
     * @return boolean
     */
    boolean expireTcoLotCache(String equipment, String materialCode,Long time);

    /**
     * 删除TCO LOT缓存
     *
     * @param equipment 治具编号
     * @param materialCode 物料编号
     * @return boolean
     */
    boolean delTcoLotCache(String equipment, String materialCode);

    /**
     * 模糊查询tcoLot缓存key
     */
    List<String> getTcoLotLikeKeys();


    /**
     * 获取外形校验流水号缓存
     * @param orderId 工单号
     * @param batchNumber 流水号
     * @return
     */
    SerialNumCacheEntity getSerialNum(String orderId,String batchNumber);

    /**
     * 设置外形校验流水号缓存
     * @param orderId 工单号
     * @param batchNumber 流水号
     * @return
     */
    void setSerialNum(String orderId, String batchNumber, SerialNumCacheEntity serialNumCacheEntity);

    /**
     * 设置外形校验流水号缓存的过期时间
     * @param orderId 工单号
     * @param batchNumber 流水号
     * @return boolean
     */
    boolean expireSerialNum(String orderId, String batchNumber,Long time);

    /**
     * 删除外形校验流水号缓存
     *
     * @param orderId 工单号
     * @param batchNumber 流水号
     * @return boolean
     */
    boolean delSerialNum(String orderId, String batchNumber);

    /**
     * 焊接前报工点位缓存
     * @param materialProductionCode 序列号
     * @return
     */
    Set<Integer> getPointInfoCache(String materialProductionCode);

    /**
     * 设置焊接前报工点位缓存
     * @param materialProductionCode 序列号
     * @param pointInfo 当前的点位信息
     */
    void setPointInfoCache(String materialProductionCode, Set<Integer> pointInfo);

    /**
     * 设置焊接前报工点位缓存的过期时间
     *
     * @param materialProductionCode 序列号
     * @param time 过期时间（s）
     * @return boolean
     */
    boolean expirePointInfoCache(String materialProductionCode,Long time);

    /**
     * 删除焊接前报工点位缓存
     *
     * @param materialProductionCode 治具编号
     * @return boolean
     */
    boolean delPointInfoCache(String materialProductionCode);
}
