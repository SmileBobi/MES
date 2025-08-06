package cn.com.pinai.center.mapper;

import cn.com.pinai.center.bean.dataobject.CodeRepaintDO;
import cn.com.pinai.center.bean.entity.CodeRepaintEntity;
import cn.com.pinai.center.bean.entity.CodeRepaintQueryEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * <p>
 * 序列号重绘表 Mapper 接口
 * </p>
 *
 * @author pinai
 * @since 2022-09-14 14:42:55
 */
public interface CodeRepaintMapper extends BaseMapper<CodeRepaintDO> {
    IPage<CodeRepaintEntity> query(Page page, @Param("codeRepaintQueryEntity") CodeRepaintQueryEntity codeRepaintQueryEntity);


    List<CodeRepaintEntity> queryAll(@Param("codeRepaintQueryEntity") CodeRepaintQueryEntity codeRepaintQueryEntity);
}
