package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.api.resp.AlarmRes;
import cn.com.pinai.center.bean.dataobject.AlarmComparisonDo;
import cn.com.pinai.center.bean.dataobject.AlarmDo;
import cn.com.pinai.center.bean.entity.AlarmQueryEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/28 8:53
 */
public interface AlarmComparisonMapper extends BaseMapper<AlarmComparisonDo> {

}
