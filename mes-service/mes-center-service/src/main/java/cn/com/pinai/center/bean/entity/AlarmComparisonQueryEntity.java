package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/28 8:48
 */
@Data
public class AlarmComparisonQueryEntity extends PageQueryEntity {
    @Query(queryType = QueryType.EQ)
    private String id;
    @Query(queryType = QueryType.LIKE)
    private String code;
    @Query(queryType = QueryType.LIKE)
    private String description;
    @Query(queryType = QueryType.LIKE)
    private String deviceId;
}
