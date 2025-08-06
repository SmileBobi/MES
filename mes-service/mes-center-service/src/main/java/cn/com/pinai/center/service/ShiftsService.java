package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.ShiftsMarkingEditReq;
import cn.com.pinai.center.bean.api.req.ShiftsProductEditReq;
import cn.com.pinai.center.bean.entity.ShiftsEntity;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface ShiftsService {

    /**
     * 获取指定月的排班信息
     *
     * @param year
     * @param month
     * @return
     */
    List<Map<String, Object>> initShifts(int year, int month);

    boolean editMarking(ShiftsMarkingEditReq req);

    boolean editProduct(ShiftsProductEditReq req);

    ShiftsEntity findByDate(LocalDate date, String shiftCategory);

    List<String> getMaterialCodes(ShiftsEntity entity);

}
