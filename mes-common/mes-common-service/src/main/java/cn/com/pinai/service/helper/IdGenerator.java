package cn.com.pinai.service.helper;

import cn.com.pinai.sequence.Sequence;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class IdGenerator {

    @Autowired
    private Sequence sequence;

    private static final String DATE_TIME_FORMATTER = "yyyyMMddHHmmss";

    private static final String DATE_HOUR_FORMATTER = "yyMMddHHmm";

    private static final String DAY_FORMATTER = "yyyyMMdd";

    private static final String DAY_YY_FORMATTER = "yyMMdd";

    @Getter
    @AllArgsConstructor
    static class IdEntity {
        private String sequenceName;
        private int codeLength;
        private String prefix;
    }

    interface IdGeneratorConfig {
        IdEntity ORDER = new IdEntity("order", 6, "");
        IdEntity SUB_ORDER = new IdEntity("sub-order", 8, "");
        IdEntity TRAY_TASK = new IdEntity("tray-task", 6, "T");
        IdEntity TRAY_SUB_TASK = new IdEntity("tray-sub-task", 6, "S");
        IdEntity RFID = new IdEntity("rfid", 8, "R");
        IdEntity ERROR = new IdEntity("error", 6, "E");
        IdEntity USER = new IdEntity("user", 6, "");
        IdEntity ROLE = new IdEntity("role", 6, "");
        IdEntity PERMISSION = new IdEntity("permission", 8, "");
        IdEntity CUSTOM_MATERIAL_COMPARISON = new IdEntity("custom_material_comparison", 4, "CMC");
        IdEntity CUSTOM_LABEL = new IdEntity("custom_label", 4, "");
        IdEntity WORKSHOP = new IdEntity("workshop", 4, "CJ");
        IdEntity MACHINE_TYPE = new IdEntity("machineType", 4, "JZ");
        IdEntity PRODUCTION_LINE = new IdEntity("productionLine", 4, "CX");
        IdEntity EQUIPMENT = new IdEntity("equipment", 4, "SB");
        IdEntity FACTORY_CODE = new IdEntity("code", 4, "GC");
        IdEntity PROCESS_ROUTE_CODE = new IdEntity("code", 8, "GY");
        IdEntity WORK_PROCEDURE_CODE = new IdEntity("code", 4, "CX");
        IdEntity REPORT = new IdEntity("material_produce_report", 4, "PR");
        IdEntity LASTER_WELDING_REPORT = new IdEntity("laster_welding_report", 4, "HJ");
        IdEntity EQUIPMENT_YIELD_WARNING = new IdEntity("equipment_yield_warning", 3, "");
        IdEntity MODELS_ATTENDANCE = new IdEntity("models_attendance", 4, "");
        IdEntity TARGET_YIELD = new IdEntity("yield_id", 8, "CL");
        IdEntity KANBAN_ID = new IdEntity("kanban_id", 4, "8");
        IdEntity PACKAGE_CODE = new IdEntity("package_code", 4, "");
        IdEntity PACKAGE_TRANSFER = new IdEntity("package_transfer", 5, "");
        IdEntity INSPECT_CODE = new IdEntity("inspect_code", 4, "QC");

        IdEntity CUSTOM = new IdEntity("custom", 6, "C");

        IdEntity ANDON = new IdEntity("andon", 3, "AD");
        IdEntity NON_SCAN = new IdEntity("non_scan_report", 8, "NS");

        IdEntity TCO_PACKAGE_CODE = new IdEntity("tco_package_code", 4, "");

        IdEntity FACTORY_LABEL_CODE = new IdEntity("factory_label_code", 4, "");
        IdEntity FEEDING_LABEL_CODE = new IdEntity("feeding_label_code", 4, "");

        IdEntity STATION_YIELD_WARNING = new IdEntity("station_yield_warning", 3, "");

        IdEntity C0001_Label_LABEL_CODE = new IdEntity("C0001_label_label_code", 5, "");

        IdEntity C0002_Label_LABEL_CODE = new IdEntity("C0002_label_label_code", 7, "");

        IdEntity C0015_Label_LABEL_CODE = new IdEntity("C0015_label_label_code", 4, "");

        IdEntity gauge_sheet_code = new IdEntity("gauge_sheet_code", 4, "");
        IdEntity MARKING_CODE = new IdEntity("marking_code", 4, "");

        IdEntity FILM_APPLICATION_LABEL = new IdEntity("film_application_label", 3, "");

        IdEntity APPEARANCE_CHECK_LABEL = new IdEntity("appearance_check_label", 3, "");

        IdEntity EXAMINATION_SCOPE_ID = new IdEntity("examination_scope_id", 4, "RAND");
        IdEntity EXAM_QUESTION_BANK_ID = new IdEntity("exam_question_bank_id", 4, "EQ");
        IdEntity EXAM_PAPER_ID = new IdEntity("exam_paper_id", 3, "QN");
        IdEntity SCAN_PACKAGE_CODE = new IdEntity("scan_package_code", 2, "");
    }

    private static final String AISLE_ID_FORMAT = "%s-%d-%d";

    private String getFixedLengthCode(Long sequence, int length) {
        String code = String.format("%0" + length + "d", sequence);
        if (code.length() > length) {
            return code.substring(code.length() - length);
        }
        return code;
    }

    public String generateCustomMaterialComparisonNumber() {
        IdEntity identity = IdGeneratorConfig.CUSTOM_MATERIAL_COMPARISON;
        long nextValue = sequence.nextValue(identity.getSequenceName());
        return DateUtil.format(new Date(), DATE_HOUR_FORMATTER) + getFixedLengthCode(nextValue, identity.getCodeLength());
    }

    public String generateCustomLabelId(String labelType) {
        IdEntity idEntity = IdGeneratorConfig.CUSTOM_LABEL;
        long nextValue = sequence.nextValue(idEntity.getSequenceName());
        return labelType + DateUtil.format(new Date(), DATE_HOUR_FORMATTER) + getFixedLengthCode(nextValue, idEntity.getCodeLength());
    }

    public String generateAisleId(String cabinetId, Integer x, Integer y) {
        return String.format(AISLE_ID_FORMAT, cabinetId, x, y);
    }

    public String generateOrderId() {
        IdEntity entity = IdGeneratorConfig.ORDER;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + DateUtil.format(new Date(), DATE_TIME_FORMATTER) + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateSubOrderId() {
        IdEntity entity = IdGeneratorConfig.SUB_ORDER;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + DateUtil.format(new Date(), DATE_TIME_FORMATTER) + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateTrayTaskId() {
        IdEntity entity = IdGeneratorConfig.TRAY_TASK;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + DateUtil.format(new Date(), DATE_TIME_FORMATTER) + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateTraySubTaskId() {
        IdEntity entity = IdGeneratorConfig.TRAY_SUB_TASK;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + DateUtil.format(new Date(), DATE_TIME_FORMATTER) + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateRfid() {
        IdEntity entity = IdGeneratorConfig.RFID;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateErrorId() {
        IdEntity entity = IdGeneratorConfig.ERROR;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateUserId() {
        IdEntity entity = IdGeneratorConfig.USER;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateRoleId() {
        IdEntity entity = IdGeneratorConfig.ROLE;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generatePermissionId() {
        IdEntity entity = IdGeneratorConfig.PERMISSION;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateWorkshopId() {
        IdEntity entity = IdGeneratorConfig.WORKSHOP;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateMachineTypeId() {
        IdEntity entity = IdGeneratorConfig.MACHINE_TYPE;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateProductionLineId() {
        IdEntity entity = IdGeneratorConfig.PERMISSION;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateEquipmentId() {
        IdEntity entity = IdGeneratorConfig.EQUIPMENT;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateFactoryCode() {
        IdEntity entity = IdGeneratorConfig.FACTORY_CODE;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateWorkProcedureCode() {
        IdEntity entity = IdGeneratorConfig.WORK_PROCEDURE_CODE;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateReportId() {
        IdEntity entity = IdGeneratorConfig.REPORT;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + DateUtil.format(new Date(), DATE_TIME_FORMATTER) +
                getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateLasterWeldingReportId() {
        IdEntity entity = IdGeneratorConfig.LASTER_WELDING_REPORT;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + DateUtil.format(new Date(), DATE_TIME_FORMATTER) +
                getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateProcessRouteCode() {
        IdEntity entity = IdGeneratorConfig.PROCESS_ROUTE_CODE;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generatorEquipmentYieldWarningCode() {
        IdEntity entity = IdGeneratorConfig.EQUIPMENT_YIELD_WARNING;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + DateUtil.format(new Date(), DATE_HOUR_FORMATTER)
                + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generatorModelsAttendanceId() {
        IdEntity entity = IdGeneratorConfig.MODELS_ATTENDANCE;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + DateUtil.format(new Date(), DAY_FORMATTER)
                + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateTargetYieldId() {
        IdEntity entity = IdGeneratorConfig.TARGET_YIELD;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generatorKanbanId() {
        IdEntity entity = IdGeneratorConfig.KANBAN_ID;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + DateUtil.format(new Date(), DAY_FORMATTER)
                + getFixedLengthCode(nextValue, entity.getCodeLength());

    }

    public String generatorPackageCode(String machineTypeName, Date date, Boolean isDeviation) {
        IdEntity entity = IdGeneratorConfig.PACKAGE_CODE;
        //偏移 -8小时，箱号生成日期
        DateTime dateTime = null;
        if (isDeviation) {
            dateTime = DateUtil.offsetHour(date, -8);
        } else {
            dateTime = DateUtil.offsetHour(date, 0);
        }
        String format = DateUtil.format(dateTime, DAY_YY_FORMATTER);
        String sequenceName = entity.getSequenceName() + "_" + machineTypeName + format;
        long nextValue = sequence.nextPrefixValue(entity.getSequenceName(), sequenceName);
        return entity.prefix + format
                + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generatorPackageCodeByMaterialCode(String materialCode) {
        IdEntity idEntity = IdGeneratorConfig.PACKAGE_CODE;
        String sequenceName = idEntity.getSequenceName() + "_" + materialCode;
        long nextValue = sequence.nextPrefixValue(idEntity.getSequenceName(), sequenceName);
        return idEntity.prefix
                + getFixedLengthCode(nextValue, idEntity.getCodeLength());
    }

    public String generatorPackageTransfer() {
        IdEntity entity = IdGeneratorConfig.PACKAGE_TRANSFER;
        String sequenceNamePre = "NZX";
        long nextValue = sequence.nextPrefixValue(entity.getSequenceName(), "NZX");
        return entity.prefix + sequenceNamePre + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateCustomCode() {
        IdEntity entity = IdGeneratorConfig.CUSTOM;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateAndonCode() {
        IdEntity entity = IdGeneratorConfig.ANDON;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + DateUtil.format(new Date(), DAY_FORMATTER)
                + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateNonScanReportCode() {
        IdEntity entity = IdGeneratorConfig.NON_SCAN;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + DateUtil.format(new Date(), DAY_FORMATTER)
                + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    /**
     * tco厂内标签条码
     *
     * @param printTime
     * @param materialCode
     * @param productionLine
     * @param dc
     * @param count
     * @return
     */
    public String getTcoNextPackageCode(Date printTime, String materialCode, String productionLine, String dc, Integer count) {
        IdEntity idEntity = IdGeneratorConfig.FACTORY_LABEL_CODE;
        String format = DateUtil.format(printTime, DAY_YY_FORMATTER);
        String sequenceName = idEntity.getSequenceName() + "_" + materialCode + format + dc + productionLine;
        long nextValue = sequence.nextPrefixValue(idEntity.getSequenceName(), sequenceName);
        return idEntity.prefix + materialCode + format + dc + productionLine + count
                + getFixedLengthCode(nextValue, idEntity.getCodeLength());
    }

    /**
     * 标签管理-厂内标签条码
     *
     * @param materialCode
     * @param date
     * @param productionLine
     * @param quantity
     * @param dc
     * @return
     */
    public String generatorFactoryLabelCode(String materialCode, Date date, String productionLine, String quantity, String dc) {
        IdEntity entity = IdGeneratorConfig.FACTORY_LABEL_CODE;
        //偏移 -8小时，箱号生成日期
        DateTime dateTime = DateUtil.offsetHour(date, -8);
        String format = DateUtil.format(dateTime, DAY_YY_FORMATTER);
        String sequenceName = entity.getSequenceName() + "_" + materialCode + format + dc + productionLine;
        long nextValue = sequence.nextPrefixValue(entity.getSequenceName(), sequenceName);
        return entity.prefix + materialCode + format + dc + productionLine + quantity
                + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String getFeedingLabelCode(String finishedProductMaterialCode, String model, Date printTime, String materialCode, String classes, Integer count) {
        IdEntity entity = IdGeneratorConfig.FEEDING_LABEL_CODE;
        DateTime dateTime = DateUtil.offsetHour(printTime, 0);
        // 截取成品料号后四位
        finishedProductMaterialCode = finishedProductMaterialCode.substring(finishedProductMaterialCode.length() - 4, finishedProductMaterialCode.length());
        String format = DateUtil.format(dateTime, DAY_YY_FORMATTER);
        String sequenceName = entity.getSequenceName() + "_" + finishedProductMaterialCode + "-" + model + materialCode;
        long nextValue = sequence.nextPrefixValue(entity.getSequenceName(), sequenceName);
        // 成品料后后四位 + 铜片类别 + DC(原材料批次) + 日期(yMMdd) + 班别(A.白班8:00-20:00 B.晚班20:00-8:00) + 打印数量 + 流水号
        return entity.prefix + finishedProductMaterialCode + "-" + model + materialCode + format + classes + String.valueOf(count)
                + getFixedLengthCode(nextValue, entity.getCodeLength());
    }


    public String generatorStationYieldWarningCode() {
        IdEntity entity = IdGeneratorConfig.STATION_YIELD_WARNING;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + DateUtil.format(new Date(), DATE_HOUR_FORMATTER)
                + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    /**
     * C0001标签记录
     *
     * @return
     */
    public String getC0001Label(String labelType) {
        IdEntity identity = IdGeneratorConfig.C0001_Label_LABEL_CODE;
        String sequenceName = identity.getSequenceName() + "_" + labelType;
        long nextValue = sequence.nextPrefixValue(identity.getSequenceName(), sequenceName);

        // nextValue到99999之后会变成100000，返回的流水码会变成00000，需要再次获取变成00001
        if ((int) nextValue % 100000 == 0) {
            nextValue = sequence.nextPrefixValue(identity.getSequenceName(), sequenceName);
        }
        return identity.prefix + getFixedLengthCode(nextValue, identity.getCodeLength());
    }

    /**
     * C0015标签记录
     *
     * @return
     */
    public String getC0015Label(String labelType) {
        IdEntity identity = IdGeneratorConfig.C0015_Label_LABEL_CODE;
        String sequenceName = identity.getSequenceName() + "_" + labelType;
        long nextValue = sequence.nextPrefixValue(identity.getSequenceName(), sequenceName);

        int quotient = (int) nextValue / 10;
        // nextValue到9999之后会变成10000，返回的流水码会变成0000，需要再次获取变成0001
        if ((int) nextValue % 10000 == 0) {
            nextValue = sequence.nextPrefixValue(identity.getSequenceName(), sequenceName);
        }
        return identity.prefix + getFixedLengthCode(nextValue, identity.getCodeLength());
    }

    /**
     * C0002标签记录
     *
     * @return
     */
    public String getC0002Label(String labelType) {
        IdEntity identity = IdGeneratorConfig.C0002_Label_LABEL_CODE;
        String sequenceName = identity.getSequenceName() + "_" + labelType;
        long nextValue = sequence.nextPrefixValue(identity.getSequenceName(), sequenceName);

        // nextValue到9999999之后会变成100000000，返回的流水码会变成0000000，需要再次获取变成0000001
        if ((int) nextValue % 100000000 == 0) {
            nextValue = sequence.nextPrefixValue(identity.getSequenceName(), sequenceName);
        }
        return identity.prefix + getFixedLengthCode(nextValue, identity.getCodeLength());
    }

    public String generateGaugeSheetCode() {
        IdEntity entity = IdGeneratorConfig.gauge_sheet_code;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generateInspectCode() {
        IdEntity entity = IdGeneratorConfig.INSPECT_CODE;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    /**
     * 序列号喷码规则
     *
     * @param orderId
     * @param materialCode
     * @param lineClass
     * @param serialNumberPrefix
     * @param codeLength
     * @return
     */
    public String getSerialNumberMarking(String orderId, String materialCode, String lineClass, String serialNumberPrefix, Integer codeLength) {
        IdEntity identity = IdGeneratorConfig.MARKING_CODE;
        identity.codeLength = codeLength;
        identity.prefix = serialNumberPrefix;
        long nextValue = sequence.nextPrefixValue(identity.getSequenceName(), orderId + "_" + materialCode + "_" + lineClass + "_" + codeLength + "_" + identity.prefix);
        return getFixedLengthCode(nextValue, identity.getCodeLength());
    }


    public String getFilmLabel(String orderId, String batchNumber) {
        IdEntity entity = IdGeneratorConfig.FILM_APPLICATION_LABEL;
        String sequenceName = orderId + "/" + batchNumber;
        long nextValue = sequence.nextPrefixValue(entity.getSequenceName(), sequenceName);
        return entity.prefix + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String getSerialNum(String orderId, String batchNumber) {
        IdEntity entity = IdGeneratorConfig.APPEARANCE_CHECK_LABEL;
        String sequenceName = orderId + "/" + batchNumber;
        long nextValue = sequence.nextPrefixValue(entity.getSequenceName(), sequenceName);
        return entity.prefix + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String getExaminationScopeId() {
        IdEntity entity = IdGeneratorConfig.EXAMINATION_SCOPE_ID;
        long nextValue = sequence.nextValue(entity.getSequenceName());
        return entity.prefix + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String getQuestionId() {
        IdEntity entity = IdGeneratorConfig.EXAM_QUESTION_BANK_ID;
        String format = DateUtil.format(new Date(), DAY_YY_FORMATTER);
        String sequenceName = entity.getSequenceName() + "_" + format;
        long nextValue = sequence.nextPrefixValue(entity.getSequenceName(), sequenceName);
        return entity.prefix + format + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String getExamPaperId() {
        IdEntity entity = IdGeneratorConfig.EXAM_PAPER_ID;
        String format = DateUtil.format(new Date(), DAY_YY_FORMATTER);
        String sequenceName = entity.getSequenceName() + "_" + format;
        long nextValue = sequence.nextPrefixValue(entity.getSequenceName(), sequenceName);
        return entity.prefix + format + getFixedLengthCode(nextValue, entity.getCodeLength());
    }

    public String generatorScanPackageCode(String orderId, Date packageTime) {
        IdEntity entity = IdGeneratorConfig.SCAN_PACKAGE_CODE;
        String format = DateUtil.format(packageTime, DAY_FORMATTER);
        String sequenceName = entity.getSequenceName() + "_" + orderId + format;
        long nextValue = sequence.nextPrefixValue(entity.getSequenceName(), sequenceName);
        return "YK" + format + getFixedLengthCode(nextValue, entity.getCodeLength()) + orderId;
    }
}
