package cn.com.pinai.center.bean.entity;

import lombok.Data;

@Data
public class ShiftsProductMaterialEntity {

    /**
     * 班次类型 ('day' 表示白班，'night' 表示夜班)
     */
    private String shiftType;

    /**
     * 料号
     */
    private String materialCode;

}
