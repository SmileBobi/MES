package cn.com.pinai.core.bean.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 批处理请求
 *
 * @author pinai
 * @date 2021/12/31
 */
@Data
public class BatchEntity implements Serializable {

    private String operationType;

    private List<String> identifyingList;
}
