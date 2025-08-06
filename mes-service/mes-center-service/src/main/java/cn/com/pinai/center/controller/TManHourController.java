package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.ManHourDetailAddReq;
import cn.com.pinai.center.bean.api.req.ManHourDetailAuditReq;
import cn.com.pinai.center.bean.api.resp.ManHourDetailOutInfo;
import cn.com.pinai.center.bean.api.resp.PrWorkProcedureOutput;
import cn.com.pinai.center.bean.dataobject.WorkProcedureWarningEmailDo;
import cn.com.pinai.center.bean.entity.ManHourDetailDTO;
import cn.com.pinai.center.bean.entity.TManHour;
import cn.com.pinai.center.bean.entity.TManHourDetail;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.repository.WorkProcedureWarningEmailRepository;
import cn.com.pinai.center.service.ITManHourDetailService;
import cn.com.pinai.center.service.ITManHourService;
import cn.com.pinai.center.service.PrWorkProcedureService;
import cn.com.pinai.center.utils.StringUtils;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.exception.BusinessException;
import cn.com.pinai.core.helper.TokenHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import javax.validation.Valid;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * 工时计算
 * 
 * @author pinai
 * @date 2024-08-21
 */
@Api(tags= "工时版本管理")
@RestController
@RequestMapping("/center/manHour")
public class TManHourController
{

    @Resource
    private ITManHourService tManHourService;
    @Resource
    private ITManHourDetailService itManHourDetailService;
    @Resource
    private PrWorkProcedureService prWorkProcedureService;
    @Resource
    private WorkProcedureWarningEmailRepository workProcedureWarningEmailRepository;
    @Resource
    private JavaMailSender mailSender;


    @Value("${spring.mail.username}")
    private String from;
    /**
     * 新增工时计算信息
     */
    @PostMapping("/add")
    @ApiOperation(value = "添加工时版本", notes = "作者：pinai")
    public Response<Boolean> addSave(@RequestBody @Valid ManHourDetailAddReq manHourDetailAdd)
    {
        //获取最大版本号的数据
        TManHour tManHour = tManHourService.getMaxVersion(manHourDetailAdd);
        String version = tManHour != null ? StringUtils.getNextVersion(tManHour.getVersion()): StringUtils.getNextVersion(manHourDetailAdd.getVersion());
        //新增主版本信息
        TManHour newManHour = new TManHour();
        newManHour.setMaterialCode(manHourDetailAdd.getMaterialCode());
        newManHour.setStatus(1L);
        newManHour.setVersion(version);
        newManHour.setCreateTime(new Date());
        newManHour.setCreateUser(TokenHelper.getUsername());
        newManHour.setBottleneckProcess(manHourDetailAdd.getBottleneckProcess());
        if(tManHourService.save(newManHour)){
            List<TManHourDetail> resultList = new ArrayList<>();
            for(ManHourDetailDTO detail: manHourDetailAdd.getManHourDetail()){
                TManHourDetail detailDTO = new TManHourDetail();
                detailDTO.setVersion(version);
                detailDTO.setCreateTime(new Date());
                detailDTO.setCreateUser(TokenHelper.getUsername());
                detailDTO.setMaterialCode(manHourDetailAdd.getMaterialCode());
                detailDTO.setProcessCode(detail.getProcessCode());
                detailDTO.setWorkProcedureName(detail.getWorkProcedureName());
                detailDTO.setWorkProcedureCode(detail.getWorkProcedureCode());
                detailDTO.setSerialNum(detail.getSerialNum());
                detailDTO.setWorkReport(detail.getWorkReport());
                detailDTO.setWorkReportNonScan(detail.getWorkReportNonScan());
                detailDTO.setManHourNum(detail.getManHourNum());
                detailDTO.setCapacityNum(detail.getCapacityNum());
                if(org.apache.commons.lang3.StringUtils.isNotBlank(detail.getChangeInfo()) && !"3".equals(detail.getChangeInfo())){
                    resultList.add(detailDTO);
                }
            }
            //新增明细信息
            itManHourDetailService.saveBatch(resultList);
        }
        return Response.ok(true);
    }


