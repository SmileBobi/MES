package cn.com.pinai.center.bean.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 工艺路线详细
 *
 * @author pinai
 * @date 2022/01/14
 */
@Data
public class ProcessRouteDetailsEntity implements Serializable {

    private String processRouteCode;

    private String processRouteName;

    private List<ProcessEntity> processList;
}

