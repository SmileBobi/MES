package cn.com.pinai.center.bean.entity;

import lombok.Data;

/**
 * 3514激光焊接其它参数信息(两个图层的数据)
 *
 * @author ljz
 * @date 2024/3/25 15:08
 */
@Data
public class LaserAutomationOtherArrayDataEntity {

    private LaserAutomationOtherDataEntity dataA;

    private LaserAutomationOtherDataEntity dataB;

}

