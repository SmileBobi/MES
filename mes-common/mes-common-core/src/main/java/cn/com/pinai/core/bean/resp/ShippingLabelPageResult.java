package cn.com.pinai.core.bean.resp;

import cn.com.pinai.core.constant.CommonOutput;
import lombok.Data;

import java.util.Collections;
import java.util.List;

/**
 * 分页结果
 */
@Data
public class ShippingLabelPageResult<T> extends CommonOutput {

    private long pageIndex = 1;

    private long pageSize = 10;

    private long total;

    private List<T> data;

    private Integer shippingQuantity;

    public ShippingLabelPageResult() {
        this(0, Collections.emptyList());
    }

    public ShippingLabelPageResult(long total, List<T> data) {
        this.total = total;
        this.data = data;
    }

    public ShippingLabelPageResult(long pageIndex, long pageSize, long total, List<T> data, Integer shippingQuantity) {
        this.pageIndex = pageIndex;
        this.pageSize = pageSize;
        this.total = total;
        this.data = data;
        this.shippingQuantity = shippingQuantity;
    }

    public static ShippingLabelPageResult empty() {
        return new ShippingLabelPageResult<>();
    }

}
