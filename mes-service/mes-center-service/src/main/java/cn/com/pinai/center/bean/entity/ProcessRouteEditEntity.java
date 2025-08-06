package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.bean.api.req.PrWorkProcedureEditReq;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.util.List;

/**
* <p>
* 
* </p>
*
* @author 
* @since 2022-01-04 10:46:23
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class ProcessRouteEditEntity extends ObjectEntity {


    private Long id;

    /**
     * 单据编号
     */
    private String code;

    /**
     * 工艺名称
     */
    private String name;

    /**
     * 工序步骤数
     */
    private Integer stepNum;

    /**
     * 工厂编号
     */
    private String factoryCode;

    /**
     * 工厂名称
     */
    private String factoryName;

    /**
     * 物料编号
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer status;

    /**
     * 工序列表
     */
    private List<PrWorkProcedureEditReq> workProcedures;
}