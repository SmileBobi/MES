package cn.com.pinai.core.helper;

import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;

public class PasswordHelper {

    /**
     * 密码加密
     *
     * @param password 明文密码
     * @return 加密后的密码
     */
    public static String encryptPassword(String password) {
        return SecureUtil.sha256(SecureUtil.sha256(password) + SecureUtil.sha256(StrUtil.reverse(password)) + SecureUtil.sha256(password));
    }

    public static void main(String[] args) {
        String password = "888888";
        String s = encryptPassword(password);
        System.out.println(s);
    }

}
