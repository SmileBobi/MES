package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.PictureDataQueryReq;
import cn.com.pinai.center.bean.dataobject.TPictureData;
import cn.com.pinai.center.mapper.TPictureDataMapper;
import cn.com.pinai.center.service.ITPictureDataService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author pinai
 * @date 2025-07-14
 */
@Service
public class TPictureDataServiceImpl extends ServiceImpl<TPictureDataMapper, TPictureData> implements ITPictureDataService
{
    @Resource
    private TPictureDataMapper tPictureDataMapper;

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param tPictureData 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<TPictureData> selectTPictureDataList(TPictureData tPictureData)
    {
        return tPictureDataMapper.selectTPictureDataList(tPictureData);
    }

    @Override
    public PageResult<TPictureData> queryByDate(PictureDataQueryReq pictureDataQueryReq, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<TPictureData> queryWrapper = new LambdaQueryWrapper<>();
        if(pictureDataQueryReq.getBeginTime()!=null){
            queryWrapper.gt(TPictureData::getCreateTime,pictureDataQueryReq.getBeginTime());
        }
        if(pictureDataQueryReq.getEndTime()!=null){
            queryWrapper.lt(TPictureData::getCreateTime,pictureDataQueryReq.getEndTime());
        }
        queryWrapper.orderByDesc(TPictureData::getCreateTime);
        Page<TPictureData> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<TPictureData> pageResult = super.page(page, queryWrapper);
        PageResult<TPictureData> result = new PageResult<>();
        result.setPageIndex(pageResult.getCurrent());
        result.setPageSize(pageResult.getSize());
        result.setTotal(pageResult.getTotal());
        result.setData(pageResult.getRecords());
        return result;
    }
}
