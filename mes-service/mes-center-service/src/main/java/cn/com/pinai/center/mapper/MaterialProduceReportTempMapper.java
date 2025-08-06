package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.dataobject.MaterialProduceReportTemp;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

@Repository
public interface MaterialProduceReportTempMapper extends BaseMapper<MaterialProduceReportTemp> {
    @Select("SELECT COUNT(*) FROM t_material_produce_report_temp")
    int getCount();

    @Delete("TRUNCATE TABLE t_material_produce_report_temp")
    void truncateTempData();

    @Select("SELECT * FROM t_material_produce_report_temp ORDER BY id ASC")
    IPage<MaterialProduceReportTemp> pageSelect(Page<MaterialProduceReportTemp> page);
}
