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
 * @author pinai
 * @since 2022-04-21 10:03:33
 */
@Data
@TableName("t_scan_package_records")
public class ScanPackageRecordsDO extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 料号
     */
    private String materialCode;

    /**
     * 箱号
     */
    private String packageCode;

    /**
     * 箱子容量
     */
    private Integer packageCapacity;

    /**
     * 完成数量
     */
    private Integer accomplishQuantity;

    /**
     * 操作人
     */
    private String operationUser;

    /**
     * 操作时间
     */
    private Date operationTime;

    /**
     * 箱子流水
     */
    private String packageNumber;

}
