package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.dataobject.TPictureData;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
 * 【请填写功能名称】Mapper接口
 * 
 * @author pinai
 * @date 2025-07-14
 */
@Mapper
public interface TPictureDataMapper extends BaseMapper<TPictureData>
{
    /**
     * 查询【请填写功能名称】列表
     * 
     * @param tPictureData 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    List<TPictureData> selectTPictureDataList(TPictureData tPictureData);
}
