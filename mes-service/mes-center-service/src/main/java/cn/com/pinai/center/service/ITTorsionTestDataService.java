package cn.com.pinai.center.service;

import java.util.List;

import cn.com.pinai.center.bean.api.req.QualitySizeReq;
import cn.com.pinai.center.bean.dataobject.TTorsionTestData;
import com.baomidou.mybatisplus.extension.service.IService;



/**
 * 扭力测试数据Service接口
 * 
 * @author pinai
 * @date 2024-05-28
 */
public interface ITTorsionTestDataService extends IService<TTorsionTestData>
{
    /**
     * 查询扭力测试数据列表
     * 
     * @param tTorsionTestData 扭力测试数据
     * @return 扭力测试数据集合
     */
    List<TTorsionTestData> selectTTorsionTestDataList(TTorsionTestData tTorsionTestData);

    /**
     * 导出扭力数据
     * @param qualitySize
     * @return
     */
    String exportTorsionInfo(QualitySizeReq qualitySize);
}
