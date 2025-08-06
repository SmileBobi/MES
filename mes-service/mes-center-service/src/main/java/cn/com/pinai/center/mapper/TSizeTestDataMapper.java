package cn.com.pinai.center.mapper;

import java.util.List;

import cn.com.pinai.center.bean.api.req.QualitySizeReq;
import cn.com.pinai.center.bean.dataobject.TSizeTestData;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;


/**
 * 尺寸测试数据Mapper接口
 * 
 * @author pinai
 * @date 2024-05-16
 */
@Mapper
public interface TSizeTestDataMapper extends BaseMapper<TSizeTestData>
{
    /**
     * 查询尺寸测试数据列表
     * 
     * @param tSizeTestData 尺寸测试数据
     * @return 尺寸测试数据集合
     */
    List<TSizeTestData> selectTSizeTestDataList(TSizeTestData tSizeTestData);

    List<TSizeTestData> exportSizeInfo(QualitySizeReq qualitySize);
}
