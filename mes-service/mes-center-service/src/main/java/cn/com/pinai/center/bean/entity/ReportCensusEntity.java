package cn.com.pinai.center.bean.entity;

import cn.hutool.core.util.NumberUtil;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * @author sw
 * @date 2022/1/25 17:42
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReportCensusEntity {

    private Integer total;

    private Integer okNum;

    private Integer ngNum;

    /**
     * 计算良率，乘100
     */
    public double getYieldRate() {
        if (okNum == 0 || total == null) {
            return 0;
        }
        return NumberUtil.div((float) okNum, (float) total, 4, RoundingMode.HALF_UP) * 100;
    }

    /**
     * 计算良率
     */
    public BigDecimal getYield() {
        if (okNum == 0 || total == null) {
            return new BigDecimal("0");
        }
        BigDecimal a = new BigDecimal(okNum);
        BigDecimal b = new BigDecimal(total);
        return a.divide(b,4,BigDecimal.ROUND_DOWN).multiply(new BigDecimal("100"));
    }

    public int getBadRate() {
        if (ngNum == 0 || total == null) {
            return 0;
        }

        return (int)NumberUtil.mul(NumberUtil.div((float) ngNum, (float) total, 2, RoundingMode.HALF_UP), 100);
    }
}
