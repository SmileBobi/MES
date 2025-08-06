package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/28 9:05
 */
@Data
public class MaintenancePersonnelQueryEntity extends PageQueryEntity {
    @Query(queryType = QueryType.EQ)
    private String id;

    @Query(queryType = QueryType.LIKE)
    private String personalNo;

    @Query(queryType = QueryType.LIKE)
    private String name;

    @Query(queryType = QueryType.LIKE)
    private String extra;

    @Query(queryType = QueryType.EQ)
    private String personType;
}
