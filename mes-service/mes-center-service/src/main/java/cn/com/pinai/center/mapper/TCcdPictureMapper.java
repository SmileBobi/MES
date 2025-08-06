package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.dataobject.TCcdPicture;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;



/**
 * ccd图片判定Mapper接口
 * 
 * @author pinai
 * @date 2024-08-08
 */
@Mapper
public interface TCcdPictureMapper extends BaseMapper<TCcdPicture>
{
    /**
     * 查询ccd图片判定列表
     * 
     * @param tCcdPicture ccd图片判定
     * @return ccd图片判定集合
     */
    List<TCcdPicture> selectTCcdPictureList(TCcdPicture tCcdPicture);
}
