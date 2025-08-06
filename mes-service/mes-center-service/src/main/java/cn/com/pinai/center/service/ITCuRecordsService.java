package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.StatusBatchReq;
import cn.com.pinai.center.bean.dataobject.TCuRecords;
import cn.com.pinai.center.bean.entity.CuRecordsEntity;
import cn.com.pinai.center.bean.entity.CuRecordsQueryEntity;
import cn.com.pinai.center.bean.entity.StatusBatchHandleEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;


/**
 * 冲Cu记录Service接口
 * 
 * @author zhxk
 * @date 2024-07-03
 */
public interface ITCuRecordsService extends IService<TCuRecords>
{
    /**
     * 查询冲Cu记录列表
     * 
     * @param tCuRecords 冲Cu记录
     * @return 冲Cu记录集合
     */
    List<TCuRecords> selectTCuRecordsList(TCuRecords tCuRecords);

    PageResult<CuRecordsEntity> pageQuery(CuRecordsQueryEntity cuRecordsQueryEntity, PageQueryEntity pageQueryEntity);

    List<CuRecordsEntity> listQuery(CuRecordsQueryEntity cuRecordsQueryEntity);

    StatusBatchHandleEntity batchHandleStatus(StatusBatchReq req);

    CuRecordsEntity getOneByTurnoverLabel(String turnoverLabel);
}
