package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * 首样报告
 * </p>
 *
 * @author pinai
 * @since 2024-05-29 15:13:19
 */
@Data
@TableName("t_first_sample_report")
public class FirstSampleReportDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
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
     * 最终判定结果【1-OK;0-NG】
     */
    private Integer finalResult;

    /**
     * 图片地址
     */
    private String fileAddress;


}
