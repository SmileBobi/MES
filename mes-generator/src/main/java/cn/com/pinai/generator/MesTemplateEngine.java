package cn.com.pinai.generator;

import cn.hutool.core.map.MapUtil;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.TemplateConfig;
import com.baomidou.mybatisplus.generator.config.builder.ConfigBuilder;
import com.baomidou.mybatisplus.generator.config.po.TableInfo;
import com.baomidou.mybatisplus.generator.engine.AbstractTemplateEngine;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;
import lombok.extern.slf4j.Slf4j;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Slf4j
public class MesTemplateEngine extends FreemarkerTemplateEngine {

    private final Template ENTITY = Template.builder().classNameKey("entityClassName").classNameSuffix("Entity").packageNameKey("entityClassPackage").packageNameSuffix("bean.entity").pathKey("entityPath").pathSuffix("bean" + File.separator + "entity").templateName("/templates/entity.java").build();

    private final Template QUERY_ENTITY = Template.builder().classNameKey("queryEntityName").classNameSuffix("QueryEntity").packageNameKey("queryEntityPackage").packageNameSuffix("bean.entity").pathKey("queryEntityPath").pathSuffix("bean" + File.separator + "entity").templateName("/templates/queryEntity.java").build();

    private final Template OUTPUT = Template.builder().classNameKey("outputName").classNameSuffix("Output").packageNameKey("outputPackage").packageNameSuffix("bean.api.resp").pathKey("outputPath").pathSuffix("bean" + File.separator + "api" + File.separator + "resp").templateName("/templates/output.java").build();

    private final Template REPOSITORY = Template.builder().classNameKey("repositoryClassName").classNameSuffix("Repository").packageNameKey("repositoryPackage").packageNameSuffix("repository").pathKey("repositoryPath").pathSuffix("repository").templateName("/templates/repository.java").build();

    private final Template REPOSITORY_IMPL = Template.builder().classNameKey("repositoryImplClassName").classNameSuffix("RepositoryImpl").packageNameKey("repositoryImplPackage").packageNameSuffix("repository.impl").pathKey("repositoryImplPath").pathSuffix("repository" + File.separator + "impl").templateName("/templates/repositoryImpl.java").build();

    private final Template CONVERTER = Template.builder().classNameKey("converterClassName").classNameSuffix("Converter").packageNameKey("converterPackage").packageNameSuffix("converter").pathKey("converterPath").pathSuffix("converter").templateName("/templates/converter.java").build();

    private final Template ADD_REQ = Template.builder().classNameKey("addReqClassName").classNameSuffix("AddReq").packageNameKey("addReqPackage").packageNameSuffix("bean.api.req").pathKey("addReqPathKey").pathSuffix("bean" + File.separator + "api" + File.separator + "req").templateName("/templates/addReq.java").build();

    private final Template EDIT_REQ = Template.builder().classNameKey("editReqClassName").classNameSuffix("EditReq").packageNameKey("editReqPackage").packageNameSuffix("bean.api.req").pathKey("editReqPathKey").pathSuffix("bean" + File.separator + "api" + File.separator + "req").templateName("/templates/editReq.java").build();

    private final Template PAGE_QUERY_REQ = Template.builder()
            .classNameKey("pageQueryReqClassName")
            .classNameSuffix("PageQueryReq")
            .packageNameKey("pageQueryPackage")
            .packageNameSuffix("bean.api.req")
            .pathKey("pageQueryPathKey")
            .pathSuffix("bean" + File.separator + "api" + File.separator + "req")
            .templateName("/templates/pageQueryReq.java").build();

    @Override
    public Map<String, Object> getObjectMap(ConfigBuilder config, TableInfo tableInfo) {
        Map<String, Object> objectMap = super.getObjectMap(config, tableInfo);
        this.addTemplateConfig(config, objectMap, ENTITY);
        this.addTemplateConfig(config, objectMap, QUERY_ENTITY);
        this.addTemplateConfig(config, objectMap, OUTPUT);
        this.addTemplateConfig(config, objectMap, REPOSITORY);
        this.addTemplateConfig(config, objectMap, ADD_REQ);
        this.addTemplateConfig(config, objectMap, EDIT_REQ);
        this.addTemplateConfig(config, objectMap, PAGE_QUERY_REQ);
        this.addTemplateConfig(config, objectMap, REPOSITORY_IMPL);
        this.addTemplateConfig(config, objectMap, CONVERTER);

        return objectMap;
    }

