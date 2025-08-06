package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.NonScanReportReq;
import cn.com.pinai.center.bean.api.resp.NonScanReportOutput;
import cn.com.pinai.center.bean.api.resp.NonScanReportRes;
import cn.com.pinai.center.bean.entity.NonScanReportEntity;
import cn.com.pinai.center.bean.entity.NonScanReportQueryEntity;
import cn.com.pinai.center.bean.entity.PrWorkProcedureEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeEntity;
import cn.com.pinai.center.constant.NonScanReportCode;
import cn.com.pinai.center.repository.NonScanReportRepository;
import cn.com.pinai.center.repository.ProcessRouteRepository;
import cn.com.pinai.center.repository.ProductionOrderDetailRepository;
import cn.com.pinai.center.repository.ProductionOrderRepository;
import cn.com.pinai.center.service.NonScanReportService;
import cn.com.pinai.center.service.PrWorkProcedureService;
import cn.com.pinai.center.service.TcoGaugeService;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.IdGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2023/1/28 14:35
 */
@Service
public class NonScanReportServiceImpl implements NonScanReportService {
    @Autowired
    private NonScanReportRepository nonScanReportRepository;

    @Resource
    private IdGenerator idGenerator;

    @Autowired
    private PrWorkProcedureService prWorkProcedureService;

    @Autowired
    private ProductionOrderRepository productionOrderRepository;

    @Autowired
    private ProductionOrderDetailRepository productionOrderDetailRepository;

    @Autowired
    private TcoGaugeService gaugeService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void report(NonScanReportEntity entity){
        int switchInNum = getSwitchToNum(entity.getOrderId(),entity.getWorkProcedureId());
        entity.setMaterialProductionCode(productionOrderRepository.getEntityByOrderId(entity.getOrderId()).getMaterialCode());
        PrWorkProcedureEntity prWorkProcedureEntity = prWorkProcedureService.queryById(entity.getWorkProcedureId());
        entity.setWorkProcedureName(prWorkProcedureEntity.getWorkProcedureName());
        entity.setWorkProcedureCode(prWorkProcedureEntity.getWorkProcedureCode());
        // ok <= 转入数
        checkOKAndSwitchTo(Integer.parseInt(entity.getOkNum()),switchInNum);
        // ok + 当前工序已ok <= 转入
        checkOKAndSwitchTo(Integer.parseInt(entity.getOkNum())+getCurrentPassNum(entity.getOrderId(),entity.getWorkProcedureId()),switchInNum);
        // 激光焊接时至少填入一个治具信息 & 治具未找到 & 治具保养中
        List<TcoGaugeEntity> gaugeEntityList = checkGaugeInfo(entity);

        // set
        entity.setReportTime(new Date(System.currentTimeMillis()));
        entity.setReportUser(TokenHelper.getUserId());
        entity.setReportId(idGenerator.generateNonScanReportCode());
        nonScanReportRepository.add(entity);

        // 治具使用次数
        if(gaugeEntityList!=null&&!gaugeEntityList.isEmpty()){
            int gaugeUesTimes = (Integer.parseInt(entity.getOkNum())+Integer.parseInt(entity.getNgNum()))/gaugeEntityList.size();
            List<Integer> timesList = new ArrayList<>();
            List<String> gaugeCodeList = new ArrayList<>();
            for(TcoGaugeEntity gaugeEntity :gaugeEntityList){
                timesList.add(gaugeUesTimes);
                gaugeCodeList.add(gaugeEntity.getGaugeCode());
            }
            gaugeService.increaseGaugeUseTimes(gaugeCodeList,timesList);
        }
        // 订单明细
        // 完成数
        // OK数
        productionOrderDetailRepository.increOkQty(entity.getOrderId(),entity.getWorkProcedureCode(),Integer.parseInt(entity.getOkNum()));
        // NG数
        productionOrderDetailRepository.increNgQty(entity.getOrderId(),entity.getWorkProcedureCode(),Integer.parseInt(entity.getNgNum()));
        // 订单进度

    }

