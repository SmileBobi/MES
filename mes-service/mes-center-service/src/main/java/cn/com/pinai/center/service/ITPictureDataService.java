package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.PictureDataQueryReq;
import cn.com.pinai.center.bean.dataobject.TPictureData;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;



/**
 * 【请填写功能名称】Service接口
 * 
 * @author pinai
 * @date 2025-07-14
 */
public interface ITPictureDataService extends IService<TPictureData>
{
    /**
     * 查询【请填写功能名称】列表
     * 
     * @param tPictureData 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    List<TPictureData> selectTPictureDataList(TPictureData tPictureData);

    PageResult<TPictureData> queryByDate(PictureDataQueryReq pictureDataQueryReq, PageQueryEntity pageQueryEntity);
}
