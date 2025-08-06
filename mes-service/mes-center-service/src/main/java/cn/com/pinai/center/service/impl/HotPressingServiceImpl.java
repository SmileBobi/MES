package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.HotPressingAddReq;
import cn.com.pinai.center.bean.entity.FilmApplicationEntity;
import cn.com.pinai.center.bean.entity.HotPressingEntity;
import cn.com.pinai.center.bean.entity.HotPressingQueryEntity;
import cn.com.pinai.center.constant.FilmApplicationResponseCode;
import cn.com.pinai.center.converter.HotPressingConverter;
import cn.com.pinai.center.repository.FilmApplicationRepository;
import cn.com.pinai.center.repository.HotPressingRepository;
import cn.com.pinai.center.service.HotPressingService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HotPressingServiceImpl implements HotPressingService {

    @Resource
    private HotPressingRepository hotPressingRepository;
    @Resource
    private FilmApplicationRepository filmApplicationRepository;
    @Resource
    private HotPressingConverter hotPressingConverter;
    @Resource
    private UserFeign userFeign;

    @Override
    public boolean checkFilmApplication(HotPressingAddReq req) {
        // 1、扫描完成后，根据订单物料编码、贴膜周转标签中的料号进行验证，一致则通过(如不一致，报错：该贴膜周转标签不属于该成品的原料)；
        FilmApplicationEntity filmApplicationEntity = filmApplicationRepository.getOneByTurnoverLabel(req.getFilmApplicationLabel());
        Assert.notNull(filmApplicationEntity, FilmApplicationResponseCode.FILM_APPLICATION_LABEL_NOT_EXIST, req.getFilmApplicationLabel());
        Assert.isTrue(filmApplicationEntity.getMaterialCode().contains(req.getMaterialCode()), FilmApplicationResponseCode.LABEL_ERROR_MATERIAL_CODE);
        // 2、验证该贴膜周转标签的订单是否与当前选择的订单一致，如不一致：报错：该贴膜周转标签不允许跨订单使用
        Assert.isTrue(req.getOrderId().equals(filmApplicationEntity.getOrderId()), FilmApplicationResponseCode.LABEL_ERROR_ORDER);
        // 3、判断贴膜周转标签打印时间到当前时间是否超48H,如超出，报错：该标签已超出48H，不可使用
        Date currentTime = new Date();
        long diffInMilliseconds = currentTime.getTime() - filmApplicationEntity.getCreateTime().getTime();
        long diffInHours = diffInMilliseconds / (60 * 60 * 1000);
        //Assert.isFalse(diffInHours > 48, FilmApplicationResponseCode.LABEL_EXCEEDING_TIME);
        // 4、判断贴膜周转标签是否是48H内 并且 周转数量-使用数量>0 并且标签打印时间是最早的周转标签，如不是，报错：该周转标签不符合先进先出规则
//        List<FilmApplicationEntity> list = filmApplicationRepository.listByConditions(filmApplicationEntity.getOrderId(), filmApplicationEntity.getMaterialCode());
        Assert.isFalse(filmApplicationEntity.getTurnoverQuantity() - filmApplicationEntity.getUseCount() <= 0, FilmApplicationResponseCode.TURNOVER_QUANTITY_IS_USED);
        //Assert.notEmpty(list, FilmApplicationResponseCode.LABEL_NOT_EXIST);
//        Assert.isFalse(list.get(0).getCreateTime().getTime() != filmApplicationEntity.getCreateTime().getTime(), FilmApplicationResponseCode.LABEL_ERROR_RULE);
        return Boolean.TRUE;
    }

    @Override
    public boolean report(HotPressingAddReq req) {
        HotPressingEntity hotPressingEntity = hotPressingConverter.hotPressingAddToEntity(req);
        FilmApplicationEntity filmApplicationEntity = filmApplicationRepository.getOneByTurnoverLabel(hotPressingEntity.getFilmApplicationLabel());
        Assert.notNull(filmApplicationEntity, FilmApplicationResponseCode.FILM_APPLICATION_LABEL_NOT_EXIST, hotPressingEntity.getFilmApplicationLabel());
        Assert.isFalse(filmApplicationEntity.getTurnoverQuantity() - filmApplicationEntity.getUseCount() <= 0, FilmApplicationResponseCode.CHANGE_LABEL);
        hotPressingEntity.setTurnoverQuantity(filmApplicationEntity.getTurnoverQuantity());
        String classes = (LocalDateTime.now().getHour() >= 8 && LocalDateTime.now().getHour() < 20) ? "白" : "夜";
        hotPressingEntity.setClasses(classes);
        if(req.getMaterialCode().equals("KYCPWJ02576")||req.getMaterialCode().equals("KYCPWJ02577")){
            //特殊处理2576-2577
            hotPressingEntity.setMaterialCode(filmApplicationEntity.getMaterialCode());
        }
        hotPressingRepository.add(hotPressingEntity);
        // 同时更新贴膜记录表中对应贴膜周转标签的使用数量=周转数量
        filmApplicationRepository.updateUseCount(filmApplicationEntity);
        return Boolean.TRUE;
    }

    @Override
    public PageResult<HotPressingEntity> pageQuery(HotPressingQueryEntity hotPressingQueryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(hotPressingQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), hotPressingQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                hotPressingQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<HotPressingEntity> pageResult = hotPressingRepository.pageQuery(hotPressingQueryEntity, pageQuery);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<HotPressingEntity> listQuery(HotPressingQueryEntity hotPressingQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(hotPressingQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), hotPressingQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                hotPressingQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        List<HotPressingEntity> pageResult = hotPressingRepository.listQuery(hotPressingQueryEntity);
        return pageResult;
    }
}
