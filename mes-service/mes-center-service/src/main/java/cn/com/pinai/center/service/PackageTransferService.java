package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.PackageReportExpandEntity;
import cn.com.pinai.center.bean.entity.PackageTransferEntity;
import cn.com.pinai.center.bean.entity.PackageTransferQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author pinai
 * @since 2022-04-29 11:25:11
 */
public interface PackageTransferService {
    void add(PackageTransferEntity packageTransferEntity);

    void edit(PackageTransferEntity packageTransferEntity);

    void delete(String transferCode);

    PageResult<PackageTransferEntity> pageQuery(PackageTransferQueryEntity packageTransferQueryEntity, PageQueryEntity pageQueryEntity);

    PackageReportExpandEntity productionCodeQueryReportExpand(String productionCode);

}
