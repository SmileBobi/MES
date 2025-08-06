package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 治具图纸上传查询实体
 *
 * @author ljzhong
 */
@Data
public class GaugeSheetQueryEntity extends ObjectEntity {

    @Query(queryType = QueryType.LIKE)
    private String sheetCode;

    @Query(queryType = QueryType.LIKE)
    private String sheetName;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createUserName;

}
