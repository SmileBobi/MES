package cn.com.pinai.center.bean.es;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.DateFormat;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

@Document(indexName = "t_material_produce_report")
@Data
public class MaterialProduceReportEs implements Serializable {

    private static final long serialVersionUID = 2978515334057426363L;

    @Id
    private Long id;

    /**
     * 物料工序报工ID
     */
    @Field(type = FieldType.Keyword,name = "report_id")
    private String reportId;

    /**
     * 物料产品编码 / 产品序列号
     */
    @Field(type = FieldType.Keyword,name = "material_production_code")
    private String materialProductionCode;

    /**
     * 物料产品副编码 / 产品副序列号
     */
    @Field(type = FieldType.Keyword,name = "material_production_code_auxiliary")
    private String materialProductionCodeAuxiliary;

    /**
     * 机种编码
     */
    @Field(type = FieldType.Keyword,name = "machine_type_id")
    private String machineTypeId;

    /**
     * 物料编码 / 料号
     */
    @Field(type = FieldType.Keyword,name = "material_code")
    private String materialCode;

    /**
     * 订单ID
     */
    @Field(type = FieldType.Keyword,name = "order_id")
    private String orderId;

    /**
     * 设备ID
     */
    @Field(type = FieldType.Keyword,name = "equipment_id")
    private String equipmentId;

    /**
     * 设备名称
     */
    @Field(type = FieldType.Keyword,name = "equipment_name")
    private String equipmentName;

    /**
     * 产品ID
     */
    @Field(type = FieldType.Keyword,name = "production_line_id")
    private String productionLineId;

    /**
     * 产线名称
     */
    @Field(type = FieldType.Keyword,name = "production_line_name")
    private String productionLineName;

    /**
     * 工序编码
     */
    @Field(type = FieldType.Keyword,name = "procedure_code")
    private String procedureCode;

    /**
     * 操作人
     */
    @Field(type = FieldType.Keyword,name = "operation_user")
    private String operationUser;

    /**
     * 操作时间
     */
    @Field(type = FieldType.Date,format = DateFormat.custom,pattern = "strict_date_optional_time||epoch_millis",name = "operation_time")
    @JsonFormat(shape = JsonFormat.Shape.STRING,pattern="yyyy-MM-dd HH:mm:ss", timezone="GMT-5")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date operationTime;

    /**
     * 操作类型【1-初判;2-复判】
     */
    @Field(type = FieldType.Keyword,name = "operation_type")
    private String operationType;

    /**
     * 报工类型
     */
    @Field(type = FieldType.Keyword,name = "report_type")
    private String reportType;

    /**
     * 锁定状态【1-锁定;0-未锁定】
     */
    @Field(type = FieldType.Integer,name = "report_lock")
    private Integer reportLock;

    /**
     * 包装箱号
     */
    @Field(type = FieldType.Keyword,name = "package_code")
    private String packageCode;

    /**
     * 报工结果【1-OK;0-NG】
     */
    @Field(type = FieldType.Integer,name = "result")
    private Integer result;

    /**
     * 额外信息
     */
    @Field(type = FieldType.Keyword,name = "extra_info")
    private String extraInfo;


    /**
     * 原材料批次号
     */
    @Field(type = FieldType.Text,name = "tco_lot")
    private String tcoLot;

    /**
     * 异常编码
     */
    @Field(type = FieldType.Keyword,name = "error_code")
    private String errorCode;

    /**
     * 新纪录标识 1 新纪录，0 旧记录
     */
    @Field(type = FieldType.Integer,name = "new_record")
    private Integer newRecord;

    @Field(type = FieldType.Date,format = DateFormat.custom,pattern = "strict_date_optional_time||epoch_millis",name = "operation_time")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone="GMT-5")
    private Date deleted;

    /**
     * 产品日期
     */
    @Field(type = FieldType.Date,format = DateFormat.custom,pattern = "strict_date_optional_time||epoch_millis",name = "production_date")
    @JsonFormat(shape = JsonFormat.Shape.STRING,pattern="yyyy-MM-dd HH:mm:ss", timezone="GMT-5")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date productionDate;

    /**
     * 解绑标识，1 解绑 0 正常
     */
    @Field(type = FieldType.Integer,name = "unbind_sign")
    private Integer unbindSign;

    /**
     * 重绘标识，1 重绘 0 正常
     */
    @Field(type = FieldType.Integer,name = "repaint_sign")
    private Integer repaintSign;
}
