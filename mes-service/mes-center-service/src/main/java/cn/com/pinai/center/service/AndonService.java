package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.AndonAlarmReq;
import cn.com.pinai.center.bean.api.req.AndonQueryReq;
import cn.com.pinai.center.bean.api.req.AndonSignReq;
import cn.com.pinai.center.bean.api.resp.AndonOutput;
import cn.com.pinai.center.bean.api.resp.AndonRes;
import cn.com.pinai.center.bean.entity.AndonQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface AndonService {
    void add(AndonAlarmReq andonAlarmReq);
    void maintainSignIn(AndonSignReq andonSignReq);
    void maintainFinish(AndonSignReq andonSignReq);
    PageResult<AndonRes> query(AndonQueryEntity andonQueryEntity);
    AndonRes queryById(String id);
    List<AndonRes> getCountOfAllToday();
    List<AndonRes> getCountOfRemovedToday();
    List<AndonRes> getCountOfUnRemovedToday();
    List<AndonOutput> queryForExport(AndonQueryReq andonQueryReq);
}
