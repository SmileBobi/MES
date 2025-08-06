package cn.com.pinai.center.mapper;

import java.util.List;

import cn.com.pinai.center.bean.dataobject.TPiRecords;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;



/**
 * 冲PI记录Mapper接口
 * 
 * @author pinai
 * @date 2024-07-10
 */
@Mapper
public interface TPiRecordsMapper extends BaseMapper<TPiRecords>
{
    /**
     * 查询冲PI记录列表
     * 
     * @param tPiRecords 冲PI记录
     * @return 冲PI记录集合
     */
    List<TPiRecords> selectTPiRecordsList(TPiRecords tPiRecords);
}
