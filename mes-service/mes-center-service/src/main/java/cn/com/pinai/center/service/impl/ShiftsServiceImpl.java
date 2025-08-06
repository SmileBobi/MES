package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.ShiftsMarkingEditReq;
import cn.com.pinai.center.bean.api.req.ShiftsProductEditReq;
import cn.com.pinai.center.bean.entity.ShiftsEntity;
import cn.com.pinai.center.bean.entity.ShiftsProductMaterialEntity;
import cn.com.pinai.center.converter.ShiftsConverter;
import cn.com.pinai.center.repository.ShiftsRepository;
import cn.com.pinai.center.service.ShiftsService;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ShiftsServiceImpl implements ShiftsService {

    @Resource
    private ShiftsRepository shiftsRepository;
    @Resource
    private ShiftsConverter shiftsConverter;

    /**
     * 获取指定月的排班信息
     *
     * @param year
     * @param month
     * @return
     */
    @Override
    public List<Map<String, Object>> initShifts(int year, int month) {
        // 查询定月的排班信息 若没有 则初始化
        List<Map<String, Object>> list = shiftsRepository.selectShiftsByYearAndMonth(year, month);
        if (CollectionUtil.isEmpty(list)) {
            // 执行存储过程生成指定月的排班信息
            shiftsRepository.callGenerateShifts(year, month);
            list = shiftsRepository.selectShiftsByYearAndMonth(year, month);
        }
        return list;
    }

    @Override
    public boolean editMarking(ShiftsMarkingEditReq req) {
        ShiftsEntity entity = shiftsConverter.shiftsMarkingEditReqToEntity(req);
        if (CollectionUtil.isNotEmpty(req.getShiftTypes())) {
            entity.setShiftType(req.getShiftTypes().stream()
                    .map(s -> "\"" + s + "\"") // 对每个元素加上双引号
                    .collect(Collectors.joining(",")));
        }
        return shiftsRepository.edit(entity);
    }

    @Override
    public boolean editProduct(ShiftsProductEditReq req) {
        ShiftsEntity entity = shiftsConverter.shiftsProductEditReqToEntity(req);
        entity.setShiftType("\"" + req.getShiftType() + "\"");
        // 查出老数据
        ShiftsEntity oldEntity = shiftsRepository.getOneByDateAndCategory(entity.getShiftDate(), entity.getShiftCategory());
        // 设置班次类型
        if (StrUtil.isNotBlank(oldEntity.getShiftType())) {
            if (!oldEntity.getShiftType().contains(entity.getShiftType())) {
                if (CollectionUtil.isNotEmpty(req.getMaterialCodes())) {
                    oldEntity.setShiftType(oldEntity.getShiftType() + "," + entity.getShiftType());
                }
            } else {
                if (CollectionUtil.isEmpty(req.getMaterialCodes())) {
                    oldEntity.setShiftType(oldEntity.getShiftType().replace(entity.getShiftType(), ""));
                    // 再去掉左右多余的逗号
                    oldEntity.setShiftType(oldEntity.getShiftType().replaceAll("^,|,$", "").trim());
                }
            }
        } else {
            oldEntity.setShiftType(entity.getShiftType());
        }
        // 设置相关的料号
        List<ShiftsProductMaterialEntity> oldProductMaterials = this.getProductMaterialCodes(req, oldEntity);
        oldEntity.setMaterialCode(JSON.toJSONString(oldProductMaterials));
        return shiftsRepository.edit(oldEntity);
    }

    private List<ShiftsProductMaterialEntity> getProductMaterialCodes(ShiftsProductEditReq req, ShiftsEntity oldEntity) {
        List<ShiftsProductMaterialEntity> oldProductMaterials = new ArrayList<>();
        if (StrUtil.isNotBlank(oldEntity.getMaterialCode())) {
            oldProductMaterials = JSONArray.parseArray(oldEntity.getMaterialCode(), ShiftsProductMaterialEntity.class);
            List<ShiftsProductMaterialEntity> productMaterials = oldProductMaterials.stream()
                    .filter(p -> p.getShiftType().equals(req.getShiftType()))
                    .collect(Collectors.toList());
            if (productMaterials.size() > 0) {
                if (CollectionUtil.isEmpty(req.getMaterialCodes())) {
                    oldProductMaterials.removeIf(p -> p.getShiftType().equals(req.getShiftType()));
                } else {
                    productMaterials.get(0).setMaterialCode(String.join(",", req.getMaterialCodes()));
                }
            } else {
                ShiftsProductMaterialEntity productMaterialEntity = new ShiftsProductMaterialEntity();
                productMaterialEntity.setShiftType(req.getShiftType());
                productMaterialEntity.setMaterialCode(String.join(",", req.getMaterialCodes()));
                oldProductMaterials.add(productMaterialEntity);
            }
        } else {
            ShiftsProductMaterialEntity productMaterialEntity = new ShiftsProductMaterialEntity();
            productMaterialEntity.setShiftType(req.getShiftType());
            productMaterialEntity.setMaterialCode(String.join(",", req.getMaterialCodes()));
            oldProductMaterials.add(productMaterialEntity);
        }
        return oldProductMaterials;
    }

    @Override
    public ShiftsEntity findByDate(LocalDate date, String shiftCategory) {
        return shiftsRepository.findByDate(date, shiftCategory);
    }

    @Override
    public List<String> getMaterialCodes(ShiftsEntity entity) {
        ShiftsEntity oldEntity = shiftsRepository.getOneByDateAndCategory(entity.getShiftDate(), entity.getShiftCategory());
        if (StrUtil.isNotBlank(oldEntity.getMaterialCode())) {
            List<ShiftsProductMaterialEntity> oldProductMaterials = JSONArray.parseArray(oldEntity.getMaterialCode(), ShiftsProductMaterialEntity.class);
            List<ShiftsProductMaterialEntity> productMaterials = oldProductMaterials.stream()
                    .filter(p -> p.getShiftType().equals(entity.getShiftType()))
                    .collect(Collectors.toList());
            if (productMaterials.size() > 0) {
                return Arrays.asList(productMaterials.get(0).getMaterialCode().split(","));
            }
        }
        return Collections.EMPTY_LIST;
    }
}
