package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.dataobject.AppearanceCheckDO;
import cn.com.pinai.center.bean.entity.AppearanceCheckEntity;
import cn.com.pinai.center.bean.entity.AppearanceCheckQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 外形校验记录表 数据操作层
* </p>
*
* @author pinai
* @since 2024-07-11 10:45:08
*/
public interface AppearanceCheckRepository {

    boolean add(AppearanceCheckEntity appearanceCheckEntity);

    boolean edit(AppearanceCheckEntity appearanceCheckEntity);

    PageResult<AppearanceCheckEntity> pageQuery(AppearanceCheckQueryEntity appearanceCheckQueryEntity, PageQueryEntity pageQueryEntity);

    List<AppearanceCheckEntity> list(AppearanceCheckQueryEntity appearanceCheckQueryEntity);

    Boolean addBatch(List<AppearanceCheckEntity> appearanceCheckEntities);

    List<AppearanceCheckEntity> listQuery(AppearanceCheckQueryEntity appearanceCheckQueryEntity);

    AppearanceCheckEntity getByTurnoverLabel(String turnoverLabel, Integer cuNum);

    List<AppearanceCheckEntity> getByFilmTurnoverLabel(String turnoverLabel);

    boolean updateUseNum(String turnoverLabel, Integer cuNum);

    List<AppearanceCheckDO> getOneByFilmTurnoverLabelAndMaterialCode(String filmTurnoverLabel, String materialCode,Integer cu);
}