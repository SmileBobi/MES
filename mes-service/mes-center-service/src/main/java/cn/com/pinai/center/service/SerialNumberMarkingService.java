package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.SerialNumberMarkingEntity;
import cn.com.pinai.center.bean.entity.SerialNumberMarkingQueryEntity;
import cn.com.pinai.core.bean.entity.BatchHandleEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 序列号喷码表 服务类
 * </p>
 *
 * @author ljzhong
 * @since 2024-01-31 17:26:41
 */
public interface SerialNumberMarkingService {

    List<String> marking(String orderId, Integer count);

    PageResult<SerialNumberMarkingEntity> pageQuery(SerialNumberMarkingQueryEntity SerialNumberMarkingQueryEntity, PageQueryEntity
            pageQueryEntity);

    void delete(Integer id);

    List<SerialNumberMarkingEntity> listQuery(SerialNumberMarkingQueryEntity SerialNumberMarkingQueryEntity, PageQueryEntity pageQueryEntity);

    boolean updateStatus(List<String> serialNumberList);

    BatchHandleEntity handler(List<String> codes);
}
