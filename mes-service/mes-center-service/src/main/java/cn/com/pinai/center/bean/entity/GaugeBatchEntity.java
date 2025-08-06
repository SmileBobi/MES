package cn.com.pinai.center.bean.entity;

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
public class GaugeBatchEntity implements Serializable {

    private List<String> identifyingList;

    private Integer useCount;

    private String category;

}
