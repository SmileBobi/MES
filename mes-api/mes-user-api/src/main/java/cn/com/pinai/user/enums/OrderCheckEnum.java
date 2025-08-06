package cn.com.pinai.user.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum OrderCheckEnum {

    TYPE_2379("2379","MN",11 ),
    TYPE_2630("2630","ZN",11 ),
    TYPE_2381("2381","MN",11 ),
    TYPE_2582("2582","ZN",11 ),
    TYPE_2376("2376","ZN",3 ),
    TYPE_2581("2581","MN",3 ),
    TYPE_2577("2577","H2YB",0 ),
    TYPE_2783("2783","H2YL",0 ),
    TYPE_2576("2576","H1YB",0 ),
    TYPE_2782("2782","H1YL",0 ),
    TYPE_2651("2651","H1YL",0 ),
    TYPE_2784("2784","H1YB",0 ),
    TYPE_2652("2652","H2YL",0 ),
    TYPE_2785("2785","H2YB",0 ),
    TYPE_2821("2821","HBY",0 ),
    TYPE_5510("5510","HBY",0 ),
    TYPE_2763("2763","Y7Y",0 ),
    TYPE_2796("2796","Y7Y",0 ),
    TYPE_5535("5535","MN",11);
    private String type;
    private String flag;
    private Integer index;

    /**
     * 校验订单
     * @param materialProductionCode 序列号
     * @param materialCode 料号
     * @return
     */
    public static OrderCheckEnum getEnumByCode(String materialProductionCode,String materialCode) {
        String codeNumber = materialCode.substring(materialCode.length() - 4);
        for (OrderCheckEnum enumItem : OrderCheckEnum.values()) {
            if (enumItem.getType().equals(codeNumber)) {
                if(materialProductionCode.indexOf(enumItem.getFlag()) == enumItem.getIndex()){
                    return enumItem;
                }
            }
        }
        return null;
    }

    public static void main(String[] args) {
        System.out.println(getEnumByCode("YK131640108MNZ1AA","10C02-05535"));
    }
}
