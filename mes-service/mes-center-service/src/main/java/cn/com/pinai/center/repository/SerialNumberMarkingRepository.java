package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.ProductionOrderEntity;
import cn.com.pinai.center.bean.entity.SerialNumberMarkingEntity;
import cn.com.pinai.center.bean.entity.SerialNumberMarkingQueryEntity;
import cn.com.pinai.center.bean.entity.SerialNumberRuleEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;


/**
 * <p>
 * 序列号喷码表 数据操作层
 * </p>
 *
 * @author ljzhong
 * @since 2024-01-31 17:26:41
 */
public interface SerialNumberMarkingRepository {

    boolean addList(List<SerialNumberMarkingEntity> serialNumberList);

    PageResult<SerialNumberMarkingEntity> pageQuery(SerialNumberMarkingQueryEntity serialNumberMarkingQueryEntity, PageQueryEntity pageQueryEntity);

    List<SerialNumberMarkingEntity> list(SerialNumberMarkingQueryEntity serialNumberMarkingQueryEntity);

    boolean delete(Integer id);

    SerialNumberMarkingEntity getById(Long id);

    List<SerialNumberMarkingEntity> listByStatus(Integer status, String materialCode, String orderId, String lineClass, SerialNumberRuleEntity ruleEntity);

    boolean updateStatus(List<String> serialNumberList);

    List<SerialNumberMarkingEntity> listByOrderId(ProductionOrderEntity orderEntity, String lineClass, SerialNumberRuleEntity ruleEntity);

    SerialNumberMarkingEntity getOneBySerialNumber(String serialNumber);

    boolean updateStatusBySerialNumber(String code);
}