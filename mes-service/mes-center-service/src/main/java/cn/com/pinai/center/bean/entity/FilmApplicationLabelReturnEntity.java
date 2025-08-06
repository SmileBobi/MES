package cn.com.pinai.center.bean.entity;

import lombok.Data;

import java.util.List;

@Data
public class FilmApplicationLabelReturnEntity {

    /**
     * 标签内容
     */
    private List<FilmApplicationLabelEntity> list;

    /**
     * 已报工数量
     */
    private Integer reportCount;

    /**
     * Cu剩余数量
     */
    private Integer cuSurplusQuantity;

    /**
     * 正膜剩余数量
     */
    private Integer positiveSurplusQuantity;

    /**
     * 反膜剩余数量
     */
    private Integer negativeSurplusQuantity;

}
