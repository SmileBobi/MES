package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.bean.api.entity.FirstSampleCheckDataEntity;
import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
* <p>
* 首样报告
* </p>
*
* @author pinai
* @since 2024-05-29 15:13:19
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class FirstSampleReportEntity extends ObjectEntity {


    private Integer id;

    /**
     * 物料编码 / 料号
     */
    private String materialCode;

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 工序code
     */
    private String workProcedureCode;

    /**
     * 工序名称
     */
    private String workProcedureName;

    /**
     * 模穴数
     */
    private String modHoleNum;

    /**
     * 机台号
     */
    private String machineCode;

    /**
     * 样品数
     */
    private Integer sampleNum;

    /**
     * 材料
     */
    private String material;

    /**
     * 校验员
     */
    private String verifier;

    /**
     * 检验项编码
     */
    private String inspectCode;

    /**
     * 检验项名称
     */
    private String inspectName;

    /**
     * 方法/仪器
     */
    private String method;

    /**
     * 检验规格
     */
    private String norms;

    /**
     * 实测数据1
     */
    private String testData1;

    /**
     * 实测数据2
     */
    private String testData2;

    /**
     * 实测数据3
     */
    private String testData3;

    /**
     * 实测数据4
     */
    private String testData4;

    /**
     * 实测数据5
     */
    private String testData5;

    /**
     * 判定结果【1-OK;0-NG】
     */
    private Integer result;

    /**
     * 校验数据
     */
    private List<FirstSampleCheckDataEntity> CheckDataEntities;

    /**
     * 最终判定结果【1-OK;0-NG】
     */
    private Integer finalResult;

    /**
     * 图片地址
     */
    private String fileAddress;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    private String createUserName;

}