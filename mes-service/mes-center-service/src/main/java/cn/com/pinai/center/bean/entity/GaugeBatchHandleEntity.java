package cn.com.pinai.center.bean.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GaugeBatchHandleEntity implements Serializable {

    private Integer total;

    private Integer failCount = 0;

    private Integer successCount = 0;

    private List<GaugeHandleEntity> resultInfo = new ArrayList<>();

    public GaugeBatchHandleEntity(Integer total) {
        this.total = total;
    }
}
