package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.LabelComparisonPageQueryReq;
import cn.com.pinai.center.bean.api.resp.LabelComparisonOutInfo;
import cn.com.pinai.center.bean.entity.CustomLabelCodeRuleEntity;
import cn.com.pinai.center.bean.entity.LabelComparisonEntity;
import cn.com.pinai.center.bean.entity.LabelComparisonQueryEntity;
import cn.com.pinai.center.converter.LabelComparisonConverter;
import cn.com.pinai.center.repository.CustomLabelCodeRuleRepository;
import cn.com.pinai.center.service.LabelComparisonService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.StringJoiner;

@RestController
@RequestMapping(value = "/center/labelComparison")
@Api(tags = "标签对比功能")
public class LabelComparisonController {

    @Resource
    private LabelComparisonConverter labelComparisonConverter;
    @Resource
    private LabelComparisonService labelComparisonService;
    @Resource
    private CustomLabelCodeRuleRepository customLabelCodeRuleRepository;

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<LabelComparisonOutInfo>> pageQuery(@RequestBody LabelComparisonPageQueryReq labelComparisonPageQueryReq) {
        LabelComparisonQueryEntity labelComparisonQueryEntity = labelComparisonConverter.LabelComparisonQueryToEntity(labelComparisonPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(labelComparisonPageQueryReq.getPageIndex(), labelComparisonPageQueryReq.getPageSize());
        PageResult<LabelComparisonEntity> pageResult = labelComparisonService.pageQuery(labelComparisonQueryEntity, pageQueryEntity);
        PageResult<LabelComparisonOutInfo> LabelComparisonOutInfoPageResult = labelComparisonConverter.pageEntityToPageOut(pageResult);
        return Response.ok(LabelComparisonOutInfoPageResult);
    }

    /**
     * 新增标签比对功能
     */
    @PostMapping(value = "comparison")
    @LogAnnotation
    public Response<String> comparison(@RequestBody LabelComparisonEntity labelComparisonEntity) {
        StringJoiner result = new StringJoiner(",");
        //客户料号
        String materialCode="";
        Double quantity = 0.0;
        //根据客户编码查询规则信息
        CustomLabelCodeRuleEntity entity = customLabelCodeRuleRepository.getOneByCustomLabelCode(labelComparisonEntity.getCustomCode());
        if(entity==null){
            return Response.fail("500","客户标签编码规则不存在请维护");
        }
        //厂内标签
        if(StringUtils.isBlank(labelComparisonEntity.getFactoryLabel())){
            return Response.fail("500","厂内标签不存在，请扫描");
        }
        //判定厂内标签是否符合 厂内料号#客户料号#数量#日期 规则
        if(!cn.com.pinai.center.utils.StringUtils.isValidFactoryLabel(labelComparisonEntity.getFactoryLabel())){
            return Response.fail("500","厂内标签不符合规则：厂内料号#客户料号#数量#日期");
        }
        //获取物料编码  厂内料号#客户料号#数量#日期
        materialCode = labelComparisonEntity.getFactoryLabel().split("#")[1];
        try{
            quantity = Double.parseDouble(labelComparisonEntity.getFactoryLabel().split("#")[2]);
        }catch (Exception e){
            return Response.fail("500","厂内标签不符合规则：数量不是数字");
        }
        /**
         * 根据规则截取客户料号跟数量就行比较
         */
        if(!labelComparisonEntity.getCustomLabel().contains(entity.getIntervalSymbol())){
            //判断客户标签是否包含分隔符
            return Response.fail("500","客户标签编码规则错误，未包含分隔符"+entity.getIntervalSymbol());
        }
        //分隔符
        String[] labels = labelComparisonEntity.getCustomLabel().split(entity.getIntervalSymbol());
        String customLabelMaterialCode = "";
        try{
           customLabelMaterialCode =  labels[Integer.parseInt(entity.getCustomCodePosition())-1];
           //判断客户料号是否需要截取
          if(entity.getCustomCodeIsNeedSubstr().equals("1")){
              String[] index = entity.getCustomCodeSubstrPosition().split(",");
              if(index.length!=2){
                  return Response.fail("500","客户编码规则错误，客户料号截取位置错误");
              }
              if(index[1].equals("0")){
                  //截取到字符串末尾
                  customLabelMaterialCode=StringUtils.substring(customLabelMaterialCode,Integer.parseInt(index[0])-1);
              }else{
                  //根据规则截取获得客户料号
                  customLabelMaterialCode= cn.com.pinai.center.utils.StringUtils.substring(customLabelMaterialCode,Integer.parseInt(index[0]),Integer.parseInt(index[1]));
              }
          }
        }catch (Exception e){
            return Response.fail("500","根据客户编码规则获取客户料号异常");
        }
        if(!customLabelMaterialCode.equals(materialCode)){
            labelComparisonEntity.setResult(0);
            result.add("客户料号："+customLabelMaterialCode+"--NG");
        }else{
            labelComparisonEntity.setResult(1);
            result.add("客户料号："+customLabelMaterialCode+"--OK");
        }
        //数量
        String customLabelQuantity="";
        if(StringUtils.isBlank(entity.getCountPosition())){
            //数量位置为空根据数量条码进行校验
            if(!quantity.toString().equals(labelComparisonEntity.getCustomLabelCount().toString())){
                labelComparisonEntity.setResult(0);
                result.add("数量："+labelComparisonEntity.getCustomLabelCount()+"--NG");
            }else{
                labelComparisonEntity.setResult(1);
                result.add("数量："+labelComparisonEntity.getCustomLabelCount()+"--OK");
            }
        }else {
            if(Integer.parseInt(entity.getCountPosition())<=0){
                return Response.fail("500","数量位置不能小于0");
            }
            try{
                customLabelQuantity= labels[Integer.parseInt(entity.getCountPosition())-1];
                //判断客户标签是否需要截取
                if(entity.getCountIsNeedSubstr().equals("1")){
                    String[] index = entity.getCountSubstrPosition().split(",");
                    if(index.length!=2){
                        return Response.fail("500","客户编码规则错误，客户数量截取位置错误");
                    }
                    if(index[1].equals("0")){
                        //截取到字符串末尾
                        customLabelQuantity= StringUtils.substring(customLabelQuantity,Integer.parseInt(index[0])-1);
                    }else{
                        //根据规则截取获得客户料号
                        customLabelQuantity= cn.com.pinai.center.utils.StringUtils.substring(customLabelQuantity,Integer.parseInt(index[0]),Integer.parseInt(index[1]));
                    }
                }
                if(customLabelQuantity.equals(quantity.toString())){
                    labelComparisonEntity.setResult(0);
                    labelComparisonEntity.setCustomLabelCount(Double.parseDouble(customLabelQuantity));
                    result.add("数量："+customLabelQuantity+"--NG");
                }else{
                    labelComparisonEntity.setResult(1);
                    labelComparisonEntity.setCustomLabelCount(Double.parseDouble(customLabelQuantity));
                    result.add("数量："+customLabelQuantity+"--OK");
                }
            }catch (Exception e){
                return Response.fail("500","根据客户编码规则获取客户数量异常");
            }
        }
        labelComparisonService.add(labelComparisonEntity);
        return Response.ok(result.toString());
    }
}
