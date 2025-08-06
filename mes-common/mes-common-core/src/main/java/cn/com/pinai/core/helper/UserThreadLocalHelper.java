package cn.com.pinai.core.helper;


import cn.com.pinai.core.bean.entity.UserSessionEntity;

/**
 * 用户线程本地辅助
 *
 * @author pinai
 * @date 2021/12/30
 */
public class UserThreadLocalHelper {

    private static final ThreadLocal<String> USER_ID_LOCAL = new ThreadLocal<>();

    private static final ThreadLocal<String> USER_NAME_LOCAL = new ThreadLocal<>();

    private static final ThreadLocal<UserSessionEntity> USER_INFO = new ThreadLocal<>();

    public static void setUserInfo(UserSessionEntity info) {
        USER_INFO.set(info);
    }

    public static UserSessionEntity getUserInfo() {
        return USER_INFO.get();
    }

    public static void removeUserInfo() {
        USER_INFO.remove();
    }

    public static void setUserId(String info) {
        USER_ID_LOCAL.set(info);
    }

    public static String getUserId() {
        return USER_ID_LOCAL.get();
    }

    public static void removeUserId() {
        USER_ID_LOCAL.remove();
    }

    public static void setUserName(String info) {
        USER_NAME_LOCAL.set(info);
    }

    public static String getUserName() {
        return USER_NAME_LOCAL.get();
    }

    public static void removeUserName() {
        USER_NAME_LOCAL.remove();
    }

}
