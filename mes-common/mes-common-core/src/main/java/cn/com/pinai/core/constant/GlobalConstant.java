package cn.com.pinai.core.constant;

public interface GlobalConstant {

    String RELATION_CACHE_KEY_CONJUNCTION = "-";

    interface MYBATIS_CONSTANT {
        String MAPPING = "typeHandler=com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler";
    }

    interface BeanNameConstant {
        String FM_TASK_EXECUTOR = "fmTaskExecutor";
    }

    interface AuthenticationConstant {
        String TOKEN_HEADER = "token";

        String USERID_HEADER = "userId";

        String USER_NAME_HEADER = "username";

        /**
         * 无需 token 请求白名单，暂时放在这里
         */
        String[] WHITE_LIST_URL = {
                "/**/auth/login",
                "/**/auth/emailLogin",
                "/**/auth/logout",
                "/**/auth/sendCode",
                "/**//equipment/getMayBindEquipment",
                "/**/doc.html",
                "/swagger-ui.html",
                "/swagger-resources/**",
                "/swagger/**",
                "/**/v2/api-docs",
                "/**/*.js",
                "/**/*.css",
                "/**/*.png",
                "/**/*.ico",
                "/**/user/userManage/add",
                "/druid/**",
                "/**/center/report/shardingTempData",
                "/**/alarm/**",
                "/**/maintenancePersonnel/**",
                "/**/andon/**",
                "/**/alarmComparison/**",
                "/**/shippingLabel/**",
                "/**/center/material/queryAllByCode",
                "/**/productionLine/allProductionLine",
                "/**/materialBill/getByMaterialCode",
                "/**/open/**",
                "/**//shutdownCleanMaterialEquipment/getOneByEquipmentId",
                "/**/alarmComparison/**",
                "/**/erp/**",
                "/**/dataModifyOpen/**"
        };
    }

}
