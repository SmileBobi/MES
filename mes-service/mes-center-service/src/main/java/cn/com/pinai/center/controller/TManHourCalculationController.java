package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.ManHourCalculationReq;
import cn.com.pinai.center.bean.api.resp.ManHourCalculationOutInfo;
import cn.com.pinai.center.bean.api.resp.ManHourCalculationOutput;
import cn.com.pinai.center.bean.dataobject.TManHourCalculation;
import cn.com.pinai.center.bean.entity.TManHour;
import cn.com.pinai.center.bean.entity.TManHourDetail;
import cn.com.pinai.center.service.ITManHourCalculationService;
import cn.com.pinai.center.service.ITManHourDetailService;
import cn.com.pinai.center.service.ITManHourService;
import cn.com.pinai.center.utils.BigDecimalUtils;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.TokenHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * 工时人力计算
 * 
 * @author pinai
 * @date 2024-08-27
 */
@Api(tags= "工时人力计算")
@RestController
@RequestMapping("/manHourCalculation")
public class TManHourCalculationController
{

    @Resource
    private ITManHourCalculationService tManHourCalculationService;
    @Resource
    private ITManHourDetailService tManHourDetailService;
    @Resource
    private ITManHourService tManHourService;

    /**
     * 新增工时人力计算信息
     */
    @PostMapping("/add")
    @ApiOperation(value = "添加工时人力计算", notes = "作者：pinai")
    public Response<ManHourCalculationOutput> addSave(@RequestBody @Valid TManHourCalculation tManHourCalculation)
    {
        ManHourCalculationOutput manHourCalculationOutput = new ManHourCalculationOutput();
        BigDecimal manPowerTotal = new BigDecimal(0);
        List<ManHourCalculationOutInfo>  resultList = new ArrayList<>();
        //根据 版本，物料，总需求 计算
        List<TManHourDetail> list = tManHourDetailService.list(new LambdaQueryWrapper<TManHourDetail>().eq(TManHourDetail::getVersion,tManHourCalculation.getVersion()).eq(TManHourDetail::getMaterialCode,tManHourCalculation.getMaterialCode()));
        for(TManHourDetail tManHourDetail:list){
            ManHourCalculationOutInfo manHourCalculationOutInfo = new ManHourCalculationOutInfo();
            manHourCalculationOutInfo.setWorkProcedureCode(tManHourDetail.getWorkProcedureCode());
            manHourCalculationOutInfo.setWorkProcedureName(tManHourDetail.getWorkProcedureName());
            manHourCalculationOutInfo.setCapacityNum(tManHourDetail.getCapacityNum());
            manHourCalculationOutInfo.setManHourNum(tManHourDetail.getManHourNum());
            //计算标准人力 （总需求 / 标准产能）/10
            BigDecimal manPower =BigDecimalUtils.calculateProductionRate(tManHourCalculation.getDemand(), tManHourDetail.getCapacityNum());
            manHourCalculationOutInfo.setManPower(manPower);
            resultList.add(manHourCalculationOutInfo);
            manPowerTotal = manPowerTotal.add(manPower);
        }

        manHourCalculationOutput.setManHourCalculationList(resultList);
        manHourCalculationOutput.setManPowerTotal(manPowerTotal.setScale(2, BigDecimal.ROUND_HALF_UP));
        TManHour tManHour =tManHourService.getOne(new LambdaQueryWrapper<TManHour>().eq(TManHour::getMaterialCode,tManHourCalculation.getMaterialCode()).eq(TManHour::getVersion,tManHourCalculation.getVersion()));
        //入计算库
        tManHourCalculation.setCreateTime(new Date());
        if(tManHour!=null){
            tManHourCalculation.setWorkProcedureName(tManHour.getBottleneckProcess());
        }
        tManHourCalculation.setHumanResources(manPowerTotal.setScale(2, BigDecimal.ROUND_HALF_UP));
        tManHourCalculation.setCreateUser(TokenHelper.getUsername());
        tManHourCalculationService.save(tManHourCalculation);

        return Response.ok(manHourCalculationOutput);
    }


    /**
     * 查询工时人力计算列表
     */
    @PostMapping("/list")
    @ApiOperation(value = "查询工时人力计算列表",notes = "作者：pinai")
    public Response<PageResult<TManHourCalculation>> list(@RequestBody ManHourCalculationReq manHourCalculationReq)
    {
        PageQueryEntity pageQueryEntity = new PageQueryEntity(manHourCalculationReq.getPageIndex(), manHourCalculationReq.getPageSize());
        PageResult<TManHourCalculation> pageResult = tManHourCalculationService.pageQuery(manHourCalculationReq, pageQueryEntity);
        return Response.ok(pageResult);
    }


}
