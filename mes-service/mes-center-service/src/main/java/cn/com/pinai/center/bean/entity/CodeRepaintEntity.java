package cn.com.pinai.center.bean.entity;

import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import java.util.Date;

import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationField;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 序列号重绘表
* </p>
*
* @author pinai
* @since 2022-09-14 14:42:55
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class CodeRepaintEntity extends ObjectEntity {


    private Long id;

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 物料编码 / 料号
     */
    private String materialCode;

    /**
     * 旧序列号
     */
    private String oldProductionCode;

    /**
     * 新序列号
     */
    private String newProductionCode;

    @RelationField(relationFor = RelationHandlerIdentifier.USER_INFO,
            field = "nickname",
            relationCondition = @RelationCondition(selfField = "createUser",
                    batchRelationField = "userIds",
                    resultRelationField = "userId"))
    protected String createUser;

    /**
     * 创建时间
     */
    protected Date createTime;

    /**
     * 保留至工序编码
     */
    private String keepWorkProcedureCode;

    /**
     * 保留至工序名称
     */
    private String keepWorkProcedureName;

    /**
     * 可重绘标识【1-可重绘;0-不可】
     */
    private Integer isRepaint;

    /**
     * 可重绘标识【1-可重绘;0-不可】
     */
    private String isRepaintDesc;
}