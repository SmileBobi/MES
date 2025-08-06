package cn.com.pinai.config;

import org.apache.shardingsphere.api.sharding.standard.PreciseShardingAlgorithm;
import org.apache.shardingsphere.api.sharding.standard.PreciseShardingValue;
import org.springframework.stereotype.Component;

import java.util.Collection;

/**
 * @Author: wuqing
 * @Description: mes分表规则
 * 表前缀 t_material_produce_report_
 * 表后缀 1-27 为一个机种
 * 表后缀 28-60 为一个机种
 * 表后缀 0 为 不符合上述规则的数据
 * 分表键 material_production_code
 * 分表策略 对分表键判断机种后hash取模
 * @Date: create in 2022/6/30 14:18
 */
@Component
public class MesShardingRule implements PreciseShardingAlgorithm<String> {

    private static final int SHARDING_NUM_ONE = 32; // 1907 & 1908 1-32
    private static final int SHARDING_NUM_TWO = 32; // 2576 & 2577 33-64
    private static final String PREFIX = "t_material_produce_report_"; // 前缀
    private static final String DIRTY_DATA_TABLE = "t_material_produce_report_0"; // 脏数据

    @Override
    public String doSharding(Collection<String> collection, PreciseShardingValue<String> preciseShardingValue) {
        String value = preciseShardingValue.getValue();
        return getTableName(value);
    }

    private String getTableName(String value){
        // 这边有改动，同步修改一下 DataCleanUtils.java 文件，其内容与这边一样
        String tableName;
        if(value.contains("MNZ2")||value.contains("ZNZ2")||
           value.contains("PYKZN")||value.contains("PYKMN")||
           value.contains("HBY")||value.contains("ADYMB")||
           value.contains("ADYZB")||value.contains("ACYNB")||
           value.contains("AEYZB")||value.contains("AEYMB")){
            // 1908
            tableName = PREFIX+(Math.abs(value.hashCode()) % SHARDING_NUM_ONE + 1);
        }else if(value.contains("MNZ1")||value.contains("ZNZ1")||value.contains("QYKM")
                ||value.contains("QYKZ")||value.contains("Y7YB")||value.contains("ABYM")||value.contains("ABYZ")){//||value.contains("AAYM")||value.contains("AAYZ")
            // 1907
            tableName = PREFIX+(Math.abs(value.hashCode()) % SHARDING_NUM_ONE + 1);
        }else if(value.contains("H1YB")||value.contains("H1YL")||value.contains("H2YB")||value.contains("H2YL")){
            tableName = PREFIX+(Math.abs(value.hashCode()) % SHARDING_NUM_TWO + SHARDING_NUM_ONE + 1);
        }else{
            tableName = DIRTY_DATA_TABLE;
        }
        return tableName;
    }

    public static void main(String[] args) {
        String tableName;
        String value = "ADYZBA250630A00007";
        if(value.contains("MNZ2")||value.contains("ZNZ2")||
                value.contains("PYKZN")||value.contains("PYKMN")||
                value.contains("HBY")||value.contains("ADYMB")||
                value.contains("ADYZB")||value.contains("ACYNB")||
                value.contains("AEYZB")||value.contains("AEYMB")){
            // 1908
            tableName = PREFIX+(Math.abs(value.hashCode()) % SHARDING_NUM_ONE + 1);
        }else if(value.contains("MNZ1")||value.contains("ZNZ1")||value.contains("QYKM")||value.contains("QYKZ")||value.contains("Y7YB")
                ||value.contains("ABYM")||value.contains("ABYZ")){//||value.contains("AAYM")||value.contains("AAYZ")
            // 1907
            tableName = PREFIX+(Math.abs(value.hashCode()) % SHARDING_NUM_ONE + 1);
        }else if(value.contains("H1YB")||value.contains("H1YL")||value.contains("H2YB")||value.contains("H2YL")){
            tableName = PREFIX+(Math.abs(value.hashCode()) % SHARDING_NUM_TWO + SHARDING_NUM_ONE + 1);
        }else{
            tableName = DIRTY_DATA_TABLE;
        }
        System.out.println(tableName);
    }


}
