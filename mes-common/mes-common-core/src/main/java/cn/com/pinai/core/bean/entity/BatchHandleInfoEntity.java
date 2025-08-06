package cn.com.pinai.core.bean.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 批处理信息实体
 *
 * @author pinai
 * @date 2022/01/04
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BatchHandleInfoEntity implements Serializable {

    private String identifyingId;

    private String operationType;
}
