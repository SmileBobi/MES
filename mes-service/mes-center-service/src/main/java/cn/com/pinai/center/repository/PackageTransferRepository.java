package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.PackageTransferEntity;
import cn.com.pinai.center.bean.entity.PackageTransferQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import java.util.List;
/**
* <p>
*  数据操作层
* </p>
*
* @author pinai
* @since 2022-04-29 11:25:11
*/
public interface PackageTransferRepository {

    boolean add(PackageTransferEntity packageTransferEntity);

    boolean edit(PackageTransferEntity packageTransferEntity);

    PageResult<PackageTransferEntity> pageQuery(PackageTransferQueryEntity packageTransferQueryEntity, PageQueryEntity pageQueryEntity);

    List<PackageTransferEntity> list(PackageTransferQueryEntity packageTransferQueryEntity);

    boolean delete(String transferCode);

    PackageTransferEntity getEntityByTransferCode(String transferCode);

    boolean updateStatus(String identifyingId, Integer status);
}