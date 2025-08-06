package cn.com.pinai.core.bean.resp;

import cn.com.pinai.core.constant.CommonOutput;
import lombok.Data;

import java.util.Collections;
import java.util.List;

/**
 * 分页结果
 */
@Data
public class PageResult<T> extends CommonOutput {

    private long pageIndex = 1;

    private long pageSize = 10;

    private long total;

    private List<T> data;

    /***
     * pda发货数量
     */
    private long shippingQuantity;

    public PageResult() {
        this(0, Collections.emptyList());
    }

    public PageResult(long total, List<T> data) {
        this.total = total;
        this.data = data;
    }

    public PageResult(long pageIndex, long pageSize, long total, List<T> data) {
        this.pageIndex = pageIndex;
        this.pageSize = pageSize;
        this.total = total;
        this.data = data;
    }

    public static PageResult empty() {
        return new PageResult<>();
    }

}
