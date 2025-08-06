package cn.com.pinai.service.relation;

import cn.com.pinai.cache.CacheManager;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.relation.annotation.RelationCondition;
import cn.com.pinai.service.relation.annotation.RelationEntity;
import cn.com.pinai.service.relation.annotation.RelationField;
import cn.com.pinai.service.relation.annotation.SpecificCondition;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ReflectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.toolkit.LambdaUtils;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.reflection.property.PropertyNamer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.lang.reflect.Field;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Component
public class InjectRelation {

    @Autowired
    private CacheManager cacheManagerAutowired;
    private static CacheManager cacheManager;

    @PostConstruct
    private void startup() {
        cacheManager = this.cacheManagerAutowired;
    }

    public static <BEAN> void inject(BEAN bean) {
        inject(ListUtil.toList(bean));
    }

    public static <BEAN> void injectOn(BEAN bean, SFunction<BEAN, ?>... beanFields) {
        injectOn(ListUtil.toList(bean), beanFields);
    }

    public static <BEAN> void inject(PageResult<BEAN> pageResult) {
        inject(pageResult.getData());
    }

    public static <BEAN> void injectOn(PageResult<BEAN> pageResult, SFunction<BEAN, ?>... beanFields) {
        injectOn(pageResult.getData(), beanFields);
    }

    public static <BEAN> void inject(List<BEAN> list) {
        injectOn(list, Collections.emptyList());
    }

    public static <BEAN> void injectOn(List<BEAN> list, SFunction<BEAN, ?>... beanFields) {
        injectOn(list, CollectionUtil.toList(beanFields));
    }

    private static <BEAN> void injectOn(List<BEAN> list, List<SFunction<BEAN, ?>> beanFields) {
        if (CollectionUtil.isEmpty(list)) {
            return;
        }
        Set<String> includeFields = new HashSet<>();
        CollectionUtil.forEach(beanFields, (CollUtil.Consumer<SFunction<BEAN, ?>>) (sFunction, index) -> {
            includeFields.add(PropertyNamer.methodToProperty(LambdaUtils.extract(sFunction).getImplMethodName()));
        });
        Class<?> aClass = list.get(0).getClass();
        Field[] fields = ReflectUtil.getFields(aClass);
        Map<String, List> resultTempMap = new HashMap<>();
        for (Field field : fields) {
            if (CollectionUtil.isNotEmpty(includeFields) && !includeFields.contains(field.getName())) {
                continue;
            }
            RelationContext relationContext = buildRelationContext(list, field);
            if (relationContext == null) {
                continue;
            }
            // 获取关联
            String relationFor = relationContext.getRelationFor();
            // 获取查询入参参数名
            String batchRelationField = relationContext.getBatchRelationField();
            // 获取查询入参
            List<Object> paramValueList = new ArrayList<>();
            // 特殊条件
            List<Condition> specificConditionList = relationContext.getSpecificConditions();

            // 查询结果集合
            List<?> result = new ArrayList<>();
            Set<String> set = new HashSet<>();

            for (BeanDescription beanDescription : relationContext.getBeanList()) {
                String cacheKey = relationContext.getCacheKey(beanDescription);
                if (!set.add(cacheKey)) {
                    continue;
                }
                // 先查询临时缓存
                if (resultTempMap.containsKey(cacheKey)) {
                    result.addAll(resultTempMap.get(cacheKey));
                    continue;
                }
                // 查询Redis缓存
                boolean useCache = relationContext.isUseCache();
                if (useCache) {
                    List cacheList = (List) cacheManager.get(cacheKey);
                    if (CollectionUtil.isNotEmpty(cacheList)) {
                        result.addAll(cacheList);
                        continue;
                    }
                }
                paramValueList.add(beanDescription.getRelationValue());
            }

            // 参数集合
            Map<String, Object> argMap = new HashMap<>();
            argMap.put(batchRelationField, paramValueList);
            for (Condition condition : specificConditionList) {
                argMap.put(condition.getKey(), condition.getValue());
            }

            if (CollectionUtil.isNotEmpty(paramValueList)) {
                RelationDescription relationDescription = RelationManager.getRelationDescription(relationFor);
                try {
                    Object parameter = JSONUtil.toBean(JSONUtil.toJsonStr(argMap), relationDescription.getParameterClass());
                    Collection queryResult = relationDescription.getFunction().apply(parameter);
                    if (CollectionUtil.isNotEmpty(queryResult)) {
                        result.addAll(queryResult);
                    }
                } catch (Exception e) {
                    log.error(String.format("查询关联数据异常，入参 %s", argMap), e);
                    continue;
                }
            }

            if (CollectionUtil.isEmpty(result)) {
                continue;
            }

            // 聚合查询结果
            String resultRelationField = relationContext.getResultRelationField();
            for (BeanDescription beanDescription : relationContext.getBeanList()) {
                Object relationValue = beanDescription.getRelationValue();
                List<?> valueList = result.stream()
                        .filter(resultItem -> relationValue.equals(ReflectUtil.getFieldValue(resultItem, resultRelationField)))
                        .collect(Collectors.toList());
                if (CollectionUtil.isEmpty(valueList)) {
                    continue;
                }
                String cacheKey = relationContext.getCacheKey(beanDescription);
                resultTempMap.put(cacheKey, valueList);
                if (Collection.class.isAssignableFrom(field.getType())) {
                    ReflectUtil.setFieldValue(beanDescription.getObj(), field, valueList);
                } else {
                    if (valueList.size() > 1) {
                        log.error("获取关联数据异常，应获取一条数据，但实际获取两条，数据列表 : {}", valueList);
                        //throw new RelationTooManyResultException();
                    }
                    Object value = valueList.get(0);
                    if (StrUtil.isNotBlank(relationContext.getResultField())) {
                        value = ReflectUtil.getFieldValue(valueList.get(0), relationContext.getResultField());
                    }
                    ReflectUtil.setFieldValue(beanDescription.getObj(), field, value);
                }
            }
            if (relationContext.isUseCache()) {
                for (Map.Entry<String, List> entry : resultTempMap.entrySet()) {
                    cacheManager.set(entry.getKey(), entry.getValue());
                    cacheManager.expire(entry.getKey(), relationContext.getCacheTimeout());
                }
            }
        }
    }