    @GetMapping("/getManHourByMaterialCode")
    @ApiOperation(value = "根据物料编码查询工时计算", notes = "作者：pinai")
    public Response<List<ManHourDetailOutInfo>> getManHourByMaterialCode(@RequestParam("materialCode") String materialCode){
        List<ManHourDetailOutInfo> outInfoList = new ArrayList<>();
        //基本信息
        List<TManHour> tManHourList=tManHourService.list(new LambdaQueryWrapper<TManHour>().eq(TManHour::getMaterialCode,materialCode).orderByDesc(TManHour::getCreateTime));
        List<PrWorkProcedureOutput> prWorkProcedureOutputList = prWorkProcedureService.queryAllWorkProcedure(materialCode);
        if(CollectionUtils.isNotEmpty(tManHourList)){
            for(TManHour manHour:tManHourList){
                ManHourDetailOutInfo outInfo = new ManHourDetailOutInfo();
                outInfo.setMaterialCode(manHour.getMaterialCode());
                outInfo.setCreateTime(manHour.getCreateTime());
                outInfo.setAuditTime(manHour.getAuditTime());
                outInfo.setStatus(manHour.getStatus());
                outInfo.setVersion(manHour.getVersion());
                outInfo.setCreateUser(manHour.getCreateUser());
                outInfo.setAuditTime(manHour.getAuditTime());
                outInfo.setAuditUser(manHour.getAuditUser());
                outInfo.setBottleneckProcess(manHour.getBottleneckProcess());
                List<TManHourDetail> list = itManHourDetailService.list(new LambdaQueryWrapper<TManHourDetail>().eq(TManHourDetail::getVersion,manHour.getVersion()).eq(TManHourDetail::getMaterialCode,manHour.getMaterialCode()));
                List<ManHourDetailDTO> manHourDetail = new ArrayList<>();
                for(TManHourDetail detail:list){
                    ManHourDetailDTO dto = new ManHourDetailDTO();
                    dto.setMaterialCode(detail.getMaterialCode());
                    dto.setWorkProcedureName(detail.getWorkProcedureName());
                    dto.setWorkProcedureCode(detail.getWorkProcedureCode());
                    dto.setProcessCode(detail.getProcessCode());
                    dto.setSerialNum(detail.getSerialNum());
                    dto.setWorkReport(detail.getWorkReport());
                    dto.setWorkReportNonScan(detail.getWorkReportNonScan());
                    if(CollectionUtils.isNotEmpty(prWorkProcedureOutputList)){
                        if(prWorkProcedureOutputList.stream().anyMatch(item -> item.getWorkProcedureCode().equals(detail.getWorkProcedureCode()))){
                            //两边都存在
                            dto.setChangeInfo("1");
                        }else{
                            //删除
                            dto.setChangeInfo("3");
                        }
                    }else{
                        dto.setChangeInfo("3");
                    }
                    dto.setCapacityNum(detail.getCapacityNum());
                    dto.setManHourNum(detail.getManHourNum());
                    manHourDetail.add(dto);
                }
                if(CollectionUtils.isNotEmpty(prWorkProcedureOutputList)&& CollectionUtils.isNotEmpty(list)){
                    //工艺路线中存在，工时版本中不存在
                    for(PrWorkProcedureOutput out : prWorkProcedureOutputList){
                        if (list.stream().anyMatch(item -> item.getWorkProcedureCode().equals(out.getWorkProcedureCode()))) {
                            //两边都存在
                            continue;
                        }else{
                            //新增
                            ManHourDetailDTO manHourDetailnew = new ManHourDetailDTO();
                            manHourDetailnew.setMaterialCode(materialCode);
                            manHourDetailnew.setWorkProcedureName(out.getWorkProcedureName());
                            manHourDetailnew.setWorkProcedureCode(out.getWorkProcedureCode());
                            manHourDetailnew.setProcessCode(out.getProcessCode());
                            manHourDetailnew.setSerialNum(out.getSerialNum());
                            manHourDetailnew.setWorkReport(out.getWorkReport());
                            manHourDetailnew.setWorkReportNonScan(out.getWorkReportNonScan());
                            manHourDetailnew.setChangeInfo("2");
                            manHourDetail.add(manHourDetailnew);
                        }
                    }
                }
                outInfo.setManHourDetail(manHourDetail);
                outInfoList.add(outInfo);
            }
            return Response.ok(outInfoList);
        }else{
            //根据物料编码查询工序信息
            List<PrWorkProcedureOutput> outInfo = prWorkProcedureService.queryAllWorkProcedure(materialCode);
            ManHourDetailOutInfo detailOutInfo = new ManHourDetailOutInfo();
            List<ManHourDetailDTO> manHourDetailList = new ArrayList<>();
            if(CollectionUtils.isNotEmpty(outInfo)){
                for(PrWorkProcedureOutput out : outInfo){
                    ManHourDetailDTO manHourDetail = new ManHourDetailDTO();
                    manHourDetail.setMaterialCode(materialCode);
                    manHourDetail.setWorkProcedureName(out.getWorkProcedureName());
                    manHourDetail.setWorkProcedureCode(out.getWorkProcedureCode());
                    manHourDetail.setProcessCode(out.getProcessCode());
                    manHourDetail.setSerialNum(out.getSerialNum());
                    manHourDetail.setWorkReport(out.getWorkReport());
                    manHourDetail.setWorkReportNonScan(out.getWorkReportNonScan());
                    manHourDetail.setChangeInfo("1");
                    manHourDetailList.add(manHourDetail);
                }
            }
            detailOutInfo.setManHourDetail(manHourDetailList);
            detailOutInfo.setMaterialCode(materialCode);
            outInfoList.add(detailOutInfo);
        }
        return Response.ok(outInfoList);
    }

