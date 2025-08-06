package cn.com.pinai.service.relation;

import lombok.Data;

import java.util.Collection;
import java.util.List;
import java.util.function.Function;

@Data
public class RelationDescription {

    private Function<Object, List<?>> function;

    private Class<?> parameterClass;

}