    private static <BEAN> RelationContext buildRelationContext(List<BEAN> list, Field field) {
        RelationEntity relationEntityAnnotation = field.getAnnotation(RelationEntity.class);
        RelationField relationFieldAnnotation = field.getAnnotation(RelationField.class);
        if (relationEntityAnnotation == null && relationFieldAnnotation == null) {
            return null;
        }
        // 关联标识符
        String relationFor = relationEntityAnnotation != null ? relationEntityAnnotation.relationFor() : relationFieldAnnotation.relationFor();
        // 缓存
        boolean useCache = relationEntityAnnotation != null ? relationEntityAnnotation.useCache() : relationFieldAnnotation.useCache();
        int cacheTimeout = relationEntityAnnotation != null ? relationEntityAnnotation.cacheTimeout() : relationFieldAnnotation.cacheTimeout();
        // 关联条件
        RelationCondition relationCondition = relationEntityAnnotation != null ? relationEntityAnnotation.relationCondition() : relationFieldAnnotation.relationCondition();
        if (relationCondition == null) {
            log.warn("关联条件为空，不执行关联查询操作，relationEntityAnnotation : {}, relationFieldAnnotation : {}", relationEntityAnnotation, relationFieldAnnotation);
            return null;
        }
        // 特殊固定条件
        SpecificCondition[] specificConditions = relationEntityAnnotation != null ? relationEntityAnnotation.specificConditions() : relationFieldAnnotation.specificConditions();
        List<Condition> specificConditionList = new ArrayList<>();
        if (ArrayUtil.isEmpty(specificConditions)) {
            for (SpecificCondition specificCondition : specificConditions) {
                specificConditionList.add(new Condition(specificCondition.field(), specificCondition.fieldValue()));
            }
        }

        List<BeanDescription> beanList = list.stream().map(bean -> {
            BeanDescription beanDescription = new BeanDescription(bean);
            // 获取绑定查询的字段值
            Object fieldValue = ReflectUtil.getFieldValue(bean, relationCondition.selfField());
            if (fieldValue == null || StrUtil.isBlankIfStr(fieldValue)) {
                return beanDescription;
            }
            beanDescription.setRelationValue(fieldValue);
            return beanDescription;
        }).filter(bean -> bean.getRelationValue() != null).collect(Collectors.toList());

        if (CollectionUtil.isEmpty(beanList)) {
            return null;
        }

        return RelationContext.builder()
                .relationFor(relationFor)
                .batchRelationField(relationCondition.batchRelationField())
                .resultRelationField(relationCondition.resultRelationField())
                .resultField(relationFieldAnnotation != null ? relationFieldAnnotation.field() : StrUtil.EMPTY)
                .specificConditions(specificConditionList)
                .beanList(beanList)
                .useCache(useCache)
                .cacheTimeout(cacheTimeout)
                .build();
    }


}
