package cn.com.pinai.center.bean.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class ProductionLineTimeEntity implements Serializable {

    private String shift;

    private Date startTime;

    private Date endTime;

}
