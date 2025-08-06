package cn.com.pinai.center.service.impl;

import cn.com.pinai.cache.CacheKeyPrefixEnum;
import cn.com.pinai.cache.CacheManager;
import cn.com.pinai.center.bean.api.resp.MaterialBatchCacheOutput;
import cn.com.pinai.center.bean.api.resp.MaterialBatchOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.ext.ReportExtPnt;
import cn.com.pinai.center.repository.MaterialProduceReportRepository;
import cn.com.pinai.center.service.CCDReportService;
import cn.com.pinai.center.service.ReportMsgCacheService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.extension.ExtensionExecutor;
import cn.com.pinai.core.extension.dto.BizScenario;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.mysql.cj.util.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Set;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author sw
 * @since 2022-07-31 10:50:23
 */
@Service
public class ReportMsgCacheServiceImpl implements ReportMsgCacheService {

    @Resource
    private CacheManager cacheManager;


    @Override
    public GaugeCacheEntity getGaugeCache(String gaugeCode) {
        String statKey = CacheKeyPrefixEnum.GAUGE_CODE.getPrefix() + gaugeCode;
        return (GaugeCacheEntity) cacheManager.get(statKey);
    }

    @Override
    public void setGaugeCache(String gaugeCode,GaugeCacheEntity gaugeCacheEntity) {
        String statKey = CacheKeyPrefixEnum.GAUGE_CODE.getPrefix() + gaugeCode;
        cacheManager.set(statKey, gaugeCacheEntity);
    }

    @Override
    public boolean expireGaugeCache(String gaugeCode, Long time) {
        String statKey = CacheKeyPrefixEnum.GAUGE_CODE.getPrefix() + gaugeCode;
        return cacheManager.expire(statKey,time);
    }

    @Override
    public boolean delGaugeCache(String gaugeCode) {
        String statKey = CacheKeyPrefixEnum.GAUGE_CODE.getPrefix() + gaugeCode;
        return cacheManager.del(statKey);
    }

    @Override
    public void setProcessRouteUpdateIdentityCache(String materialCode) {
        String statKey = CacheKeyPrefixEnum.PROCESS_ROUTE_IDENTITY.getPrefix() + materialCode;
        cacheManager.set(statKey,materialCode);
    }

    @Override
    public boolean getProcessRouteUpdateIdentityCache(String materialCode) {
        String statKey = CacheKeyPrefixEnum.PROCESS_ROUTE_IDENTITY.getPrefix() + materialCode;
        if(StringUtils.isNullOrEmpty((String)cacheManager.get(statKey))){
            return false;
        }
        return true;
    }

    @Override
    public boolean delProcessRouteUpdateIdentityCache(String materialCode) {
        String statKey = CacheKeyPrefixEnum.PROCESS_ROUTE_IDENTITY.getPrefix() + materialCode;
        return cacheManager.del(statKey);
    }

    @Override
    public MaterialBatchCacheOutput getTcoLotCache(String equipment, String materialCode) {
        String statKey = CacheKeyPrefixEnum.TCO_LOT.getPrefix() + equipment + materialCode;
        return (MaterialBatchCacheOutput) cacheManager.get(statKey);
    }

    @Override
    public void setTcoLotCache(String equipment, String materialCode, MaterialBatchCacheOutput materialBatchOutput) {
        String statKey = CacheKeyPrefixEnum.TCO_LOT.getPrefix() + equipment + materialCode;
        cacheManager.set(statKey, materialBatchOutput);
    }

    @Override
    public boolean expireTcoLotCache(String equipment, String materialCode, Long time) {
        String statKey = CacheKeyPrefixEnum.TCO_LOT.getPrefix() + equipment + materialCode;
        return cacheManager.expire(statKey,time);
    }

    @Override
    public boolean delTcoLotCache(String equipment, String materialCode) {
        String statKey = CacheKeyPrefixEnum.TCO_LOT.getPrefix() + equipment + materialCode;
        return cacheManager.del(statKey);
    }

    @Override
    public List<String> getTcoLotLikeKeys() {
        String statKey = CacheKeyPrefixEnum.TCO_LOT.getPrefix();
        return cacheManager.getLikeKeys(statKey);
    }

    @Override
    public SerialNumCacheEntity getSerialNum(String orderId, String batchNumber) {
        String statKey = CacheKeyPrefixEnum.SERIAL_NUM.getPrefix() + orderId + batchNumber;
        return (SerialNumCacheEntity) cacheManager.get(statKey);
    }

    @Override
    public void setSerialNum(String orderId, String batchNumber, SerialNumCacheEntity serialNumCacheEntity) {
        String statKey = CacheKeyPrefixEnum.SERIAL_NUM.getPrefix() + orderId + batchNumber;
        cacheManager.set(statKey, serialNumCacheEntity);
    }

    @Override
    public boolean expireSerialNum(String orderId, String batchNumber, Long time) {
        String statKey = CacheKeyPrefixEnum.SERIAL_NUM.getPrefix() + orderId + batchNumber;
        return cacheManager.expire(statKey,time);
    }

    @Override
    public boolean delSerialNum(String orderId, String batchNumber) {
        String statKey = CacheKeyPrefixEnum.SERIAL_NUM.getPrefix() + orderId + batchNumber;
        return cacheManager.del(statKey);
    }

    @Override
    public Set<Integer> getPointInfoCache(String materialProductionCode) {
        String statKey = CacheKeyPrefixEnum.POINT_INFO.getPrefix() + materialProductionCode;
        return (Set<Integer>) cacheManager.get(statKey);
    }

    @Override
    public void setPointInfoCache(String materialProductionCode, Set<Integer> pointInfo) {
        String statKey = CacheKeyPrefixEnum.POINT_INFO.getPrefix() + materialProductionCode;
        cacheManager.set(statKey, pointInfo);
    }

    @Override
    public boolean expirePointInfoCache(String materialProductionCode, Long time) {
        String statKey = CacheKeyPrefixEnum.POINT_INFO.getPrefix() + materialProductionCode;
        return cacheManager.expire(statKey,time);
    }

    @Override
    public boolean delPointInfoCache(String materialProductionCode) {
        String statKey = CacheKeyPrefixEnum.POINT_INFO.getPrefix() + materialProductionCode;
        return cacheManager.del(statKey);
    }
}