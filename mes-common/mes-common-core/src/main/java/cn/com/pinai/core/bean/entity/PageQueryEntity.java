package cn.com.pinai.core.bean.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.checkerframework.checker.units.qual.A;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageQueryEntity extends ObjectEntity {

    private static final String ASC = "ASC";
    private static final String DESC = "DESC";

    private static final int DEFAULT_PAGE_SIZE = 10;

    /**
     * 每页数量
     */
    private long pageSize = DEFAULT_PAGE_SIZE;

    /**
     * 第几页
     */
    private long pageIndex = 1;

    /**
     * 排序依据
     */
    private String orderBy;

    /**
     * 排序按照倒序还是正序
     */
    private String orderDirection = DESC;

    public PageQueryEntity(long pageIndex, long pageSize) {
        this.setPageIndex(pageIndex);
        this.setPageSize(pageSize);
    }

    public long getPageIndex() {
        if (pageIndex < 1) {
            return 1;
        }
        return pageIndex;
    }

    public PageQueryEntity setPageSize(long pageSize) {
        if (pageSize < 1) {
            pageSize = DEFAULT_PAGE_SIZE;
        }
        this.pageSize = pageSize;
        return this;
    }

    public long getOffset() {
        return (getPageIndex() - 1) * getPageSize();
    }

}
