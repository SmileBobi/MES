package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.MesCustomMaterialComparisonEntity;
import cn.com.pinai.center.bean.entity.MesCustomMaterialComparisonQueryEntity;
import cn.com.pinai.center.constant.MesLabelResponseCode;
import cn.com.pinai.center.repository.MesCustomMaterialComparisonRepository;
import cn.com.pinai.center.service.MesCustomMaterialComparisonService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.helper.IdGenerator;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

@Service
public class MesCustomMaterialComparisonServiceImpl implements MesCustomMaterialComparisonService {

    @Resource
    private MesCustomMaterialComparisonRepository customMaterialComparisonRepository;
    @Resource
    private IdGenerator idGenerator;

    @Override
    public void add(MesCustomMaterialComparisonEntity customMaterialComparisonEntity) {
        // 校验当前客户编码和厂内料号是否已存在
        MesCustomMaterialComparisonEntity customMaterialComparisonRepositoryOne = customMaterialComparisonRepository.getOne(customMaterialComparisonEntity.getCustomId(), customMaterialComparisonEntity.getFactoryMaterialNumber());
        Assert.isNull(customMaterialComparisonRepositoryOne, MesLabelResponseCode.CUSTOM_MATERIAL_COMPARISON_EXISTS, customMaterialComparisonEntity.getCustomId(), customMaterialComparisonEntity.getFactoryMaterialNumber());
        // 该物料下是否有客户物料对照关系,有则无法添加
        //Assert.isFalse(customMaterialComparisonRepository.CountByMaterialCode(customMaterialComparisonEntity.getFactoryMaterialNumber()), MesLabelResponseCode.MATERIAL_CUSTOM_COMPARISON_EXISTS, customMaterialComparisonEntity.getFactoryMaterialNumber());
        customMaterialComparisonEntity.setSerialNumber(idGenerator.generateCustomMaterialComparisonNumber());
        customMaterialComparisonRepository.add(customMaterialComparisonEntity);
    }

    @Override
    public void edit(MesCustomMaterialComparisonEntity customMaterialComparisonEntity) {
        customMaterialComparisonRepository.edit(customMaterialComparisonEntity);
    }

    @Override
    public void delete(String serialNumber) {
        customMaterialComparisonRepository.delete(serialNumber);
    }

    @Override
    public PageResult<MesCustomMaterialComparisonEntity> pageQuery(MesCustomMaterialComparisonQueryEntity customMaterialComparisonQueryEntity, PageQueryEntity pageQuery) {
        return customMaterialComparisonRepository.pageQuery(customMaterialComparisonQueryEntity, pageQuery);
    }

    @Override
    public MesCustomMaterialComparisonEntity getDetail(String customId, String factoryMaterialNumber) {
        return customMaterialComparisonRepository.getOne(customId, factoryMaterialNumber);
    }

    @Override
    public List<MesCustomMaterialComparisonEntity> getDetailByFactoryMaterialNumber(String factoryMaterialNumber) {
        return customMaterialComparisonRepository.getDetailByFactoryMaterialNumber(factoryMaterialNumber);
    }

    @Override
    public List<MesCustomMaterialComparisonEntity> getDetailByCustomMaterialNumber(String customMaterialNumber) {
        return customMaterialComparisonRepository.listByCustomMaterialNumber(customMaterialNumber);
    }

    @Override
    public MesCustomMaterialComparisonEntity getDetail(String serialNumber) {
        return customMaterialComparisonRepository.getOne(serialNumber);
    }

    @Override
    public MesCustomMaterialComparisonEntity getPackageNumberByMaterialCode(String materialCode, String packageNumber, String customId) throws ParseException {
        // 校验当前客户编码和厂内料号是否已存在
        MesCustomMaterialComparisonEntity customMaterialComparisonRepositoryOne = customMaterialComparisonRepository.getOne(customId, materialCode);
        Assert.notNull(customMaterialComparisonRepositoryOne, MesLabelResponseCode.CUSTOM_MATERIAL_COMPARISON_NOTEXISTS, materialCode);
        return customMaterialComparisonRepository.getPackageNumberByMaterialCode(customMaterialComparisonRepositoryOne, packageNumber);

    }

    @Override
    public MesCustomMaterialComparisonEntity getOneByMaterialCode(String customId, String materialCode) {
        return customMaterialComparisonRepository.getOneByMaterialCode(customId, materialCode);
    }

