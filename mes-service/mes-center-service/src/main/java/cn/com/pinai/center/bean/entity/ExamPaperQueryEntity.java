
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

/**
 * @author ljz
 * @date 2024/10/11
 * @description 试卷查询实体
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ExamPaperQueryEntity extends ObjectEntity {

    @Query(queryType = QueryType.LIKE)
    private String paperId;

    @Query(queryType = QueryType.LIKE)
    private String paperName;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(field = "update_user", queryType = QueryType.IN)
    private List<String> updateUserIds;

    private String updateUserName;

    @Query(field = "update_time", queryType = QueryType.BETWEEN)
    private List<Date> updateTimeInterval;

}
