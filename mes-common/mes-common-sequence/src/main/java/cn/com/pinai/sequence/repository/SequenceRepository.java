package cn.com.pinai.sequence.repository;

import java.util.List;

public interface SequenceRepository {

    Long selectCurrentValue(String name);

    boolean insert(String name);

    boolean updateCurrentValue(String name, Long oldValue, Long newValue);

    boolean resetVal(String name);

    boolean batchResetVal(List<String> valList);

}
