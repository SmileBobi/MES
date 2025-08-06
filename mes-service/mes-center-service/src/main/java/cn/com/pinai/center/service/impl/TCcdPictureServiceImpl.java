package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.dataobject.TCcdPicture;
import cn.com.pinai.center.mapper.TCcdPictureMapper;
import cn.com.pinai.center.service.ITCcdPictureService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
/**
 * ccd图片判定Service业务层处理
 * 
 * @author pinai
 * @date 2024-08-08
 */
@Service
public class TCcdPictureServiceImpl extends ServiceImpl<TCcdPictureMapper, TCcdPicture> implements ITCcdPictureService
{
    @Resource
    private TCcdPictureMapper tCcdPictureMapper;

    /**
     * 查询ccd图片判定列表
     * 
     * @param tCcdPicture ccd图片判定
     * @return ccd图片判定
     */
    @Override
    public List<TCcdPicture> selectTCcdPictureList(TCcdPicture tCcdPicture)
    {
        return tCcdPictureMapper.selectTCcdPictureList(tCcdPicture);
    }
}
