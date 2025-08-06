package cn.com.pinai.center.bean.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 治具相关文件
 *
 * @author ljz
 * @date 2023/03/06
 */
@Data
public class GaugeFileEntity implements Serializable {

    private List<GaugeFileDetailsEntity> fileList;

}

