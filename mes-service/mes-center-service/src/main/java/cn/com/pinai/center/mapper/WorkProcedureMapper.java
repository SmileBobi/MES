package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.dataobject.WorkProcedureDo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;


public interface WorkProcedureMapper extends BaseMapper<WorkProcedureDo> {
    List<WorkProcedureDo> queryByMaterialCode(String materialCode);
}
