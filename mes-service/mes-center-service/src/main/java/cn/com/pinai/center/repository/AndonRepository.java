package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.api.req.AndonQueryReq;
import cn.com.pinai.center.bean.api.resp.AndonOutput;
import cn.com.pinai.center.bean.api.resp.AndonRes;
import cn.com.pinai.center.bean.entity.AndonEntity;
import cn.com.pinai.center.bean.entity.AndonQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface AndonRepository {
    void add(AndonEntity andonEntity);
    void edit(AndonEntity andonEntity);
    AndonEntity queryByDeviceIdAndStatus(String deviceId,String status);
    PageResult<AndonRes> query(AndonQueryEntity andonQueryEntity);
    AndonRes queryById(String id);
    List<AndonRes> getCountOfAllToday();
    List<AndonRes> getCountByStatusToday(String status);
    List<AndonOutput> queryForExport(AndonQueryReq andonQueryReq);
}
