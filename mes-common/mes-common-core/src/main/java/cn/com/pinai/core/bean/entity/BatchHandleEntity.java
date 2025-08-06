package cn.com.pinai.core.bean.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BatchHandleEntity implements Serializable {

    private String operationType;

    private Integer total;

    private Integer failCount = 0;

    private Integer successCount = 0;

    private List<HandleEntity> resultInfo=new ArrayList<>();

    public BatchHandleEntity(String operationType, Integer total) {
        this.operationType = operationType;
        this.total = total;
    }
}
