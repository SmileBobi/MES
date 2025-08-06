package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.dataobject.TCcdPicture;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;



/**
 * ccd图片判定Service接口
 * 
 * @author pinai
 * @date 2024-08-08
 */
public interface ITCcdPictureService extends IService<TCcdPicture>
{
    /**
     * 查询ccd图片判定列表
     * 
     * @param tCcdPicture ccd图片判定
     * @return ccd图片判定集合
     */
    List<TCcdPicture> selectTCcdPictureList(TCcdPicture tCcdPicture);
}
