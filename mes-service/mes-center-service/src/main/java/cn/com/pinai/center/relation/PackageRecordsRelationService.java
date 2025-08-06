package cn.com.pinai.center.relation;

import cn.com.pinai.center.bean.entity.PackageRecordsEntity;
import cn.com.pinai.center.bean.entity.PackageRecordsQueryEntity;
import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.center.repository.PackageRecordsRepository;
import cn.com.pinai.service.relation.RelationService;
import cn.com.pinai.service.relation.annotation.RelationHandler;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

@Component
public class PackageRecordsRelationService implements RelationService {

    @Resource
    private PackageRecordsRepository packageRecordsRepository;

    @RelationHandler(RelationHandlerIdentifier.PACKAGE_RECORDS_INFO)
    public List<PackageRecordsEntity> getPackageRecordsInfo(PackageRecordsQueryEntity packageRecordsQueryEntity) {
        return packageRecordsRepository.list(packageRecordsQueryEntity);
    }

}
