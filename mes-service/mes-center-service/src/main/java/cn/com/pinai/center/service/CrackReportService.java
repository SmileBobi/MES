package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.resp.Response;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author sw
 * @since 2023-08-24 10:50:23
 */
public interface CrackReportService {

    /**
     * 开裂检测数据校验
     * @param entity
     * @return
     */
    Response checkReport(CheckReportDataEntity entity);

    /**
     * 开裂检测数据传输
     * @param entity
     * @return
     */
    Response crackReport(CrackReceiveDataEntity entity);

    /**
     * 新开裂检测（包含序列号点位表t_material_point）
     * @param entity
     * @return
     */
    Response crackNewReport(CrackDetectionReceiveDataEntity entity);

    /**
     * 开裂检测（点位替换图片
     * @param entity
     * @return
     */
    Response replaceImg(CrackDetectionReceiveDataEntity entity);

    /**
     * 开裂检测批量锁定解锁
     * @param materialProductionCodes
     * @param state
     * @return
     */
    Response crackBatchOperation(List<String> materialProductionCodes, Integer state);

    /**
     * 批量锁定解锁
     * @param materialProductionCodes
     * @return
     */
    Response crackBatchSave(List<String> materialProductionCodes);

    /**
     * 批量锁定解锁
     * @param materialProductionCodes
     * @return
     */
    Response crackBatchDel(List<String> materialProductionCodes);

    /**
     * 开裂检测批量修改报工结果
     * @param materialProductionCodes
     * @param result
     * @return
     */
    Response crackBatchUpdateResult(List<String> materialProductionCodes, Integer result);
}
