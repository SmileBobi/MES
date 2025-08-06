package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.util.List;

/**
 * <p>
 * 扫码报工表
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ScanCodeReportPackageCodeEntity extends ObjectEntity {

    /**
     * 箱号
     */
    @Query(queryType = QueryType.LIKE_RIGHT)
    private String packageCode;

}