    private Map<String, Object> addTemplateConfig(ConfigBuilder config, Map<String, Object> objectMap, Template templateConfig) {
        String entityClassName = MapUtil.get(objectMap, "table", TableInfo.class).getControllerName().replace("Controller", templateConfig.getClassNameSuffix());
        String entityPackageName = MapUtil.get(objectMap, "package", Map.class).get("Controller").toString().replace("controller", templateConfig.getPackageNameSuffix());
        String entityPath = config.getPathInfo().get(OutputFile.controller).replace("controller", templateConfig.getPathSuffix());
        objectMap.put(templateConfig.getClassNameKey(), entityClassName);
        objectMap.put(templateConfig.getPackageNameKey(), entityPackageName);
        objectMap.put(templateConfig.getPathKey(), entityPath);
        return objectMap;
    }

    @Override
    public AbstractTemplateEngine batchOutput() {
        try {
            ConfigBuilder config = this.getConfigBuilder();
            List<TableInfo> tableInfoList = config.getTableInfoList();
            tableInfoList.forEach(tableInfo -> {
                Map<String, Object> objectMap = this.getObjectMap(config, tableInfo);
                Optional.ofNullable(config.getInjectionConfig()).ifPresent(t -> {
                    t.beforeOutputFile(tableInfo, objectMap);
                    // 输出自定义文件
                    outputCustomFile(t.getCustomFile(), tableInfo, objectMap);
                });
                // Mp.java
                outputEntity(tableInfo, objectMap);
                // mapper and xml
                outputMapper(tableInfo, objectMap);
                // entity.java
                outputTemplate(tableInfo, objectMap, ENTITY);
                // queryEntity.java
                outputTemplate(tableInfo, objectMap, QUERY_ENTITY);
                // output.java
                outputTemplate(tableInfo, objectMap, OUTPUT);
                // addReq
                outputTemplate(tableInfo, objectMap, ADD_REQ);
                // addReq
                outputTemplate(tableInfo, objectMap, EDIT_REQ);
                // pageQueryReq
                outputTemplate(tableInfo, objectMap, PAGE_QUERY_REQ);
                // converter
                outputTemplate(tableInfo, objectMap, CONVERTER);
                // repository
                outputTemplate(tableInfo, objectMap, REPOSITORY);
                // repositoryImpl
                outputTemplate(tableInfo, objectMap, REPOSITORY_IMPL);
                // service
                outputService(tableInfo, objectMap);
                // MpController.java
                outputController(tableInfo, objectMap);
            });
        } catch (Exception e) {
            throw new RuntimeException("无法创建文件，请检查配置信息！", e);
        }
        return this;
    }

    private void outputTemplate(TableInfo tableInfo, Map<String, Object> objectMap, Template templateConfig) {
        String repositoryPath = MapUtil.get(objectMap, templateConfig.getPathKey(), String.class);
        getTemplateFilePath(template -> templateConfig.getTemplateName()).ifPresent(entity -> {
            String entityFile = repositoryPath + File.separator + MapUtil.get(objectMap, templateConfig.getClassNameKey(), String.class) + suffixJavaOrKt();
            outputFile(new File(entityFile), objectMap, entity);
        });
    }

    @Override
    protected void outputMapper(TableInfo tableInfo, Map<String, Object> objectMap) {
        String entityName = tableInfo.getEntityName();
        String mapperPath = getPathInfo(OutputFile.mapper);
        if (StringUtils.isNotBlank(tableInfo.getMapperName()) && StringUtils.isNotBlank(mapperPath)) {
            getTemplateFilePath(TemplateConfig::getMapper).ifPresent(mapper -> {
                String mapperFile = String.format((mapperPath + File.separator + tableInfo.getMapperName() + suffixJavaOrKt()), entityName);
                outputFile(new File(mapperFile), objectMap, mapper);
            });
        }
    }
}
