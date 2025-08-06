package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.CodeRepaintEntity;
import cn.com.pinai.center.bean.entity.CodeRepaintQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import java.util.List;
/**
* <p>
* 序列号重绘表 数据操作层
* </p>
*
* @author pinai
* @since 2022-09-14 14:42:55
*/
public interface CodeRepaintRepository {

    boolean add(CodeRepaintEntity codeRepaintEntity);

    boolean edit(CodeRepaintEntity codeRepaintEntity);

    PageResult<CodeRepaintEntity> pageQuery(CodeRepaintQueryEntity codeRepaintQueryEntity, PageQueryEntity pageQueryEntity);

    List<CodeRepaintEntity> list(CodeRepaintQueryEntity codeRepaintQueryEntity);

    List<CodeRepaintEntity> listAll(CodeRepaintQueryEntity codeRepaintQueryEntity);

    boolean deleteById(Long id);

    /**
     * 根据序列号 分别按旧序列号和新序列号查询
     * @param oldProductionCode
     * @return
     */
    List<CodeRepaintEntity> getListByOldProductionCode(String oldProductionCode);

    /**
     * 根据新序列号查询
     * @param newProductionCode
     * @return
     */
    List<CodeRepaintEntity> getListByNewProductionCode(String newProductionCode);

    boolean updateRepaintSignById(Long id);
}