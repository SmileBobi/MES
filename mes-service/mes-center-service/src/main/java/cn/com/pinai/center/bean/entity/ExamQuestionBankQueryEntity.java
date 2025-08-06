package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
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
public class ExamQuestionBankQueryEntity extends ObjectEntity {

    @Query(queryType = QueryType.EQ)
    private Integer questionId;

    @Query(queryType = QueryType.LIKE)
    private String questionType;

    @Query(queryType = QueryType.LIKE)
    private String machineTypeName;

    @Query(queryType = QueryType.EQ)
    private String scopeId;

    @Query(queryType = QueryType.LIKE)
    private String questionContent;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

}
