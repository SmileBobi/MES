package cn.com.pinai.center.utils;

import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.List;
@Slf4j
public class BigDecimalUtils {
    /**
     * 计算给定数字列表的标准差。
     *
     * @param numbers 包含要计算标准差的数字的列表。不能为null或空。
     * @return BigDecimal 表示给定数字列表的标准差。
     * @throws IllegalArgumentException 如果数字列表为null或空，则抛出此异常。
     */
    public static BigDecimal calculateStandardDeviation(List<BigDecimal> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException("Numbers list cannot be null or empty.");
        }

        // Step 1: Calculate the mean (average)
        BigDecimal sum = BigDecimal.ZERO;
        BigDecimal count = BigDecimal.ZERO;
        for (BigDecimal number : numbers) {
            sum = sum.add(number);
            count = count.add(BigDecimal.ONE);
        }
        log.info("sum:{},count:{}",sum,count);
        BigDecimal mean = sum.divide(count, MathContext.DECIMAL128);

        // Step 2: Calculate the squared differences from the mean
        BigDecimal sqDiffSum = BigDecimal.ZERO;
        for (BigDecimal number : numbers) {
            BigDecimal diff = number.subtract(mean);
            BigDecimal sqDiff = diff.multiply(diff);
            sqDiffSum = sqDiffSum.add(sqDiff);
        }
        log.info("sqDiffSum:{},count:{}",sqDiffSum,count);
        // Step 3: Calculate the variance
        BigDecimal variance = sqDiffSum.divide(count, MathContext.DECIMAL128);

        // Step 4: Calculate the standard deviation as the square root of the variance
        BigDecimal standardDeviation = sqrt(variance, MathContext.DECIMAL64);

        return standardDeviation;
    }
    /**
     * 计算BigDecimal类型值的平方根的辅助方法。
     * 使用牛顿迭代法来逐步逼近真实平方根。
     *
     * @param value 要计算平方根的BigDecimal类型数值。
     * @param mc MathContext对象，用于指定计算时的精度上下文。
     * @return 计算得到的平方根的BigDecimal类型数值。
     */
    private static BigDecimal sqrt(BigDecimal value, MathContext mc) {
        if (value == null || mc == null || value.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Value must be positive and non-null, MathContext also must be non-null");
        }
        BigDecimal x0 = BigDecimal.ONE; // Initial guess
        BigDecimal x1 = x0.add(value.divide(x0, mc)).divide(BigDecimal.valueOf(2), mc); // Newton's method
        while (x1.compareTo(x0) != 0) {
            x0 = x1;
            x1 = x0.add(value.divide(x0, mc)).divide(BigDecimal.valueOf(2), mc);
        }
        return x1;
    }


    /**
     * 计算LCLX值
     * x-0.577*r
     * @param x 输入参数x，表示某种计算中的一个变量
     * @param r 输入参数r，表示另一个计算中的变量，通常与x相关联
     * @return 返回计算出的LCLX值，是一个BigDecimal类型，保证精确度
     */
    public static BigDecimal calculatelclx(BigDecimal x, BigDecimal r) {
        BigDecimal onePoint645 = BigDecimal.valueOf(0.577);
        BigDecimal uclx = onePoint645.multiply(r);
        // 返回x减去uclx的结果，即为计算出的LCLX值
        return x.subtract(uclx);
    }

    /**
     * 计算uclx的值
     * x+0.577*r
     */
    public static BigDecimal calculateUclx(BigDecimal x, BigDecimal r) {
        BigDecimal onePoint645 = BigDecimal.valueOf(0.577);
        BigDecimal uclx = onePoint645.multiply(r);
        return x.add(uclx);
    }
    /**
     * 计算cpk的值：cp*(1-ca)
     * @param cp
     * @param ca
     * @return
     */
    public static BigDecimal calculateCpk(BigDecimal cp, BigDecimal ca) {
        // 首先计算 1 - ca
        BigDecimal oneMinusCa = BigDecimal.ONE.subtract(ca);
        // 然后计算 cp * (1 - ca)
        BigDecimal result = cp.multiply(oneMinusCa);
        return result;
    }

    /**
     * cp值计算
     * @param AL27
     * @return
     */
    public static BigDecimal calculateCp(BigDecimal AL27) {
        BigDecimal six = BigDecimal.valueOf(6);
        BigDecimal product = six.multiply(AL27);
        BigDecimal pointOne = BigDecimal.valueOf(0.1);
        // 保留3位小数，使用四舍五入
        return pointOne.divide(product, 3, BigDecimal.ROUND_HALF_UP);
    }



    /**
     * 根据给定的参数计算特定表达式的结果。
     * 该方法主要用于计算一个基于给定和、数量以及K6值的特定数学表达式的结果。
     *
     * @param sum 代表总和的BigDecimal对象。
     * @param count 代表数量的BigDecimal对象。
     * @param K6 一个常量值，代表计算中的固定数值K6。
     * @return 返回表达式计算结果的BigDecimal对象，结果保留三位小数。
     */
    public static BigDecimal calculateExpression(BigDecimal sum, BigDecimal count,BigDecimal K6) {
        BigDecimal average = sum.divide(count, 10, RoundingMode.HALF_UP); // 计算平均值，保留10位小数以确保精度
        BigDecimal subtractedValue = average.subtract(K6).negate();
        BigDecimal finalResult = subtractedValue.multiply(new BigDecimal("2")).divide(new BigDecimal("0.1"), 3, RoundingMode.HALF_UP); // 结果保留三位小数
        return finalResult;
    }
    /**
     * 计算UCLR值
     *
     * @param sum 总和，参与计算的数值的总和
     * @param count 数量，参与计算的数值的数量
     * @return UCLR值，计算结果保留3位小数
     */
    public static BigDecimal calculateUclr(BigDecimal sum, BigDecimal count) {
        BigDecimal average = sum.divide(count, 10, RoundingMode.HALF_UP); // 计算平均值，保留10位小数以确保精度
        return average.multiply(new BigDecimal("2.115")).setScale( 3, RoundingMode.HALF_UP); // 结果保留3位小数
    }

    /**
     * 计算生产率，结果保留一位小数。
     *
     * @param totalDemand 总需求
     * @param standardCapacity 标准产能
     * @return 生产率，保留一位小数
     */
    public static BigDecimal calculateProductionRate(long totalDemand, long standardCapacity) {
        BigDecimal demand = BigDecimal.valueOf(totalDemand);
        BigDecimal capacity = BigDecimal.valueOf(standardCapacity);

        // 计算 (总需求 / 标准产能) / 10
        BigDecimal rate = demand.divide(capacity, 2, RoundingMode.HALF_UP).divide(BigDecimal.TEN, 2, RoundingMode.HALF_UP);

        return rate;
    }
}
