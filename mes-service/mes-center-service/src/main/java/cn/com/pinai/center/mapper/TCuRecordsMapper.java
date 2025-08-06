package cn.com.pinai.center.mapper;

import java.util.List;

import cn.com.pinai.center.bean.dataobject.TCuRecords;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;


/**
 * 冲Cu记录Mapper接口
 * 
 * @author zhxk
 * @date 2024-07-03
 */
@Mapper
public interface TCuRecordsMapper extends BaseMapper<TCuRecords>
{
    /**
     * 查询冲Cu记录列表
     * 
     * @param tCuRecords 冲Cu记录
     * @return 冲Cu记录集合
     */
    List<TCuRecords> selectTCuRecordsList(TCuRecords tCuRecords);
}
