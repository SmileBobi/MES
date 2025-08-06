package cn.com.pinai.center.mapper;

import java.util.List;

import cn.com.pinai.center.bean.api.req.QualitySizeReq;
import cn.com.pinai.center.bean.dataobject.TPullTestData;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;


/**
 * 拉力测试数据Mapper接口
 * 
 * @author pinai
 * @date 2024-05-23
 */
@Mapper
public interface TPullTestDataMapper extends BaseMapper<TPullTestData>
{
    /**
     * 查询拉力测试数据列表
     * 
     * @param tPullTestData 拉力测试数据
     * @return 拉力测试数据集合
     */
    List<TPullTestData> selectTPullTestDataList(TPullTestData tPullTestData);

    List<TPullTestData> exportPullInfo(QualitySizeReq qualitySize);
}
