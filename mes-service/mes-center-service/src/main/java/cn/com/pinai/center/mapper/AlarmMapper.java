package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.api.req.DownTimeReq;
import cn.com.pinai.center.bean.api.resp.AlarmRes;
import cn.com.pinai.center.bean.dataobject.AlarmDo;
import cn.com.pinai.center.bean.entity.AlarmQueryEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/28 8:53
 */
public interface AlarmMapper extends BaseMapper<AlarmDo> {

    IPage<AlarmRes> query(Page page, @Param("alarmQueryEntity") AlarmQueryEntity alarmQueryEntity);

    AlarmRes queryById(@Param("id")String id);

    Integer downTimeQuery(DownTimeReq downTimeReq);
}