    /**
     * 状态审核
     * @param manHourDetailAuditReq
     * @return
     */
    @PostMapping("/audit")
    @ApiOperation(value = "状态审核", notes = "作者：pinai")
    public Response<Boolean> auditStatus(@RequestBody @Valid ManHourDetailAuditReq manHourDetailAuditReq)throws MessagingException{
        if(manHourDetailAuditReq.getStatus().intValue()==3){
            //修改已审核状态为作废
            tManHourService.update(new UpdateWrapper<TManHour>()
                    .set("status",4)
                    .eq("material_code",manHourDetailAuditReq.getMaterialCode())
                    .eq("status",3));
        }else if(manHourDetailAuditReq.getStatus().intValue()==2){
            //送审发邮件
            //找出邮件是工时的收件人信息
          List<WorkProcedureWarningEmailDo> list = workProcedureWarningEmailRepository.list(new LambdaQueryWrapper<WorkProcedureWarningEmailDo>().eq(WorkProcedureWarningEmailDo::getType,2));
          if(CollectionUtils.isNotEmpty(list)){
              //创建一个MINE消息
              MimeMessage message = mailSender.createMimeMessage();
              MimeMessageHelper minehelper = new MimeMessageHelper(message, true);
              //谁发
              minehelper.setFrom(from);
              //谁要接收
              minehelper.setTo(list.stream().map(WorkProcedureWarningEmailDo::getEmail).toArray(String[]::new));
              //邮件主题
              minehelper.setSubject("物料"+manHourDetailAuditReq.getMaterialCode()+"工时审核,版本："+manHourDetailAuditReq.getVersion());
              //邮件内容   true 表示带有附件或html
              minehelper.setText(buildHtml(manHourDetailAuditReq.getMaterialCode(),manHourDetailAuditReq.getVersion()), true);
              mailSender.send(message);
          }else{
              throw new BusinessException(BasicDataResponseCode.EMAIL_IS_NULL);
          }
        }
        return Response.ok(tManHourService.update(new UpdateWrapper<TManHour>()
                .set("status",manHourDetailAuditReq.getStatus())
                .set("audit_time",new Date())
                .set("audit_user",TokenHelper.getUsername())
                .eq("version",manHourDetailAuditReq.getVersion())
                .eq("material_code",manHourDetailAuditReq.getMaterialCode())));
    }

    public String buildHtml(String materialCode,String version){
        StringBuilder htmlBuilder = new StringBuilder();
        htmlBuilder.append("<html>")
                .append("<body>")
                .append("<p style=\"font-family: Arial, sans-serif; font-size: 14px;\">")
                .append("Dear All,<br>")
                .append("  物料编码为")
                .append("<strong>")
                .append(materialCode)
                .append("</strong>")
                .append("的工时版本")
                .append("<strong>")
                .append(version)
                .append("</strong>")
                .append("需要进行审核，请至MES基础资料管理-工艺路线-调整工时/产能界面进行审核，谢谢！")
                .append("</p>")
                .append("</body>")
                .append("</html>");

        return htmlBuilder.toString();
    }

}
