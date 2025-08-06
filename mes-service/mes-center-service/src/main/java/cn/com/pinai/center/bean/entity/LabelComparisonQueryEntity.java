package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LabelComparisonQueryEntity extends ObjectEntity {

    @Query(queryType = QueryType.LIKE)
    private String customCode;

    @Query(queryType = QueryType.LIKE)
    private String customLabel;

    @Query(queryType = QueryType.LIKE)
    private String factoryLabel;

    @Query(queryType = QueryType.EQ)
    private Integer result;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;


}
