package cn.com.pinai.generator;

import cn.com.pinai.mybatis.bean.BaseDO;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.generator.AutoGenerator;
import com.baomidou.mybatisplus.generator.config.*;

public class Generator {

    public static void main(String[] args) {
        // 数据源配置
        DataSourceConfig dataSourceConfig = new DataSourceConfig.Builder("jdbc:mysql://192.168.200.13:3306/hrs?useUnicode=true&characterEncoding=utf8&autoReconnect=true&zeroDateTimeBehavior=convertToNull&useSSL=false", "root", "123456").build();

        // 全局配置
        GlobalConfig globalConfig = new GlobalConfig.Builder().enableSwagger()
                // 文件覆盖的话，把下面注释放开
                // .fileOverride()
                // TODO:outputDir
                .outputDir("mes-service\\mes-center-service\\src\\main\\java")
                .commentDate(DateUtil.now())
                .disableOpenDir()
                // TODO:author
                .author("pinai").build();

        // 策略配置
        StrategyConfig strategyConfig = new StrategyConfig.Builder()
                // TODO:配置表
                .addInclude("t_shift")
                // TODO:表前缀，有则加，没有则删
                .addTablePrefix("t_")
                .entityBuilder()
                    .formatFileName("%sDO")
                    .superClass(BaseDO.class)
                    .enableLombok()
                    .addIgnoreColumns("update_time", "create_time", "update_user", "create_user", "deleted")
                    .idType(IdType.AUTO)
                    .disableSerialVersionUID()
                .mapperBuilder().formatMapperFileName("%sMapper")
                .serviceBuilder().formatServiceFileName("%sService")
                .controllerBuilder().formatFileName("%sController").enableRestStyle()
                .build();

        // 模板设置
        TemplateConfig templateConfig = new TemplateConfig.Builder()
                .entity("/templates/do.java")
                .service("/templates/mService.java")
                .serviceImpl("/templates/mServiceImpl.java")
                .controller("/templates/mController.java")
                .build();

        // 包配置：eg. cn.com.pinai.center
        PackageConfig packageConfig = new PackageConfig.Builder().parent("cn.com.pinai")
                // TODO:module
                .moduleName("center")
                .entity("bean.dataobject").build();


        AutoGenerator autoGenerator = new AutoGenerator(dataSourceConfig);
        autoGenerator.strategy(strategyConfig).global(globalConfig).packageInfo(packageConfig).template(templateConfig);
        autoGenerator.execute(new MesTemplateEngine());



    }

}

