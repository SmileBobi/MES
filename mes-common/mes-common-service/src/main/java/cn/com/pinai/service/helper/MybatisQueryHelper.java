package cn.com.pinai.service.helper;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.enums.QueryType;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ReflectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.extern.slf4j.Slf4j;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Slf4j
public class MybatisQueryHelper {


    public static <T, V> LambdaQueryWrapper<T> buildQueryWrapper(V queryParam) {
        QueryWrapper<T> queryWrapper = Wrappers.query();
        if (queryParam == null) {
            return queryWrapper.lambda();
        }
        try {
            Field[] fields = ReflectUtil.getFields(queryParam.getClass());
            for (Field field : fields) {
                boolean accessible = field.isAccessible();
                field.setAccessible(true);
                // 查询条件值，如果为空，则不添加条件
                Object fieldValue = ReflectUtil.getFieldValue(queryParam, field);
                if (fieldValue == null) {
                    continue;
                }
                if (StrUtil.isBlankIfStr(fieldValue)) {
                    continue;
                }
                if (fieldValue instanceof Collection && CollectionUtil.isEmpty((Collection) fieldValue)) {
                    continue;
                }

                Query query = field.getAnnotation(Query.class);
                if (query == null) {
                    continue;
                }

                // 属性名
                String queryField = query.field();
                // 如果没有定义字段，则使用属性名，驼峰转下划线的方式
                queryField = StrUtil.isBlank(queryField) ? StringUtils.camelToUnderline(field.getName()) : queryField;
                // 查询类型
                QueryType queryType = query.queryType();
                switch (queryType) {
                    case EQ:
                        queryWrapper.eq(queryField, fieldValue);
                        break;
                    case NE:
                        queryWrapper.ne(queryField, fieldValue);
                        break;
                    case GE:
                        queryWrapper.ge(queryField, fieldValue);
                        break;
                    case GT:
                        queryWrapper.gt(queryField, fieldValue);
                        break;
                    case LE:
                        queryWrapper.le(queryField, fieldValue);
                        break;
                    case LT:
                        queryWrapper.lt(queryField, fieldValue);
                        break;
                    case LIKE:
                        queryWrapper.like(queryField, fieldValue);
                        break;
                    case LIKE_LEFT:
                        queryWrapper.likeLeft(queryField, fieldValue);
                        break;
                    case LIKE_RIGHT:
                        queryWrapper.likeRight(queryField, fieldValue);
                        break;
                    case IN:
                        queryWrapper.in(queryField, (Collection) fieldValue);
                        break;
                    case BETWEEN:
                        List<Object> list = new ArrayList<>((Collection<?>) fieldValue);
                        queryWrapper.between(list.size() == 2, queryField, list.get(0), list.get(1));
                        break;
                    default:
                        break;
                }
                field.setAccessible(accessible);
            }
        } catch (Exception e) {
            log.error("MybatisQueryHelper 构造查询条件异常", e);
        }

        return queryWrapper.lambda();
    }

}
