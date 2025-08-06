package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.TcoGaugeMachineEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeMachineQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportTcoGaugeMachine;

import java.util.List;

/**
 * @description TCO电测阻值规则service接口
 * @date 2024/11/04
 * @author ljz
 */
public interface TcoGaugeMachineService {
    boolean add(TcoGaugeMachineEntity entity);

    boolean edit(TcoGaugeMachineEntity entity);

    boolean delete(String id);

    PageResult<TcoGaugeMachineEntity> pageQuery(TcoGaugeMachineQueryEntity queryEntity, PageQueryEntity pageQuery);

    List<TcoGaugeMachineEntity> listByGaugeCode(String gaugeCode);

    Response importSave(ExcelImportTcoGaugeMachine entity);
}
