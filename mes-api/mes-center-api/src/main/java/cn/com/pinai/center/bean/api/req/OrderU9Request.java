package cn.com.pinai.center.bean.api.req;

import lombok.Data;

/**
 * U9 订单同步实体
 */
@Data
public class OrderU9Request {
    //单据编号
    private String docno;
    //订单料号
    private String code;
    //生产单位
    private String unit;
    //单位名称
    private String unitname;
    //生产数量
    private String productqty;
}
