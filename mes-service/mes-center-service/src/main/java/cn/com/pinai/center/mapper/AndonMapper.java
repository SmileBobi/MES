package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.api.req.AndonQueryReq;
import cn.com.pinai.center.bean.api.resp.AndonOutput;
import cn.com.pinai.center.bean.api.resp.AndonRes;
import cn.com.pinai.center.bean.dataobject.AndonDo;
import cn.com.pinai.center.bean.entity.AndonQueryEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/28 8:53
 */
public interface AndonMapper extends BaseMapper<AndonDo> {

    IPage<AndonRes> query(Page page, @Param("andonQueryEntity") AndonQueryEntity andonQueryEntity);

    List<AndonOutput> queryAll(@Param("andonQueryEntity") AndonQueryReq andonQueryEntity);

    AndonRes queryById(@Param("id")String id);

    List<AndonRes> queryByTimeAndStatus(@Param("start")String start,@Param("end")String end,@Param("status")String status);
}
