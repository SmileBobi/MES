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
* 证书审批人表
* </p>
*
* @author pinai
* @since 2024-01-15 14:27:17
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class CertificateApprovalUserQueryEntity extends ObjectEntity {


    @Query
    private Integer id;

    /**
     * 用户编号
     */
    @Query
    private String userId;

    /**
     * 姓名
     */
    @Query(queryType = QueryType.LIKE)
    private String nickname;

    /**
     * 手机号
     */
    @Query(queryType = QueryType.LIKE)
    private String phone;

    /**
     * 1:工程部 2：品保部
     */
    @Query(queryType = QueryType.EQ)
    private Integer department;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;
}