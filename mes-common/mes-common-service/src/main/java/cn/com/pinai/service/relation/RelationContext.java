package cn.com.pinai.service.relation;

import cn.com.pinai.core.constant.GlobalConstant;
import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;
import java.util.stream.Collectors;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RelationContext implements Serializable {

    private String relationFor;

    private String batchRelationField;

    private String resultRelationField;

    private String resultField;

    private List<Condition> specificConditions;

    private List<BeanDescription> beanList;

    private boolean useCache;

    private int cacheTimeout;

    public String getCacheKey(BeanDescription beanDescription) {
        return this.relationFor + GlobalConstant.RELATION_CACHE_KEY_CONJUNCTION
                + this.batchRelationField + GlobalConstant.RELATION_CACHE_KEY_CONJUNCTION
                + beanDescription.getRelationValue() + GlobalConstant.RELATION_CACHE_KEY_CONJUNCTION
                + StrUtil.join(GlobalConstant.RELATION_CACHE_KEY_CONJUNCTION,
                this.specificConditions.stream().map(specificCondition -> specificCondition.getKey() + specificCondition.getValue()).collect(Collectors.toList()));
    }

}
