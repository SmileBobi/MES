package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * <p>
 *
 * </p>
 *
 * @author junhe
 * @since 2024-03-05 11:35:07
 */
@Data
@TableName("t_gauge_engineer")
public class GaugeEngineerDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String gaugeCode;

    private String gaugeName;

    private String engineerFileName;

    private String engineerFileAddress;

    private String originalFileName;



}
