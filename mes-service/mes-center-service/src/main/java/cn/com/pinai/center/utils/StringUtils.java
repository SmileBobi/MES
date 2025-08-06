package cn.com.pinai.center.utils;

public class StringUtils {
    /**
     * 根据输入的版本号返回下一个版本号。
     * 如果输入的是单个字母（如'A'），则返回'A01'。
     * 如果输入的是带数字的版本号（如'A01'），则返回下一个版本号（如'A02'）。
     *
     * @param version 输入的版本号
     * @return 下一个版本号
     */
    public static String getNextVersion(String version) {
        if (version == null || version.isEmpty()) {
            throw new IllegalArgumentException("Version cannot be null or empty.");
        }

        char firstChar = version.charAt(0);
        boolean isSingleLetter = Character.isLetter(firstChar) && version.length() == 1;

        if (isSingleLetter) {
            return firstChar + "01";
        }

        int numberPartLength = version.length() - 1;
        int numberPart = Integer.parseInt(version.substring(1));
        int nextNumberPart = numberPart + 1;

        // Format the number part to ensure it has the same length as the original.
        String formattedNextNumberPart = String.format("%0" + numberPartLength + "d", nextNumberPart);

        return firstChar + formattedNextNumberPart;
    }
    /**
     * 从字符串的指定位置开始截取指定长度的字符
     *
     * @param str 原始字符串
     * @param start 起始位置（从1开始）
     * @param length 截取长度
     * @return 截取后的字符串
     * @throws IllegalArgumentException 如果起始位置或长度无效
     */
    public static String substring(String str, int start, int length) {
        if (str == null) {
            throw new IllegalArgumentException("输入字符串不能为空");
        }
        if (start < 1 || start > str.length()) {
            throw new IllegalArgumentException("起始位置无效");
        }
        if (length < 0 || start + length - 1 > str.length()) {
            throw new IllegalArgumentException("截取长度无效");
        }
        return str.substring(start - 1, start + length - 1);
    }

    /**
     * 校验 factoryLabel 是否包含三个 #，并且 c 部分是数字
     *
     * @param factoryLabel 厂内标签字符串
     * @return 校验结果
     */
    public static boolean isValidFactoryLabel(String factoryLabel) {
        if (org.apache.commons.lang3.StringUtils.isBlank(factoryLabel)) {
            return false;
        }

        String[] parts = factoryLabel.split("#");
        if (parts.length != 4) {
            return false;
        }

        try {
            Double.parseDouble(parts[2]);
        } catch (NumberFormatException e) {
            return false;
        }

        return true;
    }
}
