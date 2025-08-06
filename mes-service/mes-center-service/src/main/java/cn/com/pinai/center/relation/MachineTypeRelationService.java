package cn.com.pinai.center.relation;

import cn.com.pinai.center.bean.entity.MachineTypeEntity;
import cn.com.pinai.center.bean.entity.MachineTypeQueryEntity;
import cn.com.pinai.center.constant.RelationHandlerIdentifier;
import cn.com.pinai.center.repository.MachineTypeRepository;
import cn.com.pinai.service.relation.RelationService;
import cn.com.pinai.service.relation.annotation.RelationHandler;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

@Component
public class MachineTypeRelationService implements RelationService {

    @Resource
    private MachineTypeRepository machineTypeRepository;

    @RelationHandler(RelationHandlerIdentifier.MACHINE_TYPE_INFO)
    public List<MachineTypeEntity> getMachineTypeInfo(MachineTypeQueryEntity machineTypeQueryEntity) {
        return machineTypeRepository.list(machineTypeQueryEntity);
    }

}
