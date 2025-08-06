package cn.com.pinai.center.bean.entity;

import lombok.Data;

/**
 * @Author: sw
 * @Description:
 * @Date: create in 2023/05/08 8:48
 */
@Data
public class TcoLotEntity {
    private String tcoLot1;
    private String tcoLot2;
    private String tcoLot3;
    private String tcoLot4;
    private String tcoLot5;
    private String tcoLot6;

    /**
     * 添加批次号值
     *
     * @param type
     * @param tcoLot
     * @return
     */
    public void setTcoLotData(Integer type, String tcoLot) {
        switch (type) {
            case 1:
                this.tcoLot1 = tcoLot;
            case 2:
                this.tcoLot2 = tcoLot;
            case 3:
                this.tcoLot3 = tcoLot;
            case 4:
                this.tcoLot4 = tcoLot;
            case 5:
                this.tcoLot5 = tcoLot;
            case 6:
                this.tcoLot6 = tcoLot;
            default:
                break;
        }
    }
}
