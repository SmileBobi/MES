package cn.com.pinai.center.utils;

public class DataCleanUtils {
    private static final int SHARDING_NUM_ONE = 32; // 1907 & 1908 1-32
    private static final int SHARDING_NUM_TWO = 32; // 2576 & 2577 33-64
    private static final String PREFIX = "t_material_produce_report_"; // 前缀
    private static final String DIRTY_DATA_TABLE = "t_material_produce_report_0"; // 脏数据
    public static  String getTableName(String value){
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
        System.out.println(getTableName("AAYMBA250325A02163"));
    }
}
