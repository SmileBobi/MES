package cn.com.pinai.core.helper;

import cn.hutool.core.util.StrUtil;
import org.springframework.web.multipart.MultipartFile;

public class FileHelper {

    public static String getSuffix(MultipartFile file) {
        if (file == null) {
            return StrUtil.EMPTY;
        }
        return getSuffix(file.getOriginalFilename());
    }

    public static String getNameExcludeSuffix(String originalFileName) {
        if (StrUtil.isBlank(originalFileName)) {
            return StrUtil.EMPTY;
        }
        int index = originalFileName.lastIndexOf(StrUtil.DOT);
        if (index == -1) {
            return originalFileName;
        } else {
            return originalFileName.substring(0, index);
        }
    }

    public static String getSuffix(String originalFileName) {
        if (StrUtil.isBlank(originalFileName)) {
            return StrUtil.EMPTY;
        }
        int index = originalFileName.lastIndexOf(StrUtil.DOT);
        if (index == -1) {
            return StrUtil.EMPTY;
        } else {
            return originalFileName.substring(index + 1);
        }
    }

}
