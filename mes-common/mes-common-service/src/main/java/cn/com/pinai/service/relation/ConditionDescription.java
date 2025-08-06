package cn.com.pinai.service.relation;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ConditionDescription implements Serializable {

    private String relationFor;

    private String batchRelationField;

    private Object relationValue;

    private List<Condition> specificConditions;


}
