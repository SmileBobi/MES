package cn.com.pinai.core.helper;

/**
 * 正则校验
 */
public class RegularHelper {
    public static final String NUMBER_PATTERN="^[1-9]\\d*|0$";//非负整数

    public static final String POSITIVE_INTEGER="^[1-9]\\d*$";//正整数
    public static final String NUMBER_INTEGER="-?\\d+";//整数

    // 仅为数值类型，最多四位小数
    public static final String FOUR_DECIMAL = "\\b\\d+(\\.\\d{1,4})?\\b";
    // 仅为数值类型，最多两位小数
    public static final String TWO_DECIMAL = "^\\d+(\\.\\d{1,2})?$";

    /**
     * 校验非负整数
     */
    public static Boolean checkNotNegtiveInteger(String input) {
        return input.matches(NUMBER_PATTERN);
    }
    /**
     * 校验正整数
     */
    public static Boolean checkPositiveInteger(String input) {
        return input.matches(POSITIVE_INTEGER);
    }
    /**
     * 校验整数
     */
    public static Boolean checkNumberInteger(String input) {
        return input.matches(NUMBER_INTEGER);
    }
    /**
     * 校验最多五个数字，小数点前最多四位小数
     */
    public static Boolean checkFourDecimal(String input) {
        return input.matches(FOUR_DECIMAL);
    }
    /**
     * 校验最多五个数字，小数点前最多两位小数
     */
    public static Boolean checkTwoDecimal(String input) {
        return input.matches(TWO_DECIMAL);
    }
}
