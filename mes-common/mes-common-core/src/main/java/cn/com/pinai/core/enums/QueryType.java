package cn.com.pinai.core.enums;

/**
 * 查询类型
 */
public enum QueryType {

    /**
     * 相等
     */
    EQ,

    /**
     * 不相等
     */
    NE,

    /**
     * 大于等于
     */
    GE,

    /**
     * 大于
     */
    GT,

    /**
     * 小于等于
     */
    LE,

    /**
     * 小于
     */
    LT,

    /**
     * 左右模糊
     */
    LIKE,

    /**
     * 左模糊
     */
    LIKE_LEFT,

    /**
     * 右模糊
     */
    LIKE_RIGHT,

    /**
     * 包含
     */
    IN,

    BETWEEN;

}
