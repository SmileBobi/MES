package cn.com.pinai.center.utils;

import org.apache.poi.xssf.usermodel.XSSFChart;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPlotArea;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTScaling;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTValAx;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class ExcelUtils {
    /**
     * 设置excel内置图表坐标Y轴
     * @param chart
     * @param minValue
     * @param maxValue
     */
    public static void modifyYAxis(XSSFChart chart, double minValue, double maxValue) {
        CTPlotArea plotArea = chart.getCTChart().getPlotArea();
        List<CTValAx> valueAxes = plotArea.getValAxList(); // 获取所有值轴

        if (!valueAxes.isEmpty()) {
            CTValAx valueAxis = valueAxes.get(0); // 假设我们只修改第一个值轴，根据实际情况调整
            CTScaling scaling = valueAxis.addNewScaling();
            scaling.addNewMin().setVal(minValue);
            scaling.addNewMax().setVal(maxValue);
        }
    }

    /**
     * 从给定的字符串列表中读取下一个值
     * 如果列表为空或未初始化，则返回null
     * 此方法使用AtomicInteger来确保线程安全，特别是在多线程环境下
     * 通过取模操作来循环读取列表中的值，确保在到达列表末尾后从头开始读取
     *
     * @param list 字符串列表，从中读取下一个值
     * @return 列表中的下一个值，如果列表为空或未初始化，则返回null
     */
    public static String readNextValue(List<String> list) {
        // 检查列表是否为空或未初始化
        if (list == null || list.isEmpty()) {
            return null;
        }
        // 使用AtomicInteger来跟踪当前读取的索引，以确保线程安全
        AtomicInteger index = new AtomicInteger(0);
        // 读取当前索引对应的值
        String value = list.get(index.get());
        // 更新索引，通过取模操作来循环读取列表中的值
        index.set((index.get() + 1) % list.size());
        // 返回读取的值
        return value;
    }
}
