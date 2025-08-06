package cn.com.pinai.center.service;

import java.util.List;

import cn.com.pinai.center.bean.api.req.QualitySizeReq;
import cn.com.pinai.center.bean.dataobject.TSizeTestData;
import com.baomidou.mybatisplus.extension.service.IService;



/**
 * 尺寸测试数据Service接口
 * 
 * @author pinai
 * @date 2024-05-16
 */
public interface ITSizeTestDataService extends IService<TSizeTestData>
{
    /**
     * 查询尺寸测试数据列表
     * 
     * @param tSizeTestData 尺寸测试数据
     * @return 尺寸测试数据集合
     */
    List<TSizeTestData> selectTSizeTestDataList(TSizeTestData tSizeTestData);

    String exportSizeInfo(QualitySizeReq qualitySize);
}
