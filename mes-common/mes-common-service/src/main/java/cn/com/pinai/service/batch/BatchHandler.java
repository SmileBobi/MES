package cn.com.pinai.service.batch;

public interface BatchHandler<T> {

    /**
     * 检查实体存在
     *
     * @param identifyingId 识别id
     */
    T checkEntityExist(String identifyingId);

    /**
     * 批处理程序重置密码
     *
     * @param identifyingId 识别id
     * @return {@link Boolean}
     */
    default void batchResetPasswordHandler(T t, String identifyingId) {
    }

    /**
     * 批量审核处理程序
     *
     * @param identifyingId 识别id
     * @return {@link Boolean}
     */
    default void batchReviewHandler(T t, String identifyingId) {
    }

    /**
     * 对审查批处理程序
     *
     * @param identifyingId 识别id
     * @return {@link Boolean}
     */
    default void batchAgainstReviewHandler(T t, String identifyingId) {
    }

    /**
     * 批量删除处理程序
     *
     * @param identifyingId 识别id
     * @return {@link Boolean}
     */
    default void batchDeleteHandler(T t, String identifyingId) {
    }

    /**
     * 批处理命令关闭处理程序
     *
     * @param t             t
     * @param identifyingId 识别id
     */
    default void batchOrderCloseHandler(T t, String identifyingId) {

    }
}
