package cn.com.pinai.center.service;

import java.util.List;

import cn.com.pinai.center.bean.api.req.QualitySizeReq;
import cn.com.pinai.center.bean.dataobject.TPullTestData;
import com.baomidou.mybatisplus.extension.service.IService;


/**
 * 拉力测试数据Service接口
 * 
 * @author pinai
 * @date 2024-05-23
 */
public interface ITPullTestDataService extends IService<TPullTestData>
{
    /**
     * 查询拉力测试数据列表
     * 
     * @param tPullTestData 拉力测试数据
     * @return 拉力测试数据集合
     */
    List<TPullTestData> selectTPullTestDataList(TPullTestData tPullTestData);

    String exportPullInfo(QualitySizeReq qualitySize);
}
