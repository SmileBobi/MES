package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 焊盘校验子表(序列号点位报工表)查询实体
 *
 * @author ljzhong
 */
@Data
public class SolderPadMaterialPointQueryEntity extends ObjectEntity {

    @Query(queryType = QueryType.EQ)
    private String materialProductionCode;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;
}