    private List<TcoGaugeEntity> checkGaugeInfo(NonScanReportEntity entity){
        boolean flag = false;
        List<TcoGaugeEntity> gaugeEntityList = null;
        if("激光电焊".equals(entity.getWorkProcedureName())){
            List<String> list = new ArrayList<>();
            List<String> gaugeCodeList = new ArrayList<>();
            Set<String> gaugeCodeSet = new HashSet<>();
            list.add(entity.getGaugeCode1());
            list.add(entity.getGaugeCode2());
            list.add(entity.getGaugeCode3());
            list.add(entity.getGaugeCode4());
            list.add(entity.getGaugeCode5());
            list.add(entity.getGaugeCode6());
            list.add(entity.getGaugeCode7());
            list.add(entity.getGaugeCode8());
            list.add(entity.getGaugeCode9());
            list.add(entity.getGaugeCode10());
            list.add(entity.getGaugeCode11());
            list.add(entity.getGaugeCode12());
            for(String s : list){
                if(!checkIsEmpty(s)){
                    flag = true;
                    gaugeCodeSet.add(s);
                }
            }
            gaugeCodeList.addAll(gaugeCodeSet);
            if(flag){
                gaugeEntityList = gaugeService.getEntityByGaugeCodes(gaugeCodeList);
                if(gaugeCodeList.size()>gaugeEntityList.size()){
                    String inUpkeepCode = "";
                    for(TcoGaugeEntity gaugeEntity : gaugeEntityList){
                        gaugeCodeList.remove(gaugeEntity.getGaugeCode());
                        if(gaugeEntity.getStatus()!=1){
                            inUpkeepCode = inUpkeepCode + gaugeEntity.getGaugeCode() + ", ";
                        }
                    }
                    String unExistCode = "";
                    for(String s : gaugeCodeList){
                        unExistCode = unExistCode + s + ", ";
                    }
                    Assert.isTrue(false, NonScanReportCode.GAUGE_NOT_EXIST,unExistCode.substring(0,unExistCode.length()-2));
                    if(inUpkeepCode.length()>0){
                        Assert.isTrue(false, NonScanReportCode.GAUGE_IN_UPKEEP,inUpkeepCode.substring(0,inUpkeepCode.length()-2));
                    }
                }
            }
        }else{
            flag = true;
        }
        Assert.isTrue(flag, NonScanReportCode.GAUGE_NEEDED);
        return gaugeEntityList;
    }

    private boolean checkIsEmpty(String s){
        return s==null|| "".equals(s)||s.length()==0;
    }

    private void checkOKAndSwitchTo(int okNum,int switchTo){
        Assert.isTrue(okNum<=switchTo, NonScanReportCode.OK_GT_SWITCH_TO);
    }

    @Override
    public int getSwitchToNum(String orderId,String workProcedureId) {
        int odkNumBefore;
        List<PrWorkProcedureEntity> list = prWorkProcedureService.queryNonScanBeforeById(workProcedureId);
        // 无前置非扫码报工
        if(list==null||list.size()==0){
            // 订单总数
            odkNumBefore = productionOrderRepository.getEntityByOrderId(orderId).getPlannedQuantity();
        }else{
            // 前一步ok数
            odkNumBefore = getPassNumByWorkProcedureId(orderId,String.valueOf(list.get(list.size()-1).getId()));
        }
        return odkNumBefore;
    }

    @Override
    public int getCurrentPassNum(String orderId, String workProcedureId) {
        return getPassNumByWorkProcedureId(orderId,workProcedureId);
    }

    private int getPassNumByWorkProcedureId(String orderId,String workProcedureId){
        int okNum = 0;
        List<NonScanReportEntity> list = nonScanReportRepository.queryByWorkProcedureId(orderId,workProcedureId);
        for(NonScanReportEntity entity: list){
            okNum = okNum + Integer.parseInt(entity.getOkNum());
        }
        return okNum;
    }

    @Override
    public PageResult<NonScanReportRes> query(NonScanReportQueryEntity nonScanReportQueryEntity){
        return nonScanReportRepository.query(nonScanReportQueryEntity);
    }

    @Override
    public List<NonScanReportOutput> queryForExport(NonScanReportReq nonScanReportReq){
        return nonScanReportRepository.queryForExport(nonScanReportReq);
    }

    @Autowired
    private ProcessRouteRepository processRouteRepository;

    @Override
    public List<PrWorkProcedureEntity> getNonScanWorkProcedure(String materialCode){
        String processCode = processRouteRepository.getByMaterialCode(materialCode).getCode();
        return prWorkProcedureService.queryNonScanReportByProcessCode(processCode);
    }
}
