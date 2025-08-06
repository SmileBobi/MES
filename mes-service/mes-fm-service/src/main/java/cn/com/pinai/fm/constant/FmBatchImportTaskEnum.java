package cn.com.pinai.fm.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * excel批处理标识
 */
@Getter
@AllArgsConstructor
public enum FmBatchImportTaskEnum {

    /**
     * 工艺路线批处理
     */
    PROCESSROUTE("processRoute"),

    /**
     * 尺寸测试数据
     */
    SIZETESTDATA("sizeTestData"),

    /**
     * 拉力测试数据
     */
    PULLTESTDATA("pullTestData"),

    /**
     * 扭力测试数据
     */
    TORSIONTESTDATA("torsionTestData");


    private final String identifier;

    public static FmBatchImportTaskEnum getEnumByIdentifier(String identifier) {
        for (FmBatchImportTaskEnum identifierEnum : FmBatchImportTaskEnum.values()) {
            if (identifierEnum.identifier.equals(identifier)) {
                return identifierEnum;
            }
        }
        return null;
    }

}
