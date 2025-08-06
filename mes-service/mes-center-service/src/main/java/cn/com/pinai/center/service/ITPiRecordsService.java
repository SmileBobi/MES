package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.StatusBatchReq;
import cn.com.pinai.center.bean.dataobject.TPiRecords;
import cn.com.pinai.center.bean.entity.PiRecordsEntity;
import cn.com.pinai.center.bean.entity.PiRecordsQueryEntity;
import cn.com.pinai.center.bean.entity.StatusBatchHandleEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;


/**
 * 冲PI记录Service接口
 * 
 * @author pinai
 * @date 2024-07-10
 */
public interface ITPiRecordsService extends IService<TPiRecords>
{
    /**
     * 查询冲PI记录列表
     * 
     * @param tPiRecords 冲PI记录
     * @return 冲PI记录集合
     */
    List<TPiRecords> selectTPiRecordsList(TPiRecords tPiRecords);

    PageResult<PiRecordsEntity> pageQuery(PiRecordsQueryEntity piRecordsQueryEntity, PageQueryEntity pageQueryEntity);

    List<PiRecordsEntity> listQuery(PiRecordsQueryEntity piRecordsQueryEntity);

    StatusBatchHandleEntity batchHandleStatus(StatusBatchReq req);

    PiRecordsEntity getOneByTurnoverLabel(String turnoverLabel);
}
