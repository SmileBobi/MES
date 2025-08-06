package cn.com.pinai.center.mapper;

import java.util.List;

import cn.com.pinai.center.bean.api.req.QualitySizeReq;
import cn.com.pinai.center.bean.dataobject.TTorsionTestData;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;



/**
 * 扭力测试数据Mapper接口
 * 
 * @author pinai
 * @date 2024-05-28
 */
@Mapper
public interface TTorsionTestDataMapper extends BaseMapper<TTorsionTestData>
{
    /**
     * 查询扭力测试数据列表
     * 
     * @param tTorsionTestData 扭力测试数据
     * @return 扭力测试数据集合
     */
    List<TTorsionTestData> selectTTorsionTestDataList(TTorsionTestData tTorsionTestData);

    /**
     * 扭力数据查询
     * @param qualitySize
     * @return
     */
    List<TTorsionTestData> exportTorsionInfo(QualitySizeReq qualitySize);
}
