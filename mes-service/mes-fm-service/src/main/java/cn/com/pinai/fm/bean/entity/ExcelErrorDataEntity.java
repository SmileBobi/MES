package cn.com.pinai.fm.bean.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * excel错误文件
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ExcelErrorDataEntity {

    /**
     * 所有的处理数据
     */
    private List<?> dataList;

    /**
     * 所有的错误数据
     */
    private List<?> failData;

    /**
     * 所有的错误信息
     */
    private List<String> errorMessageList;

    /**
     * 异常信息
     */
    private String errorMsg;

}
