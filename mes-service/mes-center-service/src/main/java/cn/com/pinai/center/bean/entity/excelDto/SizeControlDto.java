package cn.com.pinai.center.bean.entity.excelDto;

import lombok.Data;

@Data
public class SizeControlDto {
    //站别
    private String station;
    //尺寸标准
    private String sizeStandard;
    //规格
    private double specification;
    //规格中心
    private double center;
    //规格上限
    private double upperLimit;
    //规格下限
    private double lowerLimit;
    //类别
    private String category;
    //生产单位
    private String productionUnit;
    //机器编号
    private String machineNumber;
    //检验员
    private String inspector;
    //抽样方式
    private String samplingMethod;
    private double ca;
    private double cp;
    private double cpk;
    private double ex;
    private double x;
    private double r;
    private double sigma;
    private double uclx;
    private double clx;
    private double lclx;
    private double uclr;
    private double clr;
    private double lclr;
}