    @Override
    public void updateByMaterialCode(String materialCode, String packageNumber, String customId) {
        customMaterialComparisonRepository.updateByMaterialCode(materialCode, packageNumber, customId);
    }

    @Override
    public List<MesCustomMaterialComparisonEntity> listByCustomMaterialNumber(String customMaterialNumber) {
        return customMaterialComparisonRepository.listByCustomMaterialNumber(customMaterialNumber);
    }

    @Override
    public Date getDateByProductionCode(String materialProductionCode, String materialCode) throws ParseException {
        // 全局搜索：产品序列号规则改完需改这边
        Date returnDate = new Date();
        Calendar date = Calendar.getInstance();
        if (materialProductionCode.contains("ZN") || materialProductionCode.contains("MN") || materialProductionCode.contains("zn") || materialProductionCode.contains("mn")) {
            if (materialProductionCode.contains("PYK") || materialProductionCode.contains("QYK")) {
                //含MN或者ZN的是1907、1908的喷码规则，例如：PYKZNB220819A28878,其中的220819（YYMMDD）代表是2022年8月19号
                String dateStr = String.valueOf(date.get(Calendar.YEAR)).substring(0, 2) + materialProductionCode.substring(6, 8) + "-" + materialProductionCode.substring(8, 10) + "-" + materialProductionCode.substring(10, 12);
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                returnDate = sdf.parse(dateStr);
            } else {
                //含MN或者ZN的是1907、1908的喷码规则，例如：YK114860001MNZ2AA,其中的1486（YWWD）代表是2021年第48周星期五，Y是年末位、WW是第几周、D是每周的星期几（星期日用1表示，星期一用2表示）
                // 获取年份
                String year = String.valueOf(date.get(Calendar.YEAR)).substring(0, 3) + materialProductionCode.substring(3, 4);
                Integer week = Integer.valueOf(materialProductionCode.substring(4, 6));
                Integer day = Integer.valueOf(materialProductionCode.substring(6, 7));
                if (materialCode.contains("2379") || materialCode.contains("2630")) {
                    //按周数获取 周日到周六算一周
                    returnDate = getDate(Calendar.SUNDAY, Integer.valueOf(year), week, day);
                } else {
                    //按周数获取 周一到周日算一周
                    returnDate = getDate(Calendar.MONDAY, Integer.valueOf(year), week, day);
                }
                // 2381、2582料号对应的产品序列号需加一周
                if (materialCode.contains("2381") || materialCode.contains("2582")) {
                    Calendar calendar = new GregorianCalendar();
                    calendar.setTime(returnDate);
                    calendar.add(Calendar.DATE, 7);
                    returnDate = calendar.getTime();
                }
            }
        } else {
            if(materialProductionCode.contains("PYK") || materialProductionCode.contains("QYK")||
                    materialProductionCode.contains("YNB")||materialProductionCode.contains("YFB")||
                    materialProductionCode.contains("YMB")||materialProductionCode.contains("YZB")){
                String dateStr = String.valueOf(date.get(Calendar.YEAR)).substring(0, 2) + materialProductionCode.substring(6, 8) + "-" + materialProductionCode.substring(8, 10) + "-" + materialProductionCode.substring(10, 12);
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                returnDate = sdf.parse(dateStr);
            }else{
                // 2101喷码规则：H1YB11102A0001，其中11102代表是日期（年末位+月份+日期）即2021年11月2号
                String dateStr = String.valueOf(date.get(Calendar.YEAR)).substring(0, 3) + materialProductionCode.substring(4, 5) + "-" + materialProductionCode.substring(5, 7) + "-" + materialProductionCode.substring(7, 9);
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                returnDate = sdf.parse(dateStr);
            }
        }
        return returnDate;
    }

    //按周数获取
    public Date getDate(Integer firstDayOfWeek, int year, int week, int day) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Calendar cal = Calendar.getInstance();
        // 设置每周的开始日期
        cal.setFirstDayOfWeek(firstDayOfWeek);
        cal.set(Calendar.YEAR, year);
        cal.set(Calendar.WEEK_OF_YEAR, week);
        cal.set(Calendar.DAY_OF_WEEK, day);
        return cal.getTime();
    }

}
