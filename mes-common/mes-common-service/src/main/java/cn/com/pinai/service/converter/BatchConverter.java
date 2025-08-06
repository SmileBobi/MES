package cn.com.pinai.service.converter;

import cn.com.pinai.core.bean.entity.BatchEntity;
import cn.com.pinai.core.bean.req.BatchRequest;

public interface BatchConverter {

    BatchEntity batchToEntity(BatchRequest request);
}
